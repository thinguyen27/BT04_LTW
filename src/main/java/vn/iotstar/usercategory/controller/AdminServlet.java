package vn.iotstar.usercategory.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import vn.iotstar.usercategory.entity.Category;
import vn.iotstar.usercategory.repository.CategoryRepository;

@WebServlet("/admin/home")
public class AdminServlet extends HttpServlet {
    private CategoryRepository repo = new CategoryRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        if (action == null) {
            req.setAttribute("categories", repo.findAll());
            req.getRequestDispatcher("/admin-home.jsp").forward(req, resp);
        } else if (action.equals("edit")) {
            int id = Integer.parseInt(req.getParameter("id"));
            Category cate = repo.findById(id);
            req.setAttribute("cate", cate);
            req.getRequestDispatcher("/edit-category.jsp").forward(req, resp);
        } else if (action.equals("delete")) {
            int id = Integer.parseInt(req.getParameter("id"));
            repo.delete(id);
            resp.sendRedirect(req.getContextPath() + "/admin/home");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        if (action == null || action.equals("add")) {
            String name = req.getParameter("name");
            Category c = new Category();
            c.setName(name);
            repo.save(c);
            resp.sendRedirect(req.getContextPath() + "/admin/home");
        } else if (action.equals("update")) {
            int id = Integer.parseInt(req.getParameter("id"));
            String name = req.getParameter("name");

            Category c = repo.findById(id);
            c.setName(name);
            repo.update(c);

            resp.sendRedirect(req.getContextPath() + "/admin/home");
        }
    }
}
