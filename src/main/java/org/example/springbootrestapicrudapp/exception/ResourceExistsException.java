package org.example.springbootrestapicrudapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 • Exception thrown when an attempt is made to create a resource that already exists.
 • Indicates an HTTP 409 Conflict status.
 */
@ResponseStatus(HttpStatus.CONFLICT)
public class ResourceExistsException extends Exception {

    /**
     * Constructs a new {@code ResourceExistsException} with the specified message.
     *
     * @param message The detail message. The detail message is saved for later retrieval by the {@link #getMessage()} method.
     */
    public ResourceExistsException(String message) {
        super(message);
    }
}
