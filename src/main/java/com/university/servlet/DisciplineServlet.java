package com.university.servlet;

import com.university.entity.Discipline;
import com.university.service.DisciplineService;
import com.university.service.CurriculumService;
import com.university.service.ChairService;
import com.university.entity.Curriculum;
import com.university.entity.Chair;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/discipline/*")
public class DisciplineServlet extends HttpServlet {

    private DisciplineService disciplineService = new DisciplineService();
    private CurriculumService curriculumService = new CurriculumService();
    private ChairService chairService = new ChairService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            List<Discipline> disciplines = disciplineService.findAll();
            request.setAttribute("disciplines", disciplines);
            request.getRequestDispatcher("/WEB-INF/views/discipline/list.jsp").forward(request, response);

        } else if (pathInfo.equals("/new")) {
            List<Curriculum> curricula = curriculumService.findAll();
            List<Chair> chairs = chairService.findAll();
            request.setAttribute("curricula", curricula);
            request.setAttribute("chairs", chairs);
            request.getRequestDispatcher("/WEB-INF/views/discipline/form.jsp").forward(request, response);

        } else if (pathInfo.matches("/\\d+")) {
            Long id = Long.parseLong(pathInfo.substring(1));
            Discipline discipline = disciplineService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Дисциплина не найдена"));
            List<Curriculum> curricula = curriculumService.findAll();
            List<Chair> chairs = chairService.findAll();
            request.setAttribute("discipline", discipline);
            request.setAttribute("curricula", curricula);
            request.setAttribute("chairs", chairs);
            request.getRequestDispatcher("/WEB-INF/views/discipline/form.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            Long curriculumId = Long.parseLong(request.getParameter("curriculumId"));
            Long chairId = Long.parseLong(request.getParameter("chairId"));
            String nameDiscipline = request.getParameter("nameDiscipline");
            Integer course = Integer.parseInt(request.getParameter("course"));
            Integer semester = Integer.parseInt(request.getParameter("semester"));
            Integer lecture = Integer.parseInt(request.getParameter("lecture"));
            Integer laboratory = Integer.parseInt(request.getParameter("laboratory"));
            Integer practical = Integer.parseInt(request.getParameter("practical"));
            Boolean examen = Boolean.parseBoolean(request.getParameter("examen"));
            Boolean setOff = Boolean.parseBoolean(request.getParameter("setOff"));

            disciplineService.create(curriculumId, chairId, nameDiscipline, course, semester,
                    lecture, laboratory, practical, examen, setOff);
            response.sendRedirect(request.getContextPath() + "/discipline");

        } else if (pathInfo.equals("/update")) {
            Long id = Long.parseLong(request.getParameter("id"));
            Long curriculumId = Long.parseLong(request.getParameter("curriculumId"));
            Long chairId = Long.parseLong(request.getParameter("chairId"));
            String nameDiscipline = request.getParameter("nameDiscipline");
            Integer course = Integer.parseInt(request.getParameter("course"));
            Integer semester = Integer.parseInt(request.getParameter("semester"));
            Integer lecture = Integer.parseInt(request.getParameter("lecture"));
            Integer laboratory = Integer.parseInt(request.getParameter("laboratory"));
            Integer practical = Integer.parseInt(request.getParameter("practical"));
            Boolean examen = Boolean.parseBoolean(request.getParameter("examen"));
            Boolean setOff = Boolean.parseBoolean(request.getParameter("setOff"));

            disciplineService.update(id, curriculumId, chairId, nameDiscipline, course, semester,
                    lecture, laboratory, practical, examen, setOff);
            response.sendRedirect(request.getContextPath() + "/discipline");

        } else if (pathInfo.equals("/delete")) {
            Long id = Long.parseLong(request.getParameter("id"));
            disciplineService.delete(id);
            response.sendRedirect(request.getContextPath() + "/discipline");
        }
    }
}