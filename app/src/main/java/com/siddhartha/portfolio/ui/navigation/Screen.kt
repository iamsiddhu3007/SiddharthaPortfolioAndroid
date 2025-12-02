package com.siddhartha.portfolio.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object About : Screen("about")
    object Experience : Screen("experience")
    object Projects : Screen("projects")
    object Certifications : Screen("certifications")
    object Education : Screen("education")
    object Contact : Screen("contact")
}
