package edu.ucne.james_depena_ap2_p1.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import edu.ucne.james_depena_ap2_p1.presentation.edit.EditEntityScreen
import edu.ucne.james_depena_ap2_p1.presentation.list.ListEntityScreen

@Composable
fun NavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "entity_list"
    ) {
        composable("entity_list") {
            ListEntityScreen(
                onAddEntity = {
                    navController.navigate("entity_form(0)")
                },
                onNavigateToEdit = { id ->
                    navController.navigate("entity_form(id)")
                }
            )
        }

        composable("entity_form") {
            EditEntityScreen(
                onBack = {
                    navController.navigate("entity_list") {
                        popUpTo("entity_list") {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}