package com.example.teskmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform