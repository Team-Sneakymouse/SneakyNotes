package com.sneakynotes

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.TextComponent
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.TextDecoration
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class MessageFormatTest {
    private val template = "<gray>[Spy]</gray> <white>%player%</white> created a note: <italic>%text%</italic>"

    private fun spy(text: String) = formatMessage(template, mapOf("%player%" to "Jimmy", "%text%" to text))

    private fun plain(component: Component) = PlainTextComponentSerializer.plainText().serialize(component)

    private fun parts(component: Component): List<Component> = listOf(component) + component.children().flatMap { parts(it) }

    @Test
    fun `player text is shown as typed`() {
        listOf(
            "<click:run_command:'/help'>hi</click>",
            "\\u003cclick:run_command:'/help'>hi",
            "&chi <red>there</red>",
            "%player% and %text%",
        ).forEach { text ->
            val message = spy(text)
            assertEquals("[Spy] Jimmy created a note: $text", plain(message))
            parts(message).forEach { assertNull(it.clickEvent()) }
        }
    }

    @Test
    fun `the template keeps its own formatting`() {
        val parts = parts(spy("hello")).filterIsInstance<TextComponent>()
        assertTrue(parts.any { it.content() == "Jimmy" && it.color() == NamedTextColor.WHITE })
        assertTrue(parts.any { it.content() == "hello" && it.hasDecoration(TextDecoration.ITALIC) })
    }
}
