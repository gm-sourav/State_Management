package com.example.jetpack_state_management

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StateManagementExm() {
    // remember keeps this value during recomposition
    // mutablestateof holds a value that can be change
    // & triggers recomposition when the value changes

    var score by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Score = $score", fontSize = 30.sp)
        Row(
            modifier = Modifier
        ) {
            Button(onClick = {
                score++
            },
                modifier = Modifier.weight(1f))
            {
                Text(text = "Increase")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = {
                score--
            },
                enabled = score > 0,
                modifier = Modifier.weight(1f)) {
                Text(text = "Decrease")
            }
        }
    }
}