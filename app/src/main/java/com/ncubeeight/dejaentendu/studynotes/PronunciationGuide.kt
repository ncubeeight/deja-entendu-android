package com.ncubeeight.dejaentendu.studynotes

import android.icu.text.Transliterator
import android.os.Build
import com.ncubeeight.dejaentendu.transcription.SupportedLanguage

/**
 * What the flashcard shows as "Pronunciation". In a 2026-12-08 test on a
 * Pixel 10 Pro (nano-v4-full, 10 words per language) Gemini Nano's spelled-out
 * guides were mostly wrong for Mandarin, Cantonese, French, German, Spanish
 * and Portuguese, and identical on every run, so regenerating didn't help.
 * Korean held up; Japanese already uses a dictionary reading (JapaneseReading).
 * Other languages haven't been tested and still show the model's guide.
 *
 * The model's guess is still generated and saved on the entry, only hidden, so
 * this applies to words saved earlier and can be relaxed later.
 */
object PronunciationGuide {

    /** The text to show for [term], or null to show no pronunciation at all. */
    fun shown(term: String, language: SupportedLanguage?, modelGuide: String): String? = when (language) {
        SupportedLanguage.CHINESE_TRADITIONAL, SupportedLanguage.CHINESE_SIMPLIFIED -> pinyin(term)
        // Not pinyin for Cantonese: that would give Mandarin readings.
        SupportedLanguage.CANTONESE_TRADITIONAL, SupportedLanguage.CANTONESE_SIMPLIFIED,
        SupportedLanguage.FRENCH, SupportedLanguage.GERMAN,
        SupportedLanguage.SPANISH, SupportedLanguage.SPANISH_LATIN_AMERICA,
        SupportedLanguage.PORTUGUESE,
        // A typed word with no language could be any of the above.
        null -> null
        else -> modelGuide
    }

    /**
     * Pinyin with tone marks from the system's ICU data, as iOS does with
     * Apple's. It reads character by character, so a character with more than
     * one reading can come out wrong, and neutral tones keep their full tone.
     * Needs Android 10; below that nothing is shown.
     */
    private fun pinyin(term: String): String? {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) return null
        val latin = Transliterator.getInstance("Han-Latin").transliterate(term).trim()
        // Nothing converted (not Chinese characters) means there's no reading to offer.
        return latin.takeIf { it.isNotEmpty() && it != term.trim() }
    }
}
