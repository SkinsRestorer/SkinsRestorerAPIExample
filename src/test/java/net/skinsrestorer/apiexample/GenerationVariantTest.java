package net.skinsrestorer.apiexample;

import net.skinsrestorer.api.property.SkinVariant;
import org.junit.jupiter.api.Test;

import static net.skinsrestorer.apiexample.SkinsRestorerAPIExample.generationVariant;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GenerationVariantTest {
    @Test
    void allowsAutomaticDetectionOrAnExplicitVariant() {
        assertNull(generationVariant(new String[]{"genskin", "url"}));
        assertEquals(SkinVariant.CLASSIC, generationVariant(new String[]{"genskin", "url", "Steve"}));
        assertEquals(SkinVariant.CLASSIC, generationVariant(new String[]{"genskin", "url", "classic"}));
        assertEquals(SkinVariant.SLIM, generationVariant(new String[]{"genskin", "url", "SLIM"}));
    }

    @Test
    void rejectsMalformedCommandsBeforeSendingARequest() {
        assertThrows(IllegalArgumentException.class, () -> generationVariant(new String[]{"genskin"}));
        assertThrows(IllegalArgumentException.class, () -> generationVariant(new String[]{"genskin", "url", "unknown"}));
        assertThrows(IllegalArgumentException.class, () -> generationVariant(new String[]{"genskin", "url", "slim", "extra"}));
    }
}
