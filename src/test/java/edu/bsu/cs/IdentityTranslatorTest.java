package edu.bsu.cs;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IdentityTranslatorTest {

    @Test
    void translate_returnSameString() {
        IdentityTranslator translator = new IdentityTranslator();
        assertEquals("Fallow", translator.translate("Fallow"));
    }

    @Test
    void translate_emptyString() {
        IdentityTranslator translator = new IdentityTranslator();
        assertEquals("", translator.translate(""));
    }
}
