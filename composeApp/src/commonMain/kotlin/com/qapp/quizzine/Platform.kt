package com.qapp.quizzine

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform