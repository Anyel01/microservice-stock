package com.pragma.serviceStock.domain.exception;

public class FieldLengthExceededException extends RuntimeException {
  public FieldLengthExceededException(String message) {
    super(message);
  }
}
