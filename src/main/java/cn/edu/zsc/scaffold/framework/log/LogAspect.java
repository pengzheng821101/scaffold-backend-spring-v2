package cn.edu.zsc.scaffold.framework.log;

import cn.edu.zsc.scaffold.framework.RequestUtil;
import cn.edu.zsc.scaffold.framework.security.UserDetailsImpl;
import cn.edu.zsc.scaffold.module.supervise.domain.OperateLog;
import cn.edu.zsc.scaffold.module.supervise.repo.OperateLogRepo;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

/**
 * @author pengzheng
 */
@AllArgsConstructor
@Aspect
@Component
public class LogAspect {

    private static final Logger log = LoggerFactory.getLogger(LogAspect.class);

    private final OperateLogRepo repo;
    private final ObjectMapper objectMapper;

    @Pointcut("@annotation(cn.edu.zsc.scaffold.framework.log.Log)")
    public void logPointCut() {
    }

    @AfterReturning(pointcut = "logPointCut()", returning = "result")
    public void doAfterReturning(JoinPoint joinPoint, Object result) {
        handle(joinPoint, result, null);
    }

    @AfterThrowing(pointcut = "logPointCut()", throwing = "exception")
    public void afterThrowing(JoinPoint joinPoint, Throwable exception) {
        handle(joinPoint, null, exception);
    }

    public void handle(JoinPoint joinPoint, Object result, Throwable exception) {
        OperateLog operateLog = new OperateLog();
        try {
            Log annotation = getAnnotationLog(joinPoint);
            if (annotation == null) {
                return;
            }
            operateLog.module = annotation.module();
            operateLog.action = annotation.action();
            getUserInfo(operateLog);
            HttpServletRequest request = RequestUtil.getRequest();
            operateLog.url = request.getRequestURI();
            if (operateLog.action == Log.Action.删除 || operateLog.action == Log.Action.查询) {
                operateLog.params = objectMapper.writeValueAsString(result);
            } else {
                operateLog.params = requestParamsToString(request);
//                operateLog.params = objectMapper.writeValueAsString(request.getParameterMap());
            }
            operateLog.operateTime = LocalDateTime.now();
            operateLog.method = getMethodToString(joinPoint);
            if (exception == null) {
                operateLog.result = OperateLog.Result.成功;
            } else {
                operateLog.result = OperateLog.Result.失败;
                StringWriter sw = new StringWriter();
                PrintWriter pw = new PrintWriter(sw);
                pw.println(exception.getMessage());
                exception.printStackTrace(pw);
                operateLog.message = sw.toString();
            }
            repo.save(operateLog);
        } catch (Exception e) {
            log.error("==OperateLog异常==");
            log.error("异常信息:{}", e.getMessage());
            e.printStackTrace();
        }

    }

    private void getUserInfo(OperateLog operateLog) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof AnonymousAuthenticationToken) {
            operateLog.username = "anonymous";
            operateLog.name = "anonymous";
            operateLog.deptName = "anonymous";
        } else {
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            operateLog.username = userDetails.username;
            operateLog.name = userDetails.name;
            operateLog.deptName = userDetails.identity.dept.name;
        }
    }

    private Log getAnnotationLog(JoinPoint joinPoint) {
        Signature signature = joinPoint.getSignature();
        MethodSignature methodSignature = (MethodSignature) signature;
        Method method = methodSignature.getMethod();

        if (method != null) {
            return method.getAnnotation(Log.class);
        }
        return null;
    }

    private String requestParamsToString(HttpServletRequest request) throws Exception {
        String json;
        String contentType = request.getContentType();
        if (contentType == null) {
            return "";
        }
        if (contentType.contains(MediaType.APPLICATION_JSON_VALUE)) {
            json = RequestUtil.readRequestContentToString();
        } else if (contentType.contains(MediaType.MULTIPART_FORM_DATA_VALUE)) {
            json = objectMapper.writeValueAsString(RequestUtil.getFileParams(request));
        } else {
            json = objectMapper.writeValueAsString(request.getParameterMap());
        }
        return json;
    }

    private String getMethodToString(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getName();
        String methodName = joinPoint.getSignature().getName();
        return className + "." + methodName + "()";
    }
}
