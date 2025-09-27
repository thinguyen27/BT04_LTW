package vn.iotstar.usercategory.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import vn.iotstar.usercategory.repository.CategoryRepository;

@WebServlet("/user/home")
public class UserServlet extends HttpServlet {
    private CategoryRepository repo = new CategoryRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("categories", repo.findAll());
        req.getRequestDispatcher("/user-home.jsp").forward(req, resp);
    }
}
