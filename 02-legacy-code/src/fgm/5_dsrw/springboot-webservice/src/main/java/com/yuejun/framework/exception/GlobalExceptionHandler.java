package com.yuejun.framework.exception;


import com.yuejun.util.Result;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolationException;
import javax.validation.ValidationException;

/**
 * @ClassName GlobalExceptionHandler
 * @Description TODO
 * @Author mengmiangaoshou
 * @Date 2021/3/25 0025 16:46
 * @Version 1.0
 **/
@Component
@RestControllerAdvice
public class GlobalExceptionHandler {

    private final static Log logger = LogFactory.getLog(GlobalExceptionHandler.class);

    public static final int ERROR_CODE = 500;
    public static final String ERROR_MSG = "MOM服务端异常.";


    /**
     * 处理Validated校验异常
     * <p>
     * 注: 常见的ConstraintViolationException异常， 也属于ValidationException异常
     *
     * @param e 捕获到的异常
     * @return 返回给前端的data
     */
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(value = {BindException.class, ValidationException.class, MethodArgumentNotValidException.class})
    public Result handleParameterVerificationException(Exception e) {
        FieldError fieldError = null;
        String msg = "";
        if (e instanceof MethodArgumentNotValidException) {
            BindingResult bindingResult = ((MethodArgumentNotValidException) e).getBindingResult();
            fieldError = bindingResult.getFieldError();
        } else if (e instanceof BindException) {
            fieldError = ((BindException) e).getFieldError();
        } else if (e instanceof ConstraintViolationException) {
            String message = e.getMessage();
            String field = "";
            String errMsg = "";
            if (!StringUtils.isEmpty(message)) {
                int lastIndex = message.lastIndexOf(':');
                int lastFieldIndex = message.lastIndexOf('.');
                if (lastFieldIndex > 0) {
                    field = message.substring(lastFieldIndex + 1,lastIndex);
                }
                if (lastIndex >= 0) {
                    errMsg = message.substring(lastIndex + 1).trim();
                }
            }
            msg = String.format("{参数名[%s]},%s", field, errMsg);
        } else {
            msg = e.getMessage();
        }

        if (fieldError != null) {
            msg = String.format("{参数名[%s]:参数值[%s]},%s", fieldError.getField(), fieldError.getRejectedValue() == null ? "" : fieldError.getRejectedValue(), fieldError.getDefaultMessage());
        }
        return Result.error(msg);
    }


    @ExceptionHandler(value = {NullPointerException.class,ClassCastException.class})
    public Result classCaserExceptionHandler(HttpServletRequest req, ClassCastException cce, NullPointerException npe) {
        return Result.error(ERROR_MSG);
    }

    @ExceptionHandler(value = BaseException.class)
    public Result defaultErrorHandler(BaseException e) {
        return Result.error(e.getErrorCode(),e.getMessage());
    }

    @ExceptionHandler(value = Exception.class)
    public Result defaultErrorHandler(Exception e) {
        return Result.error(e.getMessage());
    }
}
