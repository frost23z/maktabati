package me.zayedbinhasan.maktabati

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform