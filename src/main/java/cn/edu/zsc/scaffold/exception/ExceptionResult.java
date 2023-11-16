package cn.edu.zsc.scaffold.exception;

import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

/**
 * @author pengzheng
 */
@AllArgsConstructor
public class ExceptionResult {

    public final String message;

    public final Object code;

    public final LocalDateTime timestamp;

}
