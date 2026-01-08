package com.fyndr.learncmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform