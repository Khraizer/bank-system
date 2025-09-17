package com.khraizer.PegasusBank.user.infrastructure.exception;

public class TokenExpiredException extends RuntimeException {
  public TokenExpiredException(String message) {
    super(message);
  }
}
