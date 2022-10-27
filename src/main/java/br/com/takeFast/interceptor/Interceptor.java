package br.com.takeFast.interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class Interceptor extends HandlerInterceptorAdapter {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {
        Double value = Double.valueOf(request.getParameter("value"));
        String query = request.getQueryString();
        if (value == 0.00 || query.contains("0.00")) {
            return false;
        }
        return true;
    }
}

