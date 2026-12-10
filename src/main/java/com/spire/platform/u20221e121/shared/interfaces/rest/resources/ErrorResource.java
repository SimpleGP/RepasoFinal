package com.spire.platform.u20221e121.shared.interfaces.rest.resources;

import java.time.LocalDateTime;

/** Structured error response without stack traces or SQL details. @author u20221e121 */
public record ErrorResource(LocalDateTime timestamp, int status, String error, String message, String path) {
}
