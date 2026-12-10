package org.approvaltests.inline

import org.approvaltests.Approvals
import org.approvaltests.core.Options
import org.junit.jupiter.api.Test

class KotlinInlineHowToTest {

    @Test
    fun squaresInline() {
        // begin-snippet: inline_kotlin
        val squares = (1..3).map { "$it squared is ${it * it}" }
        val expected = """
            1 squared is 1
            2 squared is 4
            3 squared is 9
            """.trimIndent()
        Approvals.verify(squares.joinToString("\n"), Options().inline(expected))
        // end-snippet
    }
}
