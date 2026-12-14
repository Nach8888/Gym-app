---
version: 1
slug: "app-src-main-assets-index-html"
primary_target: "app/src/main/assets/index.html"
related_targets: []
---

# Surface: Gym app (all screens)
Mode: operate. Audience: Ignacio, logging between sets in a bright gym, one-handed. Job: log sets in 1-2 taps, see consistency and progress. Constraints: localStorage `gym-v2` compatible, offline, single HTML file in Android WebView. User delegated every decision ("hazlo todo tú").

## Direction contract
- THESIS: The training log as a basketball box score: every session is a game sheet, every exercise a stat line. Refuses the generic dark fitness-card app.
- OWN-WORLD: Cool scorer-sheet paper (#EEF0EC), ink #101418, scorer red #D2342B for the one action and gym days, court blue #1F4FA8 for gains and basketball days, black scoreboard panels for live numbers. Archivo for text, Archivo Narrow tabular numerals. Elevated white stat sheets with layered offset shadows; red team band header.
- STORY: Open the app, see today's suggested routine and the week's tally; start it; each set row shows last time, tap the check, rest timer starts in the scoreboard bar; finish and get a box-score summary with PRs; review season calendar and per-exercise progress charts.
- FIRST VIEWPORT: Red band with date and routine of the day, black three-cell scoreboard (week / month / year sessions), then the routine list as start buttons, bottom tab bar Hoy · Rutinas · Temporada · Progreso.
- FORM: assigned direction, list position 6, seed:6f9b9f2a16212173.
- FINISH: "unreviewed and undocumented is unfinished; this build ends with the finish review, the verdict, DESIGN.md, and every shipping raster carrying its provenance"
