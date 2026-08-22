# The Useless App

## Product idea

The Useless App is a deliberately pointless, playful Android app containing small games and interactions. Its purpose is to be amusing and mildly absurd rather than productive.

## Main menu

The opening screen presents four clear buttons:

- Typing Sounds
- Big Button
- Cat Clicker
- Achievements

The visual style should be bright, simple, and intentionally silly.

## Typing Sounds

- Display a text field for the player to type into.
- Each keystroke immediately plays a randomly selected sound.
- The sound collection should mix goofy sound effects, short musical notes, and other harmless surprise sounds.
- When the player types a valid word correctly, award the achievement **You Actually Typed Something Useful**.
- This mode has no score and never ends.

## Big Button

- Display one very large button, initially red.
- Each press increases a visible press counter.
- Each press changes both the button color and the background color.
- Begin timing on the first press.
- At 100 presses, award **You Just Wasted Your Time** and show how long it took to reach 100 presses.
- The button remains usable forever after the achievement is earned.

## Cat Clicker

- Cats move around the play area.
- Tapping a cat increases the score by one.
- Every cat tap makes the cats move faster.
- Dogs gradually begin appearing as play continues.
- Tapping a dog decreases the score by one.
- The game never ends.
- At a score of 50, award **How Did You Click All the Cats?**.

## Achievements

The separate Achievements menu button opens a page that:

- lists every achievement, including locked achievements;
- shows whether each achievement has been earned; and
- shows useful progress, such as Big Button presses and Cat Clicker score.

Initial achievements:

| Achievement | How it is earned |
| --- | --- |
| You Actually Typed Something Useful | Type a valid word in Typing Sounds. |
| You Just Wasted Your Time | Press the Big Button 100 times; show the completion time. |
| How Did You Click All the Cats? | Reach a score of 50 in Cat Clicker. |

## Saved progress

Keep progress after the app is closed and reopened. Save:

- unlocked achievements;
- Big Button press count;
- the time taken to reach 100 presses; and
- the best Cat Clicker score.

## Assets and testing

- Start with built-in or properly licensed placeholder cat and dog images plus sound effects.
- Test all three modes on an Android emulator or Android phone.
- Verify that sound playback, achievements, scores, and saved progress work correctly.

## Suggested implementation order

1. Create the Android project and main menu.
2. Add the shared achievement and saved-progress system.
3. Build Big Button.
4. Build Typing Sounds.
5. Build Cat Clicker.
6. Connect each game to achievements.
7. Test and refine the playful visual style.

## Possible later additions

- A reset-progress option.
- More useless games and achievements.
- More sounds, cat varieties, and dog varieties.
