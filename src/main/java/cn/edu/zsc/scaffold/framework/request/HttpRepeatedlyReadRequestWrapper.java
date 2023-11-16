package cn.edu.zsc.scaffold.framework.request;

import cn.edu.zsc.scaffold.framework.RequestUtil;

import javax.servlet.ReadListener;
import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;

/**
 * @author pengzheng
 */
public class HttpRepeatedlyReadRequestWrapper extends HttpServletRequestWrapper {
    private final byte[] body;

    public HttpRepeatedlyReadRequestWrapper(HttpServletRequest request) {
        super(request);
        body = RequestUtil.readRequestContentToByte(request);
    }

    @Override
    public BufferedReader getReader() {
        return new BufferedReader(new InputStreamReader(getInputStream()));
    }

    @Override
    public ServletInputStream getInputStream() {
        final ByteArrayInputStream in = new ByteArrayInputStream(body);
        return new ServletInputStream() {

            @Override
            public boolean isFinished() {
                return in.available() == 0;
            }

            @Override
            public boolean isReady() {
                return false;
            }

            @Override
            public void setReadListener(ReadListener listener) {
            }

            @Override
            public int read() {
                return in.read();
            }
        };
    }
}
