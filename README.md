# Lesson 6: Animations (Transitions & Visibility)

![Android](https://img.shields.io/badge/Android-Kotlin-green.svg)
![Jetpack Compose](https://img.shields.io/badge/Jetpack-Compose-blue.svg)

A comprehensive interactive lesson demonstrating Jetpack Compose animations, focusing on `animate*AsState`, `AnimatedVisibility`, and `updateTransition` APIs.

## 📚 Table of Contents

- [Overview](#overview)
- [Screenshots](#screenshots)
- [Key Concepts](#key-concepts)
- [What You'll Learn](#what-youll-learn)
- [Project Structure](#project-structure)
- [Code Examples](#code-examples)
- [Running the Project](#running-the-project)
- [Learning Resources](#learning-resources)

## 🎯 Overview

This lesson provides hands-on examples of the three main approaches to animations in Jetpack Compose:

1. **animate*AsState** - Simple state-based animations
2. **AnimatedVisibility** - Show/hide animations with various effects
3. **updateTransition** - Complex multi-property animations

## 📱 Screenshots

<p align="center">
  <img src="screenshot/Screenshot_20251018_230942_AndroidKotlinLesson6.jpg" width="250" alt="Section 1: animate*AsState"/>
  <img src="screenshot/Screenshot_20251018_230948_AndroidKotlinLesson6.jpg" width="250" alt="Section 2: AnimatedVisibility"/>
  <img src="screenshot/Screenshot_20251018_230953_AndroidKotlinLesson6.jpg" width="250" alt="Section 3: updateTransition"/>
</p>

## 🔑 Key Concepts

### 1. animate*AsState Functions

These are the simplest way to animate a single value when state changes:

- **animateDpAsState** - Animate size, padding, offset
- **animateColorAsState** - Animate colors
- **animateFloatAsState** - Animate scale, rotation, alpha
- **animateIntAsState** - Animate integer values
- **animateOffsetAsState** - Animate 2D positions

**Key Features:**
- Automatically animate to target value when state changes
- Support different `AnimationSpec` (spring, tween, keyframes, etc.)
- Simple and declarative

### 2. AnimatedVisibility

Controls the appearance and disappearance of composables with animations:

**Enter Animations:**
- `fadeIn()` - Fade opacity from 0 to 1
- `slideInHorizontally()` / `slideInVertically()` - Slide from edge
- `expandIn()` / `expandHorizontally()` / `expandVertically()` - Expand from center/edge
- `scaleIn()` - Scale from small to normal

**Exit Animations:**
- `fadeOut()` - Fade opacity from 1 to 0
- `slideOutHorizontally()` / `slideOutVertically()` - Slide to edge
- `shrinkOut()` / `shrinkHorizontally()` / `shrinkVertically()` - Shrink to center/edge
- `scaleOut()` - Scale from normal to small

**Key Features:**
- Combine multiple animations using `+` operator
- Customize animation specs per animation
- Automatically handles layout changes

### 3. updateTransition

Coordinates multiple animated values based on a single state:

**Key Features:**
- Animate multiple properties simultaneously
- Different animations for different state transitions
- Type-safe state transitions
- Support for all animation types (Dp, Color, Float, Int, etc.)

**When to Use:**
- When you need to animate multiple properties together
- When different state transitions need different animations
- For complex, coordinated animations

## 📖 What You'll Learn

### Section 1: animate*AsState
- How to use `animateDpAsState` for size animations
- How to use `animateColorAsState` for color transitions
- How to use `animateFloatAsState` for rotation
- Different animation specs: `spring()` vs `tween()`
- Customizing spring parameters (dampingRatio, stiffness)

### Section 2: AnimatedVisibility
- Four different enter/exit animation patterns:
  1. **Fade In/Out** - Simple opacity animation
  2. **Slide Horizontally** - Slide from/to edges
  3. **Expand/Collapse** - Vertical expansion with fade
  4. **Scale In/Out** - Zoom effect with spring physics
- Combining multiple animations
- Customizing animation timing

### Section 3: updateTransition
- Managing multiple states with enums
- Animating multiple properties (size, color, cornerRadius, scale)
- Conditional animation specs using `isTransitioningTo`
- Creating bouncy, playful animations
- Coordinating complex state transitions

### Bonus: Practical Example
- Real-world favorite/like button animation
- Combining `animateFloatAsState` with `AnimatedVisibility`
- Creating delightful user interactions

## 🏗️ Project Structure

```
app/src/main/java/com/example/androidkotlinlesson6/
├── MainActivity.kt                 # Main activity with all lessons
└── ui/theme/
    ├── Color.kt                    # Color definitions
    ├── Theme.kt                    # App theme
    └── Type.kt                     # Typography
```

## 💻 Code Examples

### Example 1: Simple Size Animation

```kotlin
var isExpanded by remember { mutableStateOf(false) }

val size by animateDpAsState(
    targetValue = if (isExpanded) 200.dp else 100.dp,
    animationSpec = spring(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessLow
    )
)

Box(
    modifier = Modifier
        .size(size)
        .background(Color.Blue)
        .clickable { isExpanded = !isExpanded }
)
```

### Example 2: Fade & Slide Animation

```kotlin
var isVisible by remember { mutableStateOf(true) }

AnimatedVisibility(
    visible = isVisible,
    enter = fadeIn() + slideInHorizontally(),
    exit = fadeOut() + slideOutHorizontally()
) {
    Text("Hello, Animations!")
}
```

### Example 3: Multi-Property Transition

```kotlin
enum class BoxState { Small, Medium, Large }
var currentState by remember { mutableStateOf(BoxState.Small) }

val transition = updateTransition(currentState, label = "box")

val size by transition.animateDp(label = "size") { state ->
    when (state) {
        BoxState.Small -> 80.dp
        BoxState.Medium -> 120.dp
        BoxState.Large -> 160.dp
    }
}

val color by transition.animateColor(label = "color") { state ->
    when (state) {
        BoxState.Small -> Color.Red
        BoxState.Medium -> Color.Green
        BoxState.Large -> Color.Blue
    }
}

Box(
    modifier = Modifier
        .size(size)
        .background(color)
)
```

## 🚀 Running the Project

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 34
- Kotlin 1.9+
- Minimum SDK: 24 (Android 7.0)

### Steps
1. Clone or download this project
2. Open in Android Studio
3. Sync Gradle files
4. Run on an emulator or physical device
5. Interact with the animations to see them in action!

### Testing the Animations
- **Section 1**: Tap the colored box to see it expand, rotate, and change color
- **Section 2**: Tap the "Hide/Show Elements" button to see different visibility animations
- **Section 3**: Tap Small/Medium/Large buttons to see coordinated transitions
- **Bonus**: Tap the heart icon to favorite/unfavorite with animation

## 🎨 Animation Specs Explained

### Spring Animation
```kotlin
spring(
    dampingRatio = Spring.DampingRatioMediumBouncy,  // How bouncy (0-1)
    stiffness = Spring.StiffnessLow                   // How fast
)
```
- **DampingRatio**: Controls bounce (Low, Medium, High, NoBouncy)
- **Stiffness**: Controls speed (VeryLow, Low, Medium, High, VeryHigh)

### Tween Animation
```kotlin
tween(
    durationMillis = 500,           // Duration in milliseconds
    delayMillis = 0,                // Delay before starting
    easing = FastOutSlowInEasing    // Easing curve
)
```
- **Duration**: How long the animation takes
- **Easing**: Animation curve (Linear, FastOutSlowIn, etc.)

## 📚 Learning Resources

### Official Documentation
- [Jetpack Compose Animations](https://developer.android.com/jetpack/compose/animation)
- [Animation Specs](https://developer.android.com/jetpack/compose/animation/customize)
- [AnimatedVisibility](https://developer.android.com/jetpack/compose/animation/composables-modifiers#animatedvisibility)
- [updateTransition](https://developer.android.com/jetpack/compose/animation/composables-modifiers#updatetransition)

### Key Takeaways
1. Use `animate*AsState` for simple, single-value animations
2. Use `AnimatedVisibility` for showing/hiding content with effects
3. Use `updateTransition` for complex, multi-property animations
4. Combine animations with `+` operator for richer effects
5. Spring animations feel more natural than tween for UI interactions
6. Always provide labels for better debugging and tooling support

## 🎓 Practice Ideas

Try extending this lesson by:
1. Adding `animateIntAsState` for a counter animation
2. Creating a loading animation with `infiniteTransition`
3. Implementing a card flip animation with `animateFloatAsState` (rotationY)
4. Building an animated bottom sheet with `AnimatedVisibility`
5. Creating a multi-step form with `updateTransition`

## 📝 Notes

- All animations are GPU-accelerated for smooth performance
- Animations automatically cancel and update when state changes
- Use `remember` to preserve animation state across recompositions
- Labels help with debugging in Layout Inspector

## 🤝 Contributing

Feel free to fork this project and add more animation examples!

## 📄 License

This project is for educational purposes.

---

**Happy Animating! 🎉**

Made with ❤️ using Jetpack Compose

