package com.university.servlet;

import com.university.entity.Faculty;
import com.university.service.FacultyService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/faculty/*")
public class FacultyServlet extends HttpServlet {
    
    private FacultyService facultyService = new FacultyService();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            List<Faculty> faculties = facultyService.findAll();
            request.setAttribute("faculties", faculties);
            request.getRequestDispatcher("/WEB-INF/views/faculty/list.jsp").forward(request, response);
            
        } else if (pathInfo.equals("/new")) {
            request.getRequestDispatcher("/WEB-INF/views/faculty/form.jsp").forward(request, response);
            
        } else if (pathInfo.matches("/\\d+")) {
            Long id = Long.parseLong(pathInfo.substring(1));
            Faculty faculty = facultyService.findById(id)
                .orElseThrow(() -> new RuntimeException("Факультет не найден"));
            request.setAttribute("faculty", faculty);
            request.getRequestDispatcher("/WEB-INF/views/faculty/form.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            String fullName = request.getParameter("fullName");
            String shortName = request.getParameter("shortName");
            facultyService.create(fullName, shortName);
            response.sendRedirect(request.getContextPath() + "/faculty");
            
        } else if (pathInfo.equals("/update")) {
            Long id = Long.parseLong(request.getParameter("id"));
            String fullName = request.getParameter("fullName");
            String shortName = request.getParameter("shortName");
            facultyService.update(id, fullName, shortName);
            response.sendRedirect(request.getContextPath() + "/faculty");
            
        } else if (pathInfo.equals("/delete")) {
            Long id = Long.parseLong(request.getParameter("id"));
            facultyService.delete(id);
            response.sendRedirect(request.getContextPath() + "/faculty");
        }
    }
}