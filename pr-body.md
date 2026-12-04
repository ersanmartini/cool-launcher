## Summary
- Android launcher (Kotlin, no third-party deps) with a minimalist Nokia-inspired 8-bit look
- Home screen registered as HOME launcher: pixel clock, date, app grid, ALL APPS tile
- Nokia-style soft keys (APPS / OPT) on every screen + D-pad navigation with a `>` cursor
- Full alphabetical application list via PackageManager, tap to launch
- Settings: 6 themes (LCD Green, LCD Dark, Amber, Ice Blue, Mono, Sunset) + custom accent color override, persisted in SharedPreferences and applied live
- Built-in 5x7 pixel font (PixelFont/PixelTextView) so no font assets are needed

## Verification
- All XML resources validated as well-formed
- Kotlin sources structurally checked; full compile requires Android SDK: `./gradlew assembleDebug`
__PR_BODY_5ac145__'
gh pr create --repo ersanmartini/cool-launcher --draft --head vibe/retro-launcher-5ac145 --base main --title "Retro Launcher: Nokia-style 8-bit Android launcher" --body-file pr-body.md; echo "exit=$?"; rm -f pr-body.md; gh pr list --repo ersanmartini/cool-launcher --state all --json number,title,url,isDraft