package com.example.remediucp2.view.uicontroller

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.remediucp2.view.route.DestinasiDetailBuku
import com.example.remediucp2.view.route.DestinasiEntryBuku
import com.example.remediucp2.view.route.DestinasiHome
import com.example.remediucp2.view.route.DestinasiKategori

@Composable
fun PerpustakaanApp(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    HostNavigasi(navController = navController, modifier = modifier)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {

        composable(DestinasiHome.route) {
            HalamanHome(
                navigateToEntry = {
                    navController.navigate(DestinasiEntryBuku.route)
                },
                navigateToDetail = { bukuId ->
                    navController.navigate(
                        "${DestinasiDetailBuku.route}/$bukuId"
                    )
                }
            )
        }

        composable(DestinasiEntryBuku.route) {
            HalamanEntryBuku(
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = DestinasiDetailBuku.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiDetailBuku.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) {
            HalamanDetailBuku(
                navigateBack = { navController.navigateUp() },
                navigateToEdit = { /* belum dipakai */ }
            )
        }

        composable(DestinasiKategori.route) {
            HalamanKategori(
                navigateBack = { navController.popBackStack() }
            )
        }
    }
}
