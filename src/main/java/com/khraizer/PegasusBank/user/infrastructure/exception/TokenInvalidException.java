package com.khraizer.PegasusBank.user.infrastructure.exception;

public class TokenInvalidException extends RuntimeException {
  public TokenInvalidException(String message) {
    super(message);
  }
}
