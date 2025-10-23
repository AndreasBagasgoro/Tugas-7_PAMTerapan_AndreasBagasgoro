// File: app/src/main/java/com/filkom/mycv2/MainActivity.kt
package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.filkom.mycv2.ui.theme.MyCV2Theme
import com.filkom.mycv2.screen.LoginScreen
import com.filkom.mycv2.screen.DaftarScreen
import com.filkom.mycv2.screen.DetailScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCV2Theme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "login",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("login") {
                            LoginScreen(navController)
                        }
                        composable("register") {
                            DaftarScreen(navController)
                        }
                        composable("detail/{nim}/{nama}") { backStackEntry ->
                            val nim = backStackEntry.arguments?.getString("nim")
                            val nama = backStackEntry.arguments?.getString("nama")
                            DetailScreen(navController, nim, nama)
                        }
                        composable("detail/{nim}/{nama}/{email}/{alamat}") { backStackEntry ->
                            val nim = backStackEntry.arguments?.getString("nim")
                            val nama = backStackEntry.arguments?.getString("nama")
                            val email = backStackEntry.arguments?.getString("email")
                            val alamat = backStackEntry.arguments?.getString("alamat")
                            DetailScreen(navController, nim, nama, email, alamat)
                        }
                    }
                }
            }
        }
    }
}
