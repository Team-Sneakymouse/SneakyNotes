package com.sneakynotes

import com.sneakynotes.commands.CommandNote
import com.sneakyutils.signals.ChronicleEvent
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockbukkit.mockbukkit.MockBukkit
import org.mockbukkit.mockbukkit.ServerMock

/** sneakynotes.note_placed as the recorder receives it. */
class NoteReportTest {
    class Recorder : Listener {
        val heard = mutableListOf<ChronicleEvent>()

        @EventHandler
        fun on(event: ChronicleEvent) {
            heard += event
        }
    }

    private lateinit var server: ServerMock
    private val recorder = Recorder()

    @BeforeEach
    fun setUp() {
        server = MockBukkit.mock()
        server.pluginManager.registerEvents(recorder, MockBukkit.createMockPlugin("Recorder"))
    }

    @AfterEach
    fun tearDown() = MockBukkit.unmock()

    @Test
    fun aNoteIsItsPlacersTextThatNobodyHeard() {
        val writer = server.addPlayer("writer")

        CommandNote.reportNote(writer, "Meet me at the docks")

        val event = recorder.heard.single()
        assertEquals("sneakynotes.note_placed", event.type)
        assertEquals(writer.uniqueId, event.actor?.account)
        assertEquals("Meet me at the docks", event.text)
        assertEquals(emptyList<Any>(), event.hearers)
        assertNull(event.place, "where the writer stands, left to the recorder")
    }
}
