package com.spire.platform.u20221e121.shared.interfaces.rest.resources;

import java.time.LocalDateTime;

/**
 * Structured error response without stack traces or SQL details.
 * @author u20221e121
 * @param timestamp time of error handling
 * @param status HTTP status code
 * @param error HTTP reason phrase
 * @param message English error description
 * @param path requested resource path
 */
public record ErrorResource(LocalDateTime timestamp, int status, String error, String message, String path) {
}
