package com.fightclub.app.ui.ui.screens.swipe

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


@Composable
fun SwipeScreen(
    navController: NavController,
    viewModel: SwipeViewModel = viewModel()
) {

    val fighters by viewModel.fighters.collectAsState()
    var offsetX by remember { mutableStateOf(0f) }

    Box(
        modifier = Modifier.fillMaxSize().padding(24.dp)
    ){
        if (fighters.isNotEmpty()) {

            val fighter = fighters.first()

            FighterCard(
                fighter = fighter,
                modifier = Modifier.graphicsLayer {
                    translationX = offsetX
                    rotationZ = offsetX / 60
                }
                    .pointerInput(Unit) {

                        detectDragGestures (

                            onDrag = { change, dragAmount ->
                            change.consume()
                            offsetX += dragAmount.x
                            },

                            onDragEnd = {
                                if (offsetX > 300) {
                                    //Swipe Right
                                    viewModel.removeTopFighter()
                                }

                                else if (offsetX < -300) {
                                    //Swipe Left
                                    viewModel.removeTopFighter()
                                }

                                offsetX = 0f

                            }

                        )
                    }
            )

        }
    }

}
