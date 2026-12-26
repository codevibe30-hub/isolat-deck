package com.musedeck.app

import org.junit.Assert.assertEquals
import org.junit.Test

class PresetSitesTest {
    @Test fun presetClaudeGptGemini() {
        assertEquals(
            listOf(
                "Claude" to "https://claude.ai",
                "ChatGPT" to "https://chatgpt.com",
                "Gemini" to "https://gemini.google.com"
            ),
            PRESET_SITES.map { it.name to it.url }
        )
    }

    @Test fun installBaruDapatTigaPreset() {
        assertEquals(PRESET_SITES, presetsToSeed(emptyList(), false))
    }

    @Test fun installOverTidakDuplikatHostYangSudahAda() {
        val seeded = presetsToSeed(
            listOf("https://claude.ai", "https://contoh.com"),
            alreadySeeded = false
        )
        assertEquals(listOf("ChatGPT", "Gemini"), seeded.map { it.name })
    }

    @Test fun hostWwwDianggapSama() {
        val seeded = presetsToSeed(
            listOf("https://www.chatgpt.com/c/123"),
            alreadySeeded = false
        )
        assertEquals(listOf("Claude", "Gemini"), seeded.map { it.name })
    }

    @Test fun sesudahSekaliJalanTidakHidupLagi() {
        // Pengguna menghapus semua preset: penanda persisten
        // mencegah preset muncul lagi tiap aplikasi dibuka.
        assertEquals(emptyList<PresetSite>(), presetsToSeed(emptyList(), true))
        assertEquals(
            emptyList<PresetSite>(),
            presetsToSeed(listOf("https://contoh.com"), true)
        )
    }

    @Test fun namaUnikUntukAkunKedua() {
        assertEquals("Claude", uniqueSiteName("Claude", listOf("Toko 1")))
        assertEquals(
            "Claude 2",
            uniqueSiteName("Claude", listOf("Claude", "Gemini"))
        )
        assertEquals(
            "Claude 3",
            uniqueSiteName("Claude", listOf("claude", "Claude 2"))
        )
    }
}
