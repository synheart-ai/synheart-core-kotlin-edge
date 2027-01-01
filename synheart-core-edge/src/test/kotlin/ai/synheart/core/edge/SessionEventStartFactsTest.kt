// SPDX-License-Identifier: Apache-2.0
// Copyright (c) Synheart AI Inc. and contributors.

package ai.synheart.core.edge

import ai.synheart.core.edge.models.SessionEvent
import ai.synheart.core.edge.models.SessionKind
import ai.synheart.core.edge.models.SessionOrigin
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class SessionEventStartFactsTest {

    @Test
    fun `started and summary say how the session was started`() {
        val started = SessionEvent.Started("s1", 10L, SessionOrigin.EDGE, SessionKind.KEYBOARD, 1800)
        val summary = SessionEvent.Summary("s1", 900, emptyMap(), SessionOrigin.EDGE, SessionKind.KEYBOARD, 1800)

        for (json in listOf(started.toJson(), summary.toJson())) {
            assertEquals("EDGE", json.getString("origin"))
            assertEquals("KEYBOARD", json.getString("kind"))
            assertEquals(1800, json.getInt("duration_target_sec"))
        }
    }

    @Test
    fun `facts that are not known are left out`() {
        val jsons = listOf(SessionEvent.Started("s1", 10L).toJson(), SessionEvent.Summary("s1", 900, emptyMap()).toJson())
        for (json in jsons) {
            for (key in listOf("origin", "kind", "duration_target_sec")) assertFalse(json.has(key))
        }
    }
}
