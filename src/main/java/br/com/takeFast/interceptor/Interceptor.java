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

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        if (featureFlag == null) {
            return true;
        }

        boolean flag = featureFlag;
        Double value = Double.valueOf(request.getParameter("value"));
        String query = request.getQueryString();


        if (flag && (value == 0.00 || query.contains("0.00"))) {
            return false;
        }
        return true;
    }
}

