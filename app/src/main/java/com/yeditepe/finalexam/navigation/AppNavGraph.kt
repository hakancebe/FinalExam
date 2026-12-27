package com.yeditepe.finalexam.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yeditepe.finalexam.ui.TaskDetailScreen
import com.yeditepe.finalexam.ui.TaskListScreen
import com.yeditepe.finalexam.ui.TaskRow
import com.yeditepe.finalexam.viewmodel.TaskViewModel

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "tasks"
    ) {

        // TODO 1: Add composable for "tasks"
        composable("tasks") {
            val viewModel: TaskViewModel = viewModel()
            Column() {
                viewModel.tasks.forEach { task ->
                    TaskRow(task, navController)
                }
            }
        }
            // TODO 2: Add composable for "taskDetail/{title}"
            composable("taskDetail/{title}") { entry ->
                val title = entry.arguments?.getString("title") ?: ""
                TaskDetailScreen(title = title)
            }

    }
}
