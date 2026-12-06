
package br.com.takeFast.interceptor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class Interceptor implements HandlerInterceptor {

    @Value("${interceptor.value.enabled:true}")
    private Boolean featureFlag;

    private static final String CONSTANT = "0.00";
    private static final String VALUE = "value";

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        if (!Boolean.TRUE.equals(featureFlag)) {
            return true;
        }

        String parameterValue = request.getParameter(VALUE);
        String queryString = request.getQueryString();

        boolean zeroValue = parameterValue != null
                && Double.parseDouble(parameterValue) == 0.00;

        boolean containsConstant = queryString != null
                && queryString.contains(CONSTANT);

        return !(zeroValue || containsConstant);
    }
}
