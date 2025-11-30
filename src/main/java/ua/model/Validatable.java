package ua.model;

import ua.exceptions.InvalidDataException;

public interface Validatable {
    void validate() throws InvalidDataException;
}
