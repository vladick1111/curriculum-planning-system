package com.university.servlet;

import com.university.entity.Curriculum;
import com.university.service.CurriculumService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/curriculum/*")
public class CurriculumServlet extends HttpServlet {

    private CurriculumService curriculumService = new CurriculumService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            List<Curriculum> curricula = curriculumService.findAll();
            request.setAttribute("curricula", curricula);
            request.getRequestDispatcher("/WEB-INF/views/curriculum/list.jsp").forward(request, response);

        } else if (pathInfo.equals("/new")) {
            request.getRequestDispatcher("/WEB-INF/views/curriculum/form.jsp").forward(request, response);

        } else if (pathInfo.matches("/\\d+")) {
            Long id = Long.parseLong(pathInfo.substring(1));
            Curriculum curriculum = curriculumService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Учебный план не найден"));
            request.setAttribute("curriculum", curriculum);
            request.getRequestDispatcher("/WEB-INF/views/curriculum/form.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            String academicYear = request.getParameter("academicYear");
            String speciality = request.getParameter("speciality");
            String qualification = request.getParameter("qualification");
            String formEducation = request.getParameter("formEducation");
            String nameCurriculum = request.getParameter("nameCurriculum");
            Integer course = Integer.parseInt(request.getParameter("course"));

            curriculumService.create(academicYear, speciality, qualification,
                    formEducation, nameCurriculum, course);
            response.sendRedirect(request.getContextPath() + "/curriculum");

        } else if (pathInfo.equals("/update")) {
            Long id = Long.parseLong(request.getParameter("id"));
            String academicYear = request.getParameter("academicYear");
            String speciality = request.getParameter("speciality");
            String qualification = request.getParameter("qualification");
            String formEducation = request.getParameter("formEducation");
            String nameCurriculum = request.getParameter("nameCurriculum");
            Integer course = Integer.parseInt(request.getParameter("course"));

            curriculumService.update(id, academicYear, speciality, qualification,
                    formEducation, nameCurriculum, course);
            response.sendRedirect(request.getContextPath() + "/curriculum");

        } else if (pathInfo.equals("/delete")) {
            Long id = Long.parseLong(request.getParameter("id"));
            curriculumService.delete(id);
            response.sendRedirect(request.getContextPath() + "/curriculum");
        }
    }
}