package com.pokedex.exception;

public class ErrorResponse {

    private boolean error;
    private String message;
    private int statusCode;

    public ErrorResponse() {}

    public ErrorResponse(boolean error, String message, int statusCode) {
        this.error = error;
        this.message = message;
        this.statusCode = statusCode;
    }

    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private boolean error;
        private String message;
        private int statusCode;

        private Builder() {}

        public Builder error(boolean error) {
            this.error = error;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder statusCode(int statusCode) {
            this.statusCode = statusCode;
            return this;
        }

        public ErrorResponse build() {
            return new ErrorResponse(error, message, statusCode);
        }
    }
}
