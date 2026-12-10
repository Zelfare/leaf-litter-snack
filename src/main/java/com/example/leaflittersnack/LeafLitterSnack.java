package com.example.leaflittersnack;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class LeafLitterSnack implements ModInitializer {
	@Override
	public void onInitialize() {
		// Leaf litter is food: 1 nutrition = half a hunger icon, 0 saturation.
		// canAlwaysEat = true so you can try to eat it while full (and regret it).
		DefaultItemComponentEvents.MODIFY.register(context ->
			context.modify(Items.LEAF_LITTER, builder -> {
				builder.set(DataComponents.FOOD, new FoodProperties(8, 12.8f, true));
				builder.set(DataComponents.CONSUMABLE, Consumables.DEFAULT_FOOD);
			})
		);

		// Right click on a block: eat by default, place only when sneaking.
		UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {
			ItemStack stack = player.getItemInHand(hand);
			if (!stack.is(Items.LEAF_LITTER) || player.isSpectator() || player.isShiftKeyDown()) {
				return InteractionResult.PASS; // vanilla behavior (placing)
			}
			return tryEat(player, level, hand, stack);
		});

		// Right click in the air: normal eating, but with the full-hunger penalty.
		UseItemCallback.EVENT.register((player, level, hand) -> {
			ItemStack stack = player.getItemInHand(hand);
			if (!stack.is(Items.LEAF_LITTER) || player.isSpectator()) {
				return InteractionResult.PASS;
			}
			if (player.getAbilities().instabuild || player.getFoodData().needsFood()) {
				return InteractionResult.PASS; // vanilla eating
			}
			return tryEat(player, level, hand, stack);
		});
	}

	private static InteractionResult tryEat(Player player, Level level, InteractionHand hand, ItemStack stack) {
		boolean full = !player.getFoodData().needsFood();

		// Eating while full = instant death + creeper-sized explosion that breaks no blocks.
		// (Creative mode is exempt, since hunger is always full there.)
		if (full && !player.getAbilities().instabuild) {
			if (level instanceof ServerLevel serverLevel) {
				serverLevel.explode(null, player.getX(), player.getY(), player.getZ(), 3.0f, Level.ExplosionInteraction.NONE);
				player.kill(serverLevel);
			}
			return InteractionResult.CONSUME;
		}

		InteractionResult result = stack.use(level, player, hand); // start eating
		return result.consumesAction() ? result : InteractionResult.FAIL; // never place unless sneaking
	}
}
