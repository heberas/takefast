package br.com.takeFast.interceptor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class Interceptor extends HandlerInterceptorAdapter {

    @Value("${interceptor.value.enabled:true}")
    private Boolean featureFlag;
    private static final String CONSTANT = "0.00";
    private static final String VALUE = "value";

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        if (featureFlag == null) {
            return true;
        }

        return !(featureFlag && (Double.valueOf(request.getParameter(VALUE)) == 0.00 || request.getQueryString().contains(CONSTANT)));
    }
}

