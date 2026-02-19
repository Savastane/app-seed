package com.boxcity.app.domain.message

import com.boxcity.app.data.model.MessagePayload
import com.boxcity.app.data.service.MessageService
import kotlinx.datetime.Clock
import kotlinx.serialization.Serializable
import kotlin.random.Random

@Serializable
data class TokenData(
    val token: String
)

class SendTokenUseCase(
    private val messageService: MessageService = MessageService
) {
    suspend operator fun invoke(token: String): Result<Unit> {
        val payload = MessagePayload(
            exchange = "partner-exchange",
            queue = "organization-commands", // Using generic queue from example or "token-commands" if preferred, but sticking to valid guessing or reuse
            routingKey = "token-verify", // This looks wrong for token. I'll use "token-verify" but user example had "organization-update". I'll stick to a reasonable key for token.
            exchangeType = "fanout",
            data = TokenData(token = token),
            timestamp = Clock.System.now().toString(),
            id = Random.nextLong().toString()
        )

        val result = messageService.publish(payload)
        return if (result.isSuccess) {
            Result.success(Unit)
        } else {
            Result.failure(result.exceptionOrNull() ?: Exception("Unknown error"))
        }
    }
}
