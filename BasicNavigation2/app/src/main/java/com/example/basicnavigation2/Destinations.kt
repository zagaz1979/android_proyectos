package com.example.basicnavigation2

interface Destinations {
    val route: String
}

object Dashboard: Destinations {
    override val route = "Home"
}

object Details: Destinations {
    override val route = "Details"
}