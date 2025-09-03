package com.example.practice3.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import com.example.practice3.model.User;

@Component
public class RoleInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest req,
                             HttpServletResponse res,
                             Object handler) throws Exception {
        String uri = req.getRequestURI();
        HttpSession sess = req.getSession(false);
        User u = sess != null ? (User) sess.getAttribute("user") : null;

        if (uri.startsWith("/login")
                || uri.startsWith("/register")
                || uri.startsWith("/welcome")
                || uri.startsWith("/css")
                || uri.startsWith("/images")
                || uri.startsWith("/chatbot")

        ) {
            return true;
        }

        if (uri.startsWith("/admin") && u != null && !"ADMIN".equals(u.getRole())) {
            res.sendError(403);
            return false;
        }
        return true;
    }
}