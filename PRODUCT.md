# Product

<!-- impeccable:product-schema 1 -->

## Platform

android

## Users
One person: Ignacio, 21, power forward (ala-pívot) in two senior basketball teams, in the gym 3-5 days a week. He logs sets **between sets**, phone in hand, sweaty, in a hurry; the app must work one-handed in seconds.

## Product Purpose
Personal training log: a year calendar of gym and basketball days, routines with their exercises and sets (kg × reps), a rest timer, and (new) progress charts per exercise. Success: logging a set takes one or two taps, and he can see at a glance that he is getting stronger and how consistent he is.

## Positioning
Built around his actual week (gym + basketball on the same calendar, his own routines Pierna A / Pierna B / core preloaded), not a generic fitness app with accounts, social feeds or ads.

## Operating Context
Used inside the gym (bright fluorescent light, between sets) and at home to review the calendar. Android WebView app (file:///android_asset/index.html) built by GitHub Actions into an APK, signed with a fixed keystore so updates install over the old version.

## Capabilities and Constraints
- Data lives in WebView localStorage under key `gym-v2` (`{gym:[dates], bask:[dates], routines:[{id,name,ex:[{n,s:[[kg,reps]],best,upd}]}]}`), plus `gym-track`, `gym-rest`, `gym-tab`. Must stay 100% readable; new fields may be added, none removed or renamed.
- Backup: export/import as JSON text (Android share sheet via `Android.share`), vibration via `Android.vibrate`.
- Must work offline (web fonts may fail to load; must degrade gracefully or be bundled).
- Single HTML file, no build step.
- Progress charts need history; the current format only keeps the latest sets and the best kg, so history starts being recorded from this version on.

## Brand Commitments
None binding: user asked to change the whole look ("Nada, cámbialo todo"). Name "Gym" kept as the app label unless changed later.

## Evidence on Hand
Real routines from `cerebro/Deporte.md` (Pierna A miércoles, Pierna B lunes, core martes/viernes). No real history beyond what is on his phone.

## Product Principles
1. Logging a set is the hero task: big targets, numeric keypad, previous values visible.
2. Never lose data: compatibility with `gym-v2` and an always-available backup.
3. Show progress honestly from his own numbers; no invented stats.
4. Quiet in use, rewarding on review.
