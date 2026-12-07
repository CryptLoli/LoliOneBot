package io.github.crypt_loli.loli_onebot.entity.array

import kotlinx.serialization.Transient
import kotlinx.serialization.json.JsonElement

abstract class ArrayEntity {
    open lateinit var raw: JsonElement
    @Transient
    open var baseType: String = ""
    abstract fun encode(): JsonElement
}