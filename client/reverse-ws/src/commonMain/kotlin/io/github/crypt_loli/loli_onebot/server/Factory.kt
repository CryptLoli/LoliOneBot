package io.github.crypt_loli.loli_onebot.server

import io.github.crypt_loli.loli_onebot.server.module.ReverseWSConnection
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.websocket.*
import io.ktor.websocket.*
import kotlinx.coroutines.isActive

/**
 * 附加到外部 ktor-server 上
 * 请务必确保该实例已安装 WebSockets 插件
 */
fun Route.applyLoliOneBotServer(
    path: String = "/",
    accessToken: String? = null,
    system: LoliOneBotClientReverseWS
) {
    route(path) {
        accessToken?.takeIf { it.isNotEmpty() }?.also { accessToken ->
            install(createRouteScopedPlugin("AuthPlugin") {
                onCall { call ->
                    val auth = call.request.headers[HttpHeaders.Authorization] ?: run {
                        call.respond(HttpStatusCode.Unauthorized)
                        return@onCall
                    }

                    if (auth != "Bearer $accessToken") {
                        call.respond(HttpStatusCode.Forbidden)
                        return@onCall
                    }
                }
            })
        }
        webSocket {
            val client = ReverseWSConnection(system, this)
            system.listener.onClientOnline(client)

            if (isActive) {
                system.clients += client

                val result = runCatching {
                    for (frame in incoming) {
                        when (frame) {
                            is Frame.Text -> client.onTextReceived(frame.readText())
                            else -> {}
                        }
                    }
                }

                client.onDisconnect()
                system.clients -= client
                system.listener.onClientOffline(client, result.exceptionOrNull())
            }
        }
    }
}

fun <TEngine : ApplicationEngine, TConfiguration : ApplicationEngine.Configuration> LoliOneBotClientReverseWS.createWSServer(
    factory: ApplicationEngineFactory<TEngine, TConfiguration>,
    host: String = "0.0.0.0",
    port: Int = 8080,
    path: String = "/",
    accessToken: String? = null
) = embeddedServer(factory = factory, host = host, port = port) {
    install(WebSockets)
    routing {
        applyLoliOneBotServer(path, accessToken, this@createWSServer)
    }
}

suspend fun <TEngine : ApplicationEngine, TConfiguration : ApplicationEngine.Configuration> LoliOneBotClientReverseWS.createWSServerAndStart(
    factory: ApplicationEngineFactory<TEngine, TConfiguration>,
    host: String = "0.0.0.0",
    port: Int = 8080,
    path: String = "/",
    accessToken: String? = null
) = createWSServer(factory, host, port, path, accessToken).startSuspend(wait = false)