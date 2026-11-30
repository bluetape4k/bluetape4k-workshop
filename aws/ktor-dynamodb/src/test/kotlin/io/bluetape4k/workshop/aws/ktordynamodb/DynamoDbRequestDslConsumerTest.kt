package io.bluetape4k.workshop.aws.ktordynamodb

import aws.sdk.kotlin.services.dynamodb.model.AttributeValue
import io.bluetape4k.assertions.assertFailsWith
import io.bluetape4k.assertions.shouldBeEqualTo
import io.bluetape4k.aws.kotlin.dynamodb.model.deleteItemRequestOf
import io.bluetape4k.aws.kotlin.dynamodb.model.describeTableRequestOf
import io.bluetape4k.aws.kotlin.dynamodb.model.updateItemRequestOf
import org.junit.jupiter.api.Test

class DynamoDbRequestDslConsumerTest {

    @Test
    fun `shared helper converts Any key values for DynamoDB requests`() {
        val request = deleteItemRequestOf(
            tableName = "order-sessions",
            key = mapOf("id" to "order-1001"),
        )

        request.tableName shouldBeEqualTo "order-sessions"
        request.key?.getValue("id") shouldBeEqualTo AttributeValue.S("order-1001")
    }

    @Test
    fun `shared helper preserves table name in describe request`() {
        describeTableRequestOf("order-sessions").tableName shouldBeEqualTo "order-sessions"
    }

    @Test
    fun `shared helper validates required request fields at consumer boundary`() {
        assertFailsWith<IllegalArgumentException> {
            deleteItemRequestOf(
                tableName = "",
                key = mapOf("id" to "order-1001"),
            )
        }

        assertFailsWith<IllegalArgumentException> {
            updateItemRequestOf(
                tableName = "order-sessions",
                key = mapOf("id" to "order-1001"),
                updateExpression = "SET #status = :status",
                expressionAttributeValues = emptyMap(),
            )
        }
    }
}
