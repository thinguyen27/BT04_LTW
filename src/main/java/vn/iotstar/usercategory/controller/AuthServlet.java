package vn.iotstar.usercategory.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import vn.iotstar.usercategory.entity.User;
import vn.iotstar.usercategory.repository.UserRepository;

@WebServlet("/login")
public class AuthServlet extends HttpServlet {
    private UserRepository userRepo = new UserRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User user = userRepo.login(username, password);
        if (user == null) {
            resp.sendRedirect("login.jsp?error=true");
            return;
        }

        req.getSession().setAttribute("user", user);

        switch (user.getRoleId()) {
            case 1: resp.sendRedirect("user/home"); break;
            case 2: resp.sendRedirect("manager/home"); break;
            case 3: resp.sendRedirect("admin/home"); break;
        }
    }
}
