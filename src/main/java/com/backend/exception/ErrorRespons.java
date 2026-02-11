package com.backend.exception;

public record ErrorRespons(
		
        Integer status,
        String message,
        Long timestamp
) {}
