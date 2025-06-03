package com.example.learningplatform.presentation.titleBar

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.learningplatform.R

@Composable
fun TitleBar(viewModel: TitleBarViewModel, navController: NavController) {
    val page = viewModel.title.observeAsState("")

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp, top = 24.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo",
            modifier = Modifier
                .padding(8.dp)
                .size(64.dp)
                .clickable {
                    navController.navigate("courses")
                },
            alignment = Alignment.CenterStart
        )
        Text(
            text = page.value,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(8.dp),
            textAlign = TextAlign.Right
        )
    }
}