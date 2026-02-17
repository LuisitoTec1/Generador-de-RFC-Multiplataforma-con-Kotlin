package com.example.rfcult

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform