package com.university.servlet;

import com.university.entity.Chair;
import com.university.entity.Faculty;
import com.university.service.ChairService;
import com.university.service.FacultyService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/chair/*")
public class ChairServlet extends HttpServlet {

    private ChairService chairService = new ChairService();
    private FacultyService facultyService = new FacultyService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            List<Chair> chairs = chairService.findAll();
            request.setAttribute("chairs", chairs);
            request.getRequestDispatcher("/WEB-INF/views/chair/list.jsp").forward(request, response);

        } else if (pathInfo.equals("/new")) {
            List<Faculty> faculties = facultyService.findAll();
            request.setAttribute("faculties", faculties);
            request.getRequestDispatcher("/WEB-INF/views/chair/form.jsp").forward(request, response);

        } else if (pathInfo.matches("/\\d+")) {
            Long id = Long.parseLong(pathInfo.substring(1));
            Chair chair = chairService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Кафедра не найдена"));
            List<Faculty> faculties = facultyService.findAll();
            request.setAttribute("chair", chair);
            request.setAttribute("faculties", faculties);
            request.getRequestDispatcher("/WEB-INF/views/chair/form.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            Long facultyId = Long.parseLong(request.getParameter("facultyId"));
            String code = request.getParameter("code");
            String fullName = request.getParameter("fullName");
            String shortName = request.getParameter("shortName");
            chairService.create(facultyId, code, fullName, shortName);
            response.sendRedirect(request.getContextPath() + "/chair");

        } else if (pathInfo.equals("/update")) {
            Long id = Long.parseLong(request.getParameter("id"));
            Long facultyId = Long.parseLong(request.getParameter("facultyId"));
            String code = request.getParameter("code");
            String fullName = request.getParameter("fullName");
            String shortName = request.getParameter("shortName");
            chairService.update(id, facultyId, code, fullName, shortName);
            response.sendRedirect(request.getContextPath() + "/chair");

        } else if (pathInfo.equals("/delete")) {
            Long id = Long.parseLong(request.getParameter("id"));
            chairService.delete(id);
            response.sendRedirect(request.getContextPath() + "/chair");
        }
    }
}