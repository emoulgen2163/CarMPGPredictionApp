package com.emoulgen.carmpgpredictionapp.ui.navigation

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object CarDetail : Screen("car_detail/{carName}") {
        fun createRoute(carName: String): String = "car_detail/${carName.encodeForRoute()}"
    }
}

private fun String.encodeForRoute(): String =
    java.net.URLEncoder.encode(this, "UTF-8")
