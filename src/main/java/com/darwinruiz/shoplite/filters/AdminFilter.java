package com.darwinruiz.shoplite.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Requisito: permitir /admin solo a usuarios con rol "ADMIN"; los demás ven 403.jsp.
 */
public class AdminFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        HttpServletResponse p = (HttpServletResponse) res;

        HttpSession session = r.getSession(false);
        if (session != null) {
            String role = (String) session.getAttribute("role");
            if ("ADMIN".equals(role)) {
                // Usuario con rol ADMIN, permite continuar
                chain.doFilter(req, res);
                return;
            }
        }

        // No cumple, hacer forward a /403.jsp
        RequestDispatcher dispatcher = req.getRequestDispatcher("/403.jsp");
        dispatcher.forward(req, res);
    }
}
