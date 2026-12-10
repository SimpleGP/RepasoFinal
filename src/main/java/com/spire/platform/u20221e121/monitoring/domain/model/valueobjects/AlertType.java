package com.spire.platform.u20221e121.monitoring.domain.model.valueobjects;

/**
 * Defines the alert types and their exam-specified order.
 * @author u20221e121
 */
public enum AlertType {
    /** Unsafe orbital task. */
    UNSAFE_ORBIT_TASK,
    /** Lost communication with a satellite node. */
    NODE_COMMUNICATION_LOST,
    /** System error, including an underutilized orbit window. */
    SYSTEM_ERROR,
    /** Other alert category. */
    OTHER
}
