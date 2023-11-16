package cn.edu.zsc.scaffold.framework.filter;

import cn.edu.zsc.scaffold.framework.request.HttpRepeatedlyReadRequestWrapper;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

/**
 * @author pengzheng
 */
@Order(Ordered.HIGHEST_PRECEDENCE)
@WebFilter(filterName = "ReaderStreamFilter", urlPatterns = "/*", asyncSupported = true)
public class ReaderStreamFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        ServletRequest requestWrapper = null;
        String contentType = request.getContentType();
        if (request instanceof HttpServletRequest && contentType != null && contentType.contains(MediaType.APPLICATION_JSON_VALUE)) {
            requestWrapper = new HttpRepeatedlyReadRequestWrapper((HttpServletRequest) request);
        }
        if (null == requestWrapper) {
            chain.doFilter(request, response);
        } else {
            chain.doFilter(requestWrapper, response);
        }
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void destroy() {

    }
}
