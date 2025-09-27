package vn.iotstar.usercategory.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import vn.iotstar.usercategory.entity.User; // đúng đường dẫn package entity.User

@WebFilter("/*")
public class RoleFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        HttpSession session = request.getSession(false);

        String uri = request.getRequestURI();

        if (uri.endsWith("login") || uri.endsWith(".css") || uri.endsWith(".js")) {
            chain.doFilter(req, res);
            return;
        }

        User user = (session != null) ? (User) session.getAttribute("user") : null;
        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        if (user.getRoleId() == 1 && !uri.contains("/user")) {
            response.sendRedirect("user/home");
            return;
        } else if (user.getRoleId() == 2 && !uri.contains("/manager")) {
            response.sendRedirect("manager/home");
            return;
        } else if (user.getRoleId() == 3 && !uri.contains("/admin")) {
            response.sendRedirect("admin/home");
            return;
        }

        chain.doFilter(req, res);
    }
}
