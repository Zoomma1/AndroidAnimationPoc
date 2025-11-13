package isep.fr.vige63118.androidanimationpoc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.util.fastRoundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { DemoAnimationsApp() }
    }
}

@Composable
fun DemoAnimationsApp() {
    MaterialTheme {
        Surface(Modifier.fillMaxSize()) {
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Text("Android Animations POC (Compose)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                AnimatedLikeButton()
                RevealCard()
                SwitchShape()
                PulsingDot()
                DraggableBubble()
            }
        }
    }
}

/** Like button */
@Composable
fun AnimatedLikeButton() {
    var liked by rememberSaveable { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (liked) 1.2f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "like-scale"
    )
    val color by animateColorAsState(
        targetValue = if (liked) Color(0xFFE91E63) else Color.Gray,
        animationSpec = tween(250),
        label = "like-color"
    )

    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Like button:", fontWeight = FontWeight.SemiBold)
        IconButton(onClick = { liked = !liked }, modifier = Modifier.graphicsLayer(scaleX = scale, scaleY = scale)) {
            Icon(Icons.Default.Favorite, contentDescription = null, tint = color)
        }
    }
}

/**Hidden card */
@Composable
fun RevealCard() {
    var visible by rememberSaveable { mutableStateOf(false) }
    Column {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Reveal card:", fontWeight = FontWeight.SemiBold)
            Button(onClick = { visible = !visible }) { Text(if (visible) "Hide" else "Show") }
        }
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            Card(Modifier.fillMaxWidth().padding(top = 8.dp)) {
                Text("Hello, animations!", Modifier.padding(16.dp))
            }
        }
    }
}

/** Shape and color shifter */
@Composable
fun SwitchShape() {
    var round by rememberSaveable { mutableStateOf(false) }
    val transition = updateTransition(targetState = round, label = "shape")
    val corner by transition.animateDp(label = "corner") { if (it) 24.dp else 0.dp }
    val bg by transition.animateColor(label = "bg") { if (it) Color(0xFF03DAC6) else Color(0xFF6200EE) }

    Column {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Switch shape:", fontWeight = FontWeight.SemiBold)
            Button(onClick = { round = !round }) { Text("Toggle") }
        }
        Box(
            Modifier
                .padding(16.dp)
                .size(120.dp)
                .clip(RoundedCornerShape(corner))
                .background(bg)
        )
    }
}

/** Pulsing dot */
@Composable
fun PulsingDot() {
    val infinite = rememberInfiniteTransition(label = "pulse")
    val alpha by infinite.animateFloat(
        initialValue = 0.3f, targetValue = 1f,
        animationSpec = infiniteRepeatable(animation = tween(800), repeatMode = RepeatMode.Reverse),
        label = "alpha"
    )
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Pulsing dot:", fontWeight = FontWeight.SemiBold)
        Box(
            Modifier
                .size(24.dp)
                .background(Color.Red.copy(alpha = alpha), CircleShape)
        )
    }
}

/** Draggable bubble */
@Composable
fun DraggableBubble() {
    val scope = rememberCoroutineScope()
    val anim = remember { Animatable(Offset.Zero, Offset.VectorConverter) }
    val sizePx = with(LocalDensity.current) { 64.dp.toPx() }

    val dragMod = Modifier.pointerInput(Unit) {
        detectDragGestures(
            onDrag = { _, dragAmount ->
                scope.launch { anim.snapTo(anim.value + dragAmount) }
            },
            onDragEnd = {
                scope.launch { anim.animateTo(Offset.Zero, animationSpec = spring(stiffness = Spring.StiffnessLow)) }
            }
        )
    }
    Column {
        Text("Draggable bubble:", fontWeight = FontWeight.SemiBold)
        Box(Modifier.fillMaxWidth().height(160.dp).background(Color(0xFFF5F5F5))) {
            Box(
                Modifier
                    .offset { IntOffset(anim.value.x.fastRoundToInt(), anim.value.y.fastRoundToInt()) }
                    .then(dragMod)
                    .size(64.dp)
                    .background(Color(0xFF448AFF), CircleShape)
            )
        }
    }
}
