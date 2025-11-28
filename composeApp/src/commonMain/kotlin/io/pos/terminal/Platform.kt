package io.pos.terminal

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform