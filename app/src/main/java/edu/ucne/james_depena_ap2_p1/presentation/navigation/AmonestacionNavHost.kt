package edu.ucne.james_depena_ap2_p1.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import edu.ucne.james_depena_ap2_p1.presentation.edit.EditAmonestacionScreen
import edu.ucne.james_depena_ap2_p1.presentation.list.ListAmonestacionScreen

@Composable
fun AmonestacionNavHost (
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.AmonestacionList
    ) {
        composable<Screen.AmonestacionList> {
            ListAmonestacionScreen(
                goToAmonestacion = { id ->
                    navController.navigate(Screen.AmonestacionForm(id))
                },
                createAmonestacion = {
                    navController.navigate(Screen.AmonestacionForm(0))
                }
            )
        }

        composable<Screen.AmonestacionForm> {
            val args = it.toRoute<Screen.AmonestacionForm>()
            EditAmonestacionScreen(
                amonestacionId = args.amonestacionId,
                onBack = {
                    navController.navigate(Screen.AmonestacionList) {
                        popUpTo(Screen.AmonestacionList) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}