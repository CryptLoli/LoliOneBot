package io.github.crypt_loli.loli_onebot.entity.api.account

import io.github.crypt_loli.loli_onebot.entity.api.ApiBase
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class GetLoginInfo: ApiBase("get_login_info") {
    @Serializable
    data class Params(
        @SerialName("user_id")
        val userId: Long,
        val nickname: String
    )
}