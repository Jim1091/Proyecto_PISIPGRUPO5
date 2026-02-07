package com.uisrael.clienteconsumo.config;

import java.io.IOException;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Component;

@Component
public class LoginFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String path = req.getRequestURI();

        if (path.startsWith("/assets/")
        		 || path.equals("/login")
        		 || path.equals("/doLogin")
        		 || path.equals("/logout")) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        boolean logged = (session != null) && Boolean.TRUE.equals(session.getAttribute("LOGGED"));

        if (!logged) {
            res.sendRedirect("/login");
            return;
        }

        chain.doFilter(request, response);
    }
}
