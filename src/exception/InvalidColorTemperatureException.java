package exception;

public class InvalidColorTemperatureException extends RuntimeException {
  public InvalidColorTemperatureException(String message) {
    super(message);
  }
}
