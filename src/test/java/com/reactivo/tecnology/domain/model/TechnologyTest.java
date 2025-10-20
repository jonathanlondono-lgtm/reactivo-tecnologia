package com.reactivo.tecnology.domain.model;

import com.reactivo.tecnology.domain.exceptions.DescriptionInvalidException;
import com.reactivo.tecnology.domain.exceptions.NameInvalidException;
import com.reactivo.tecnology.domain.utils.ErrorMessages;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TechnologyTest {

    @Test
    void create_withNullOrEmptyName_throwsNameInvalidException() {
        NameInvalidException ex1 = assertThrows(NameInvalidException.class, () -> Technology.create(null, "desc"));
        assertEquals(ErrorMessages.NAME_NULL_OR_EMPTY, ex1.getMessage());

        NameInvalidException ex2 = assertThrows(NameInvalidException.class, () -> Technology.create("", "desc"));
        assertEquals(ErrorMessages.NAME_NULL_OR_EMPTY, ex2.getMessage());

        NameInvalidException ex3 = assertThrows(NameInvalidException.class, () -> Technology.create("   ", "desc"));
        assertEquals(ErrorMessages.NAME_NULL_OR_EMPTY, ex3.getMessage());
    }

    @Test
    void create_withTooLongName_throwsNameInvalidException() {
        String longName = "a".repeat(51); // 51 chars
        NameInvalidException ex = assertThrows(NameInvalidException.class, () -> Technology.create(longName, "desc"));
        assertEquals(ErrorMessages.NAME_TOO_LONG, ex.getMessage());
    }

    @Test
    void create_withNullOrEmptyDescription_throwsDescriptionInvalidException() {
        DescriptionInvalidException ex1 = assertThrows(DescriptionInvalidException.class, () -> Technology.create("Name", null));
        assertEquals(ErrorMessages.DESCRIPTION_NULL_OR_EMPTY, ex1.getMessage());

        DescriptionInvalidException ex2 = assertThrows(DescriptionInvalidException.class, () -> Technology.create("Name", ""));
        assertEquals(ErrorMessages.DESCRIPTION_NULL_OR_EMPTY, ex2.getMessage());

        DescriptionInvalidException ex3 = assertThrows(DescriptionInvalidException.class, () -> Technology.create("Name", "   "));
        assertEquals(ErrorMessages.DESCRIPTION_NULL_OR_EMPTY, ex3.getMessage());
    }

    @Test
    void create_withTooLongDescription_throwsDescriptionInvalidException() {
        String longDesc = "d".repeat(91); // 91 chars
        DescriptionInvalidException ex = assertThrows(DescriptionInvalidException.class, () -> Technology.create("Name", longDesc));
        assertEquals(ErrorMessages.DESCRIPTION_TOO_LONG, ex.getMessage());
    }

    @Test
    void create_trimsValues_andGeneratesId() {
        Technology t = Technology.create(" Java ", " Librería ");
        assertNotNull(t.getId());
        assertEquals("Java", t.getName());
        assertEquals("Librería", t.getDescription());
    }

    @Test
    void equals_andHashCode_areCaseInsensitive_onName() {
        Technology t1 = Technology.fromPersistence("id-1", "React", "ui");
        Technology t2 = Technology.fromPersistence("id-2", "react", "another");

        assertEquals(t1, t2);
        assertEquals(t1.hashCode(), t2.hashCode());
    }
}

