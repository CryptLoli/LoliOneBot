package io.github.crypt_loli.loli_onebot.api_dsl

import io.github.crypt_loli.loli_onebot.OneBotClientApi
import io.github.crypt_loli.loli_onebot.entity.api.account.GetLoginInfo

suspend fun OneBotClientApi.getLoginInfo() = sendWaiting(
    entity = GetLoginInfo()
).decode<GetLoginInfo.Params>()