package vn.iotstar.usercategory.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import vn.iotstar.usercategory.entity.User;
import vn.iotstar.usercategory.entity.Category;
import vn.iotstar.usercategory.repository.CategoryRepository;

@WebServlet({"/manager/home", "/manager/add"})
public class ManagerServlet extends HttpServlet {
    private CategoryRepository repo = new CategoryRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User u = (User) req.getSession().getAttribute("user");
        
        // ✅ In log kiểm tra
        if (u == null) {
            System.out.println("⚠️ Không tìm thấy user trong session");
        } else {
            System.out.println("👉 Manager login: id=" + u.getId() + ", username=" + u.getUsername());
        }

        var categories = repo.findByUser(u);
        System.out.println("📌 Số lượng category lấy được = " + categories.size());
        for (Category c : categories) {
            System.out.println("   - " + c.getName());
        }
        
        
        req.setAttribute("categories", repo.findByUser(u));
        req.getRequestDispatcher("/manager-home.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        User u = (User) req.getSession().getAttribute("user");
        String name = req.getParameter("name");

        Category c = new Category();
        c.setName(name);
        c.setUser(u);

        repo.save(c);
        resp.sendRedirect("home");
    }
}
