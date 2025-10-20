package com.reactivo.tecnology.domain.model;

import com.reactivo.tecnology.domain.exceptions.DescriptionInvalidException;
import com.reactivo.tecnology.domain.exceptions.NameInvalidException;
import com.reactivo.tecnology.domain.utils.ErrorMessages;

import java.util.Objects;
import java.util.UUID;

public class Technology {
    private final String id;
    private final String name;
    private final String description;

    private Technology(String id, String name, String description) {
        if(name == null || name.trim().isEmpty()) {
            throw new NameInvalidException(ErrorMessages.NAME_NULL_OR_EMPTY);
        }
        if(name.length() > 50) {
            throw new NameInvalidException(ErrorMessages.NAME_TOO_LONG);
        }
        if(description == null || description.trim().isEmpty()) {
            throw new DescriptionInvalidException(ErrorMessages.DESCRIPTION_NULL_OR_EMPTY);
        }
        if(description.length() > 90) {
            throw new DescriptionInvalidException(ErrorMessages.DESCRIPTION_TOO_LONG);
        }
        this.id = id;
        this.name = name.trim();
        this.description = description.trim();
    }

    public static Technology create(String name, String description) {
        String generatedId = UUID.randomUUID().toString();
        return new Technology(generatedId, name, description);
    }

    public static Technology fromPersistence(String id, String name, String description) {
        return new Technology(id, name, description);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Technology)) return false;
        Technology that = (Technology) o;
        return name.equalsIgnoreCase(that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }


}
