package br.com.takeFast.interceptor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class Interceptor extends HandlerInterceptorAdapter {

    @Value("${interceptor.value.enabled}")
    private Boolean featureFlag;
    private static final String CONSTANT = "0.00";

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        if (featureFlag) {
            return true;
        }

        boolean flag = featureFlag;
        Double value = Double.valueOf(request.getParameter("value"));
        String query = request.getQueryString();


        if (flag && (value == 0.00 || query.contains(CONSTANT))) {
            return false;
        }
        return true;
    }
}

