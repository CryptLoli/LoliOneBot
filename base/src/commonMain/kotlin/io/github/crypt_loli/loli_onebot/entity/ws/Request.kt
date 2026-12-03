package io.github.crypt_loli.loli_onebot.entity.ws

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

@Serializable
data class Request(
    val action: String,
    val params: JsonObject = EMPTY_PARAMS,
    val echo: String? = null
) {
    companion object {
        val EMPTY_PARAMS = JsonObject(emptyMap())
    }
}