package isep.fr.vige63118.androidanimationpoc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import kotlin.math.roundToInt

// TODO: for the solution, you may also need:
// import androidx.compose.animation.core.*
// import androidx.compose.animation.core.Animatable
// import androidx.compose.animation.core.spring
// import androidx.compose.animation.core.animateFloatAsState
// import androidx.compose.animation.core.updateTransition
// import androidx.compose.animation.core.rememberInfiniteTransition
// import androidx.compose.animation.core.infiniteRepeatable
// import androidx.compose.animation.core.tween
// import androidx.compose.animation.core.RepeatMode

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) {
                    AnimationsExerciseScreen()
                }
            }
        }
    }
}

@Composable
fun AnimationsExerciseScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = "Animations Exercise",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        MoodButton()
        Divider()
        DetailsPanel()
        Divider()
        ShapeSwitcher()
        Divider()
        CalmPulseIndicator()
        Divider()
        DraggableBubble()
    }
}

/**
 * PART 1 — Mood Button (animate*AsState)
 *
 * TODO:
 *  - Use animateFloatAsState for scale.
 *  - Use animateColorAsState for background color.
 */
@Composable
fun MoodButton() {
    var isHappy by rememberSaveable { mutableStateOf(true) }

    // TODO: Replace static values with animated values:
    // val scale by animateFloatAsState(...)
    // val backgroundColor by animateColorAsState(...)
    val scale = 1f
    val backgroundColor = if (isHappy) Color(0xFFFFEB3B) else Color(0xFFF44336)
    val emoji = if (isHappy) "😊" else "😡"

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Mood Button:", fontWeight = FontWeight.SemiBold)
        Button(
            onClick = { isHappy = !isHappy },
            modifier = Modifier
                .graphicsLayer(
                    scaleX = scale,
                    scaleY = scale
                ),
            colors = ButtonDefaults.buttonColors(containerColor = backgroundColor)
        ) {
            Text(text = emoji)
        }
    }
}

/**
 * PART 2 — Details Panel (AnimatedVisibility)
 *
 * TODO:
 *  - Wrap the panel content in AnimatedVisibility.
 *  - Use fadeIn() + expandVertically() for enter.
 *  - Use fadeOut() + shrinkVertically() for exit.
 */
@Composable
fun DetailsPanel() {
    var visible by rememberSaveable { mutableStateOf(false) }

    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Details Panel:", fontWeight = FontWeight.SemiBold)
            Button(onClick = { visible = !visible }) {
                Text(if (visible) "Hide details" else "Show details")
            }
        }

        // TODO: AnimatedVisibility(visible = visible, enter = ..., exit = ...)
        if (visible) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("This panel shows more information.")
                    Text("You can use it for explanations, logs, or debug data.")
                    Text("Your task is to animate its appearance and disappearance.")
                }
            }
        }
    }
}

/**
 * PART 3 — Shape Switcher (updateTransition)
 *
 * TODO:
 *  - Use updateTransition(targetState = isRound).
 *  - Animate corner radius (Dp) and background color.
 */
@Composable
fun ShapeSwitcher() {
    var isRound by rememberSaveable { mutableStateOf(false) }

    // TODO: replace with transition-based animations:
    // val transition = updateTransition(targetState = isRound, label = "shapeTransition")
    // val cornerRadius by transition.animateDp { ... }
    // val backgroundColor by transition.animateColor { ... }
    val cornerRadius = if (isRound) 24.dp else 0.dp
    val backgroundColor = if (isRound) Color(0xFF03DAC6) else Color(0xFF6200EE)

    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Shape Switcher:", fontWeight = FontWeight.SemiBold)
            Button(onClick = { isRound = !isRound }) {
                Text("Toggle shape")
            }
        }

        Box(
            modifier = Modifier
                .padding(top = 16.dp)
                .size(120.dp)
                .clip(RoundedCornerShape(cornerRadius))
                .background(backgroundColor)
        )
    }
}

/**
 * PART 4 — Calm Pulse Indicator (rememberInfiniteTransition)
 *
 * TODO:
 *  - Use rememberInfiniteTransition.
 *  - Animate alpha or size in a loop (tween + RepeatMode.Reverse).
 */
@Composable
fun CalmPulseIndicator() {
    // TODO: replace static alpha with animated one
    val alpha = 1f

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Calm Pulse:", fontWeight = FontWeight.SemiBold)
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(Color(0xFF2196F3).copy(alpha = alpha))
        )
    }
}

/**
 * PART 5 — Draggable Bubble (Animatable + gestures)
 *
 * TODO:
 *  - Use Animatable<Offset> to store the bubble position.
 *  - Use pointerInput + detectDragGestures to update it with snapTo().
 *  - On drag end, animate back to Offset.Zero with spring().
 */
@Composable
fun DraggableBubble() {
    val scope = rememberCoroutineScope()

    // TODO: use Animatable(Offset.Zero, Offset.VectorConverter)
    var offset by remember { mutableStateOf(Offset.Zero) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .background(Color(0xFFF5F5F5)),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .offset {
                    IntOffset(
                        x = offset.x.roundToInt(),
                        y = offset.y.roundToInt()
                    )
                }
                .size(64.dp)
                .clip(CircleShape)
                .background(Color(0xFF448AFF))
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDrag = { _, dragAmount ->
                            // TODO: replace with animatable.snapTo(animatable.value + dragAmount)
                            offset += dragAmount
                        },
                        onDragEnd = {
                            // TODO: animate back to center with spring()
                            scope.launch {
                                offset = Offset.Zero
                            }
                        }
                    )
                }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAnimationsExerciseScreen() {
    MaterialTheme {
        AnimationsExerciseScreen()
    }
}
