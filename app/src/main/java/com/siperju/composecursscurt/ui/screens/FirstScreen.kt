package com.siperju.composecursscurt.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.siperju.composecursscurt.ui.navigation.Screens


@Composable
fun FirstScreen(onClick: () -> Unit){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text(text = "Go to Next Screen", modifier = Modifier.fillMaxWidth().clickable {
            onClick()
        }
        )
    }
}