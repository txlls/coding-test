package com.code.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Unified response body for API responses
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseResult<T> {
    /**
     * Response code
     */
    private int code;
    
    /**
     * Response message
     */
    private String msg;
    
    /**
     * Response data
     */
    private T data;
    
    /**
     * Create success response with data
     * @param data Response data
     * @param <T> Data type
     * @return ResponseResult with success code and message
     */
    public static <T> ResponseResult<T> success(T data) {
        return new ResponseResult<>(200, "Success", data);
    }
    
    /**
     * Create success response with data and custom message
     * @param data Response data
     * @param msg Custom message
     * @param <T> Data type
     * @return ResponseResult with success code
     */
    public static <T> ResponseResult<T> success(T data, String msg) {
        return new ResponseResult<>(200, msg, data);
    }
    
    /**
     * Create error response with error message
     * @param msg Error message
     * @param <T> Data type
     * @return ResponseResult with error code
     */
    public static <T> ResponseResult<T> error(String msg) {
        return new ResponseResult<>(500, msg, null);
    }
    
    /**
     * Create error response with custom error code and message
     * @param code Error code
     * @param msg Error message
     * @param <T> Data type
     * @return ResponseResult with custom error code and message
     */
    public static <T> ResponseResult<T> error(int code, String msg) {
        return new ResponseResult<>(code, msg, null);
    }
    
    /**
     * Create error response with error code, message and data
     * @param code Error code
     * @param msg Error message
     * @param data Response data
     * @param <T> Data type
     * @return ResponseResult with custom error code, message and data
     */
    public static <T> ResponseResult<T> error(int code, String msg, T data) {
        return new ResponseResult<>(code, msg, data);
    }
}