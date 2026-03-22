package com.fightclub.app.ui.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.fightclub.app.domain.model.Fighter

@Composable
fun FighterCard(
    fighter: Fighter,
    modifier: Modifier = Modifier
){
    Box(
        modifier = modifier.fillMaxWidth().height(500.dp).background(color = Color.DarkGray,
            RoundedCornerShape(20.dp)
        ).padding(20.dp)
    ){
        Column (
            verticalArrangement = Arrangement.Bottom,
            modifier = Modifier.fillMaxSize()
        ){
            Text(
                text = fighter.name,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "height: ${fighter.height} cm",
                color = Color.White
            )

            Text(
                text = "Weight: ${fighter.weight} kg",
                color = Color.White
            )
        }
    }
}