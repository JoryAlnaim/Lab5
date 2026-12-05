
package com.example.lab5.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CourseListRoute(
    onCourseClick: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Course List",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { onCourseClick("CSC402") }) {
            Text("CSC402")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { onCourseClick("CSC401") }) {
            Text("CSC401")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { onCourseClick("CSC403") }) {
            Text("CSC403")
        }
    }
}
