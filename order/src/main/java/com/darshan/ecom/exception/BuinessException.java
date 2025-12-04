package com.darshan.ecom.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;
@EqualsAndHashCode(callSuper = true)
@Data
public class BuinessException extends RuntimeException {
    private final String msg;
}


