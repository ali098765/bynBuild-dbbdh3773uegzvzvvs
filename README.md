# ALAD Arabic Female — Android UI prototype

This is a new independent Android/Jetpack Compose project based on the two supplied ALAD screenshots.

## Included
- Dark ALAD-inspired home and settings screens.
- Arabic target dialect choices restricted to الفصحى and العراقية.
- Female-voice-only selection UI.
- Dual audio mixer controls.
- Gemini API key entry field.
- GitHub Actions workflow that builds a debug APK and uploads it as an artifact.

## Important limitation
This package is a UI prototype, not a complete clone of the original APK. The original live audio capture, Gemini Live streaming session, speech translation/dubbing pipeline, audio mixing output, foreground audio service, and floating overlay have not been reconstructed or connected. The start/stop control currently changes the displayed status only. Do not treat this as a working live dubbing app.

## Build
Push this folder to a GitHub repository and run the `Build Android APK` workflow. The generated debug APK will be available in the workflow artifacts.
