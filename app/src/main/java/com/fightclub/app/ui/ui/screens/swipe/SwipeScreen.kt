package com.fightclub.app.ui.ui.screens.swipe

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.fightclub.app.ui.ui.components.FighterCard
import com.fightclub.app.viewmodel.SwipeViewModel
import kotlinx.coroutines.launch

@Composable
fun SwipeScreen(
    navController: NavController,
    viewModel: SwipeViewModel = viewModel()
) {

    val fighters by viewModel.fighters.collectAsState()
    val scope = rememberCoroutineScope()
    var offsetX = remember { Animatable(0f) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        fighters.take(3).reversed().forEachIndexed { index, fighter ->

            val scale = 1f - (index * 0.05f)
            val yOffset = (index * 20).dp

            FighterCard(
                fighter = fighter,
                modifier = Modifier
                    .offset(y = yOffset)
                    .graphicsLayer {

                        scaleX = scale
                        scaleY = scale


                        if (index == 0) {
                            translationX = offsetX.value
                            translationY = offsetX.value / 40

                        }
                    }
                    .pointerInput(index) {

                        if (index == 0) {

                            detectDragGestures(

                                onDrag = { change, dragAmount ->
                                    change.consume()
                                    scope.launch {
                                        offsetX.snapTo(offsetX.value + dragAmount.x)
                                    }
                                },

                                onDragEnd = {
                                    when {
                                        offsetX.value > 300 -> {
                                            //RIGHT SWIPE
                                            scope.launch {
                                                offsetX.animateTo(
                                                    targetValue = 1000f,
                                                    animationSpec = tween(300)
                                                )
                                                viewModel.removeTopFighter()
                                                offsetX.snapTo(0f)
                                            }
                                        }

                                        offsetX.value < -300 -> {
                                            //LEFT SWIPE
                                            scope.launch {
                                                offsetX.animateTo(
                                                    targetValue = -1000f,
                                                    animationSpec = tween(300)
                                                )
                                                viewModel.removeTopFighter()
                                                offsetX.snapTo(0f)
                                            }
                                        }

                                        else -> {
                                            //RETURN BACK
                                            scope.launch {
                                                offsetX.animateTo(
                                                    targetValue = 0f,
                                                    animationSpec = tween(300)
                                                )
                                            }
                                        }
                                    }
                                }

                            )
                        }
                    }
            )

        }
    }

}
