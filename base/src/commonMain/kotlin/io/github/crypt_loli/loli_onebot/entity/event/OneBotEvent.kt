package io.github.crypt_loli.loli_onebot.entity.event

import io.github.crypt_loli.loli_onebot.OneBotApi
import io.github.crypt_loli.loli_onebot.utils.serializer.InstantLongSSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import kotlinx.serialization.json.JsonObject
import kotlin.time.Instant

/**
 * @param selfId 自身账号
 * @param time 事件发出时间
 */
@Serializable
open class OneBotEvent(
    @Serializable(with = InstantLongSSerializer::class)
    open var time: Instant = Instant.DISTANT_PAST,
    @SerialName("self_id")
    open var selfId: Long = 0L
) {
    /**
     * 原始数据, 仅作为 接受方 / `encode`过一次发送方 时存在
     */
    @Transient
    lateinit var raw: JsonObject
    @Transient
    lateinit var api: OneBotApi
}