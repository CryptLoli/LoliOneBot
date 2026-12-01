package io.github.crypt_loli.loli_onebot.entity.array.type

import io.github.crypt_loli.loli_onebot.entity.array.ArrayEntity
import io.github.crypt_loli.loli_onebot.entity.array.ArrayEntityFactor
import io.github.crypt_loli.loli_onebot.entity.array.OneBotMessage
import io.github.crypt_loli.loli_onebot.utils.jsonSend
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.encodeToJsonElement

@Serializable
data class MentionEntity(
    @Serializable(with = IdSerializer::class)
    @SerialName("qq")
    val id: Long
): ArrayEntity() {
    @Transient
    override var baseType = factor.type
    override fun encode() = jsonSend.encodeToJsonElement(this)

    val isEveryone
        get() = id == EVERYONE

    companion object {
        const val EVERYONE = 0L

        val factor = ArrayEntityFactor("at", serializer())
        fun OneBotMessage.appendMention(id: Long) = add(MentionEntity(id))
        fun OneBotMessage.appendMentionEveryone() = appendMention(EVERYONE)
    }

    class IdSerializer: KSerializer<Long> {
        override val descriptor = PrimitiveSerialDescriptor("qq", PrimitiveKind.STRING)
        override fun serialize(encoder: Encoder, value: Long) {
            encoder.encodeString(if (value == EVERYONE) "all" else value.toString())
        }
        override fun deserialize(decoder: Decoder) = when (val raw = decoder.decodeString()) {
            "all" -> 0
            else -> raw.toLong()
        }
    }
}