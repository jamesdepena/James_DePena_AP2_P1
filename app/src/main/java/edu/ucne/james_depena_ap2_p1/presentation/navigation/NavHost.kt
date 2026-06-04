package edu.ucne.james_depena_ap2_p1.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import edu.ucne.james_depena_ap2_p1.presentation.edit.EditScreen
import edu.ucne.james_depena_ap2_p1.presentation.list.ListScreen

@Composable
fun NavHost (
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.BorrameList
    ) {
        composable<Screen.BorrameList> {
            ListScreen(
                onNew = {
                    navController.navigate(Screen.BorrameForm(0))
                },
                onNavigateToEdit = { id ->
                    navController.navigate(Screen.BorrameForm(id))
                },
                onAddBorrame = {
                    navController.navigate(Screen.BorrameForm(0))
                }
            )
        }

        composable<Screen.BorrameForm> {
            EditScreen(
                onBack = {
                    navController.navigate(Screen.BorrameList) {
                        popUpTo(Screen.BorrameList) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}