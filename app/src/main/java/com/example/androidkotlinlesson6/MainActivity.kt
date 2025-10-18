package com.example.androidkotlinlesson6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidkotlinlesson6.ui.theme.AndroidKotlinLesson6Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidKotlinLesson6Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AnimationLessonScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun AnimationLessonScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = "Lesson 6: Animations",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Transitions & Visibility",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.secondary
        )

        HorizontalDivider()

        // Section 1: animate*AsState
        AnimateAsStateSection()

        HorizontalDivider()

        // Section 2: AnimatedVisibility
        AnimatedVisibilitySection()

        HorizontalDivider()

        // Section 3: updateTransition
        UpdateTransitionSection()

        Spacer(modifier = Modifier.height(16.dp))
    }
}

// ============= SECTION 1: animate*AsState =============
@Composable
fun AnimateAsStateSection() {
    var isExpanded by remember { mutableStateOf(false) }

    // animate*AsState functions automatically animate value changes
    val size by animateDpAsState(
        targetValue = if (isExpanded) 200.dp else 100.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "size"
    )

    val color by animateColorAsState(
        targetValue = if (isExpanded) Color(0xFF6200EE) else Color(0xFF03DAC5),
        animationSpec = tween(durationMillis = 500),
        label = "color"
    )

    val rotation by animateFloatAsState(
        targetValue = if (isExpanded) 360f else 0f,
        animationSpec = tween(durationMillis = 1000),
        label = "rotation"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SectionTitle("1. animate*AsState")

        Text(
            text = "Click the box to animate size, color, and rotation",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Box(
            modifier = Modifier
                .size(size)
                .rotate(rotation)
                .background(color, RoundedCornerShape(16.dp))
                .clickable { isExpanded = !isExpanded },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (isExpanded) "Tap to Shrink" else "Tap to Expand",
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        CodeSnippet(
            code = """
// Animate size
val size by animateDpAsState(
    targetValue = if (expanded) 200.dp else 100.dp,
    animationSpec = spring(
        dampingRatio = Spring.DampingRatioMediumBouncy
    )
)

// Animate color
val color by animateColorAsState(
    targetValue = if (expanded) Purple else Teal
)

// Animate rotation
val rotation by animateFloatAsState(
    targetValue = if (expanded) 360f else 0f
)
            """.trimIndent()
        )
    }
}

// ============= SECTION 2: AnimatedVisibility =============
@Composable
fun AnimatedVisibilitySection() {
    var isVisible by remember { mutableStateOf(true) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SectionTitle("2. AnimatedVisibility")

        Text(
            text = "Different enter/exit animations",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Button(onClick = { isVisible = !isVisible }) {
            Text(if (isVisible) "Hide Elements" else "Show Elements")
        }

        // Fade animation
        AnimatedVisibility(
            visible = isVisible,
            enter = fadeIn(animationSpec = tween(500)),
            exit = fadeOut(animationSpec = tween(500))
        ) {
            DemoCard("Fade In/Out", Color(0xFFFF6B6B))
        }

        // Slide animation
        AnimatedVisibility(
            visible = isVisible,
            enter = slideInHorizontally(
                initialOffsetX = { -it },
                animationSpec = tween(500)
            ),
            exit = slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(500)
            )
        ) {
            DemoCard("Slide Horizontally", Color(0xFF4ECDC4))
        }

        // Expand/Collapse animation
        AnimatedVisibility(
            visible = isVisible,
            enter = expandVertically(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy
                )
            ) + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            DemoCard("Expand/Collapse", Color(0xFF95E1D3))
        }

        // Scale animation
        AnimatedVisibility(
            visible = isVisible,
            enter = scaleIn(
                initialScale = 0.3f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            ),
            exit = scaleOut(targetScale = 0.3f)
        ) {
            DemoCard("Scale In/Out", Color(0xFFF38181))
        }

        CodeSnippet(
            code = """
AnimatedVisibility(
    visible = isVisible,
    enter = fadeIn() + slideInHorizontally(),
    exit = fadeOut() + slideOutHorizontally()
) {
    // Your composable here
}

// Combine multiple animations
enter = expandVertically() + fadeIn()
exit = shrinkVertically() + fadeOut()
            """.trimIndent()
        )
    }
}

// ============= SECTION 3: updateTransition =============
enum class BoxState {
    Small, Medium, Large
}

@Composable
fun UpdateTransitionSection() {
    var currentState by remember { mutableStateOf(BoxState.Small) }

    // updateTransition creates a Transition that can animate multiple values
    val transition = updateTransition(
        targetState = currentState,
        label = "box transition"
    )

    // Animate multiple properties based on the same state
    val size by transition.animateDp(
        transitionSpec = {
            if (BoxState.Small isTransitioningTo BoxState.Large) {
                spring(dampingRatio = Spring.DampingRatioMediumBouncy)
            } else {
                tween(durationMillis = 300)
            }
        },
        label = "size"
    ) { state ->
        when (state) {
            BoxState.Small -> 80.dp
            BoxState.Medium -> 120.dp
            BoxState.Large -> 160.dp
        }
    }

    val color by transition.animateColor(
        transitionSpec = { tween(durationMillis = 500) },
        label = "color"
    ) { state ->
        when (state) {
            BoxState.Small -> Color(0xFFE91E63)
            BoxState.Medium -> Color(0xFF9C27B0)
            BoxState.Large -> Color(0xFF3F51B5)
        }
    }

    val cornerRadius by transition.animateDp(
        transitionSpec = { tween(durationMillis = 500) },
        label = "corner"
    ) { state ->
        when (state) {
            BoxState.Small -> 8.dp
            BoxState.Medium -> 24.dp
            BoxState.Large -> 40.dp
        }
    }

    val scale by transition.animateFloat(
        transitionSpec = {
            spring(
                dampingRatio = Spring.DampingRatioHighBouncy,
                stiffness = Spring.StiffnessMedium
            )
        },
        label = "scale"
    ) { state ->
        when (state) {
            BoxState.Small -> 1f
            BoxState.Medium -> 1.1f
            BoxState.Large -> 1f
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SectionTitle("3. updateTransition")

        Text(
            text = "Coordinate multiple animations with state transitions",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Box(
            modifier = Modifier
                .size(size)
                .scale(scale)
                .background(color, RoundedCornerShape(cornerRadius))
                .border(
                    width = 2.dp,
                    color = Color.White,
                    shape = RoundedCornerShape(cornerRadius)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = currentState.name,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { currentState = BoxState.Small },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (currentState == BoxState.Small)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Text("Small")
            }

            Button(
                onClick = { currentState = BoxState.Medium },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (currentState == BoxState.Medium)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Text("Medium")
            }

            Button(
                onClick = { currentState = BoxState.Large },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (currentState == BoxState.Large)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Text("Large")
            }
        }

        CodeSnippet(
            code = """
val transition = updateTransition(
    targetState = currentState,
    label = "transition"
)

val size by transition.animateDp { state ->
    when (state) {
        Small -> 80.dp
        Medium -> 120.dp
        Large -> 160.dp
    }
}

val color by transition.animateColor { state ->
    when (state) {
        Small -> Pink
        Medium -> Purple
        Large -> Blue
    }
}
            """.trimIndent()
        )

        // Bonus: Combined animation example
        BonusAnimationExample()
    }
}

@Composable
fun BonusAnimationExample() {
    var isFavorited by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (isFavorited) 1.2f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "scale"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Bonus: Favorite Animation",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary
        )

        Icon(
            imageVector = Icons.Default.Favorite,
            contentDescription = "Favorite",
            modifier = Modifier
                .size(64.dp)
                .scale(scale)
                .clickable { isFavorited = !isFavorited },
            tint = if (isFavorited) Color(0xFFE91E63) else Color.Gray
        )

        AnimatedVisibility(
            visible = isFavorited,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            Text(
                text = "❤️ Favorited!",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFE91E63)
            )
        }
    }
}

// ============= HELPER COMPOSABLES =============
@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
fun DemoCard(text: String, color: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(color, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun CodeSnippet(code: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = code,
            modifier = Modifier.padding(12.dp),
            fontSize = 11.sp,
            fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = 16.sp
        )
    }
}

@Composable
fun HorizontalDivider() {
    HorizontalDivider(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp),
        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f)
    )
}
