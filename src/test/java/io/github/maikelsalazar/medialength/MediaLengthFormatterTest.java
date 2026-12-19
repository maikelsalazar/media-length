package io.github.maikelsalazar.medialength;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;
import java.util.Locale;

class MediaLengthFormatterTest {

    @ParameterizedTest
    @CsvSource({
            "0, 0, 0, 0",
            "0, 0, 1, 1",
            "0, 0, 59, 59",
            "0, 1, 0, 1:00",
            "0, 59, 1, 59:01",
            "0, 59, 59, 59:59",
            "1, 0, 0, 1:00:00",
            "1, 59, 10, 1:59:10",
            "23, 59, 59, 23:59:59",
            "24, 0, 0, 24:00:00",
            "25, 1, 2, 25:01:02",
            "100, 10, 59, 100:10:59"
    })
    void shouldFormat(
            long hours,
            long minutes,
            long seconds,
            String expectedFormat
    ) {
        Duration durationToFormat = Duration
                .ofHours(hours)
                .plusMinutes(minutes)
                .plusSeconds(seconds);

        assertEquals(expectedFormat, MediaLengthFormatter.format(durationToFormat));
    }

    @ParameterizedTest
    @CsvSource({
            "0, 0, 1, 500000000, 1",
            "0, 0, 59, 999999999, 59",
            "0, 59, 1, 999999999, 59:01",
            "0, 59, 59, 999999999, 59:59",
            "1, 59, 10, 500000000, 1:59:10"
    })
    void shouldFormatByTruncatingFractionalSeconds(
            long hours,
            long minutes,
            long seconds,
            long nanos,
            String expectedFormat
    ) {
        Duration durationToFormat = Duration
                .ofHours(hours)
                .plusMinutes(minutes)
                .plusSeconds(seconds)
                .plusNanos(nanos);

        assertEquals(expectedFormat, MediaLengthFormatter.format(durationToFormat));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "ar-EG",
            "fa-IR",
            "mr-IN",
            "th-TH-u-nu-thai"
    })
    void shouldFormatWithAsciiDigitsRegardlessOfDefaultLocale(
            String languageTag
    ) {
        Locale defaultLocale = Locale.getDefault();
        Duration durationToFormat = Duration
                .ofHours(1)
                .plusMinutes(5)
                .plusSeconds(9);

        try {
            Locale.setDefault(Locale.forLanguageTag(languageTag));

            assertEquals("1:05:09", MediaLengthFormatter.format(durationToFormat));
            assertEquals("5:09", MediaLengthFormatter.format(Duration.ofSeconds(309)));
        } finally {
            Locale.setDefault(defaultLocale);
        }
    }

    @Test
    void shouldRejectNullDuration() {
        assertThrows(
                MediaLengthFormatException.class,
                () -> MediaLengthFormatter.format(null)
        );
    }

    @Test
    void shouldRejectNegativeDuration() {
        assertThrows(
                MediaLengthFormatException.class,
                () -> MediaLengthFormatter.format(Duration.ofSeconds(-1))
        );
    }
}
