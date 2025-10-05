package com.algocoding.digikalademo;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

@Component
public class RequestInterceptor implements HandlerInterceptor {

    private static final Map<String, Integer> map = new HashMap<>();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object object) {
        String url = String.valueOf(request.getRequestURL());
        if (map.containsKey(url)) {
            Integer count = map.get(url);
            map.put(url, ++count);
        } else {
            map.put(url, 1);
        }
        System.out.println(url);
        System.out.println(object);
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object object, ModelAndView model){
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object object, Exception exception){
    }

    public static Map<String, Integer> getMap(){
        return map;
    }

}
