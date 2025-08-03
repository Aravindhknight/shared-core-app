package com.aravidh.sharedcoreapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform