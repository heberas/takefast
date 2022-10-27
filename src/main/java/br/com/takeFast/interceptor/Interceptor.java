package br.com.takeFast.interceptor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class Interceptor extends HandlerInterceptorAdapter {

    @Value("${interceptor.value.enabled}")
    private boolean featureFlag;

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {
        boolean flag = featureFlag;
        Double value = Double.valueOf(request.getParameter("value"));
        String query = request.getQueryString();
        if (flag == true && (value == 0.00 || query.contains("0.00"))) {
            return false;
        }
        return true;
    }
}

