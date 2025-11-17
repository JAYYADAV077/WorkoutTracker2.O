package com.example.workouttracker.ui.screen.logworkout

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.workouttracker.ui.theme.MyGrey
import com.example.workouttracker.R
import com.example.workouttracker.ui.theme.MyBlue


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogWorkout(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {

        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MyGrey,
                titleContentColor = Color.White,
            ),
            title = { Text("Log Workout") },
            actions = {
                Box(
                    modifier = Modifier
                        .clip(shape = RoundedCornerShape(10.dp))
                        .background(color = MyBlue)
                        .padding(10.dp)
                ) {
                    Text(
                        text = "Finish",
                        color = Color.White,
                        fontSize = 18.sp
                    )
                }
            }
        )

        LogWorkoutScreen()

    }
}

@Composable
fun LogWorkoutScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Black)
            .padding(horizontal = 15.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(150.dp))

        Image(
            painter = painterResource(id = R.drawable.exercise_24dp_e3e3e3_fill0_wght400_grad0_opsz24),
            contentDescription = "",
            modifier = Modifier.size(50.dp)
                .alpha(0.7f)


            )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Get Started",
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(8.dp))


      Text(
          text = "Add an exercise to Start your workout",
          color =  Color.White.copy(alpha = 0.5f),
          fontSize = 15.sp

      )

        Spacer(modifier = Modifier.height(35.dp))

        Box(
            modifier = Modifier.fillMaxWidth()
                .clip(shape = RoundedCornerShape(10.dp))
                .background(color = MyBlue)
                .padding(12.dp)

        ) {
            Text(
                text = " + Add Exercise",
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 18.sp
            )


        }

        Spacer(modifier = Modifier.height(15.dp))


        Box(
            modifier = Modifier.clip(shape = RoundedCornerShape(10.dp))
                .background(color = MyGrey)
                .padding(12.dp)
                .padding(horizontal = 10.dp )

        ) {
            Text(
                text = "Discard Workout",
                color = Color.Red,
                fontSize = 18.sp
            )


        }


    }
}


@Preview(showBackground = true)
@Composable
private fun Uii() {
    LogWorkoutScreen()
}