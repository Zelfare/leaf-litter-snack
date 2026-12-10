@echo off
gradle build
if exist build\libs\leaf-litter-snack-1.0.0.jar (
  copy /Y build\libs\leaf-litter-snack-1.0.0.jar DRAG-THIS-INTO-LUNAR.jar
  echo.
  echo Done! Drag DRAG-THIS-INTO-LUNAR.jar into Lunar Client.
) else (
  echo Build failed - see the messages above.
)
pause
