package com.spring.ai.using.search.common.aop;

import com.spring.ai.using.search.common.exception.CustomException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

/**
 * AOP logger for method entry/exit, exceptions and execution time across controller/service/dao
 * layers.
 */
@Aspect
@Component
public class LoggerAspect {

  private final Logger log = LogManager.getLogger();

  private static final String EXPRESSION =
      "execution(* com.spring.ai.using.search..controller.*.*(..)) || "
          + "execution(* com.spring.ai.using.search..service.*.*(..)) || "
          + "execution(* com.spring.ai.using.search..dao.*.*(..))";

  private static final String CONTROLLER_EXPRESSION =
      "execution(* com.spring.ai.using.search..controller.*.*(..))";

  @Before(EXPRESSION)
  public void logBefore(JoinPoint joinPoint) {
    log.info("Method Start: {}", joinPoint.getSignature());
  }

  @After(EXPRESSION)
  public void logAfter(JoinPoint joinPoint) {
    log.info("Method End: {}", joinPoint.getSignature());
  }

  @AfterThrowing(value = CONTROLLER_EXPRESSION, throwing = "throwable")
  public void logExceptions(JoinPoint joinPoint, Throwable throwable) {
    String method = joinPoint.getSignature().toLongString();

    if (throwable instanceof CustomException customEx) {
      HttpStatus status = customEx.getHttpStatus();
      if (status == HttpStatus.INTERNAL_SERVER_ERROR) {
        log.error(
            "Internal Error in {}: {} | Detail: {}",
            method,
            customEx.getMessage(),
            customEx.getDetail());
      } else {
        log.warn(
            "Custom Exception in {}: {} | Detail: {}",
            method,
            customEx.getMessage(),
            customEx.getDetail());
      }
    } else {
      log.error("Unexpected Exception in {}: {}", method, throwable.getMessage(), throwable);
    }
  }

  @Around(CONTROLLER_EXPRESSION)
  public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
    MethodSignature signature = (MethodSignature) joinPoint.getSignature();
    String className = signature.getDeclaringType().getSimpleName();
    String methodName = signature.getName();

    StopWatch stopWatch = new StopWatch();
    stopWatch.start();
    Object result = joinPoint.proceed();
    stopWatch.stop();

    log.info(
        "Execution Time of class: {}, method: {}, time: {} ms",
        className,
        methodName,
        stopWatch.getTotalTimeMillis());

    return result;
  }
}
