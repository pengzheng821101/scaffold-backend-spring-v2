package cn.edu.zsc.scaffold.framework;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/**
 * @author pengzheng
 */
public class RequestUtil {
    private static final Logger log = LoggerFactory.getLogger(RequestUtil.class);

    public static HttpServletRequest getRequest() {
        return (HttpServletRequest) RequestContextHolder.currentRequestAttributes()
            .resolveReference(RequestAttributes.REFERENCE_REQUEST);
    }

    public static HttpSession getSession() {
        return (HttpSession) RequestContextHolder.currentRequestAttributes()
            .resolveReference(RequestAttributes.REFERENCE_SESSION);
    }

    public static Object getRequestAttribute(String name) {
        return RequestContextHolder.currentRequestAttributes()
            .getAttribute(name, RequestAttributes.SCOPE_REQUEST);
    }

    public static Object getSessionAttribute(String name) {
        return RequestContextHolder.currentRequestAttributes()
            .getAttribute(name, RequestAttributes.SCOPE_SESSION);
    }

    public static String[] getRequestAttributeNames() {
        return RequestContextHolder.currentRequestAttributes()
            .getAttributeNames(RequestAttributes.SCOPE_REQUEST);
    }

    public static String[] getSessionAttributeNames() {
        return RequestContextHolder.currentRequestAttributes()
            .getAttributeNames(RequestAttributes.SCOPE_SESSION);
    }

    public static void setSessionAttribute(String name, Object value) {
        RequestContextHolder.currentRequestAttributes()
            .setAttribute(name, value, RequestAttributes.SCOPE_SESSION);
    }

    public static String getRequestParameter(String name) {
        return getRequest().getParameter(name);
    }

    public static byte[] readRequestContentToByte(HttpServletRequest request) {
        int contentLength = request.getContentLength();
        if (contentLength < 0) {
            contentLength = 0;
        }
        byte[] buffer = new byte[contentLength];
        InputStream inputStream = null;
        try {
            inputStream = request.getInputStream();
            for (int i = 0; i < contentLength; ) {
                int readLen = inputStream.read(buffer, i,
                    contentLength - i);
                if (readLen == -1) {
                    break;
                }
                i += readLen;
            }
        } catch (IOException e) {
            log.info("===读取request流失败===");
            log.info("url: " + request.getRequestURI() + " HTTP_METHOD: " + request.getMethod());
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    log.info("===关闭request流失败===");
                }
            }
        }
        return buffer;
    }

    public static String readRequestContentToString() {
        HttpServletRequest request = getRequest();
        return new String(readRequestContentToByte(request), getRequestCharacter(request));
    }

    public static Charset getRequestCharacter(HttpServletRequest request) {
        String characterEncode = request.getCharacterEncoding();
        return characterEncode != null ? Charset.forName(characterEncode) : Charset.defaultCharset();
    }

    public static Map<String, String> getFileParams(HttpServletRequest request) {
        Map<String, String> fileMap = new HashMap<>(1);
        try {
            request.getParts().forEach(part ->
                fileMap.put(part.getName(), part.getSubmittedFileName())
            );
        } catch (IOException e) {
            log.warn("request.getParts IO 错误");
        } catch (ServletException e) {
            log.warn("request-contentType不包括multipart/form-data");
        }
        return fileMap;
    }


}
