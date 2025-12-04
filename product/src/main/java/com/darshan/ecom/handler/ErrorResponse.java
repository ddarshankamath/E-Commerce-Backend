package com.darshan.ecom.handler;

import java.util.Map;

public record ErrorResponse(
        Map<String,String> errors
) {
}
