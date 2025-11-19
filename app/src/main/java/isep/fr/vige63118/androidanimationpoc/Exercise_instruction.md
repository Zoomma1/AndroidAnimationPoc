# Android Jetpack Compose – Animation Practice Exercise

## 🎯 Objective

Train your ability to use Jetpack Compose animations by building a small interactive UI using:

- `animate*AsState`
- `AnimatedVisibility`
- `updateTransition`
- `rememberInfiniteTransition`
- `Animatable` + gestures

You will implement all of this inside a single screen made of **5 small widgets**.

---

## 🧩 Overview of the Screen

Your screen should contain these components:

1. **Mood Button** – uses `animate*AsState`
2. **Details Panel** – uses `AnimatedVisibility`
3. **Shape Switcher** – uses `updateTransition`
4. **Calm Pulse Indicator** – uses `rememberInfiniteTransition`
5. **Draggable Bubble** – uses `Animatable` + gestures

Each component is already created in the starter Kotlin file (`MainActivity.kt`).
Your job is to **replace static values with real animations**.

---

## 🔹 Part 1 — Mood Button (`animate*AsState`)

**Composable:** `MoodButton()`

**Goal:**
Create a button that toggles between a *happy* and an *angry* mood.

**Requirements:**

- Use a `Boolean` state: `isHappy`.
- When `isHappy` is `true`:
- Background color should be **yellow**.
- Icon / text should show a happy emoji 😊 or similar.
- When `isHappy` is `false`:
- Background color should be **red**.
- Icon / text should show an angry emoji 😡 or similar.
- Use:
- `animateFloatAsState` for **scale**.
- `animateColorAsState` for the **background color**.

Currently, the starter code uses **static values**.
👉 Replace them with animated ones.

---

## 🔹 Part 2 — Details Panel (`AnimatedVisibility`)

**Composable:** `DetailsPanel()`

**Goal:**
Make a text panel that appears / disappears with an animation.

**Requirements:**

- Use a `Boolean` state: `visible`.
- A button toggles between “Show details” and “Hide details”.
- The panel must:
- Fade in and expand vertically when appearing.
- Fade out and shrink vertically when disappearing.
- Use:
- `AnimatedVisibility`
- `enter = fadeIn() + expandVertically()`
- `exit = fadeOut() + shrinkVertically()`

Currently, the panel is always visible.
👉 Wrap it in `AnimatedVisibility` and wire it to `visible`.

---

## 🔹 Part 3 — Shape Switcher (`updateTransition`)

**Composable:** `ShapeSwitcher()`

**Goal:**
Toggle a card between a **square** and a **rounded** shape.

**Requirements:**

- Use a single `Boolean` state: `isRound`.
- When `isRound` is `true`:
- Card corners should be **rounded** (e.g. `24.dp`).
- Background color should be **teal**.
- When `isRound` is `false`:
- Card corners should be **square** (`0.dp`).
- Background color should be **purple**.
- Use:
- `updateTransition(targetState = isRound)`
- `animateDp` for corner radius.
- `animateColor` for background color.

Starter code uses direct `cornerRadius` and `backgroundColor`.
👉 Replace them with animated values from `transition`.

---

## 🔹 Part 4 — Calm Pulse Indicator (`rememberInfiniteTransition`)

**Composable:** `CalmPulseIndicator()`

**Goal:**
Create a circle that gently pulses (breathes).

**Requirements:**

- Use `rememberInfiniteTransition()`.
- Animate either:
- `alpha` between `0.3f` and `1f`, **or**
- `size` between two dp values.
- Use:
- `infiniteRepeatable`
- `tween(800)`
- `RepeatMode.Reverse`

Currently the circle is static.
👉 Replace the fixed value with an animated one.

---

## 🔹 Part 5 — Draggable Bubble (`DraggableBubble()`)

**Composable:** `DraggableBubble()`

**Goal:**
Create a draggable bubble that **returns to its origin** with a spring animation.

**Requirements:**

- Use:
- `Animatable(Offset.Zero, Offset.VectorConverter)`
- `detectDragGestures` in a `pointerInput` modifier.
- Behaviour:
- While dragging ⇒ call `snapTo` so the bubble follows the finger.
- When the drag ends ⇒ call `animateTo(Offset.Zero, spring(...))`
- Use `Modifier.offset { IntOffset(...) }` to move the bubble.

Starter code uses a fixed offset `(0,0)`.
👉 Replace it with `animatableOffset.value`.

---

## 📦 Deliverables

- A working screen where:
- All 5 components exist and compile.
- Each component uses the required animation API.
- Optional: short explanation (5–10 lines) of:
- Which API you used where.
- Why the animation improves the UX.

---

## 💡 Hints

Use these as a last resort:

```kotlin
val scale by animateFloatAsState(
    targetValue = if (isHappy) 1.2f else 1f
)

AnimatedVisibility(
visible = visible,
enter = fadeIn() + expandVertically(),
exit = fadeOut() + shrinkVertically()
)

val transition = updateTransition(targetState = isRound, label = "shapeTransition")

val infinite = rememberInfiniteTransition(label = "pulse")
val alpha by infinite.animateFloat(
    initialValue = 0.3f,
    targetValue = 1f,
    animationSpec = infiniteRepeatable(
        animation = tween(800),
        repeatMode = RepeatMode.Reverse
    ),
    label = "alphaAnim"
)
