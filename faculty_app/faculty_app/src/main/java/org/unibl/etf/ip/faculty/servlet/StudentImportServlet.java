package org.unibl.etf.ip.faculty.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
//import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import org.unibl.etf.ip.faculty.service.StudentService;

//@WebServlet("/students/import")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024)
public class StudentImportServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final StudentService studentService = new StudentService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String token = (String) request.getSession().getAttribute("token");
        Part filePart = request.getPart("csvFile");

        // validacija
        if (filePart == null || filePart.getSize() == 0) {
            response.sendRedirect(request.getContextPath() + "/students?error=CSV+fajl+nije+odabran.");
            return;
        }

        String filename = filePart.getSubmittedFileName();
        if (filename == null || !filename.toLowerCase().endsWith(".csv")) {
            response.sendRedirect(request.getContextPath() + "/students?error=Dozvoljeni+su+samo+CSV+fajlovi+(.csv).");
            return;
        }

        try {
            int count = studentService.importFromCSV(filePart, token);
            response.sendRedirect(request.getContextPath() + "/students?success=Uspje%C5%A1no+uvezeno+" + count + "+studenata.");
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/students?error=Gre%C5%A1ka+pri+uvozu:+"
                    + e.getMessage().replace(" ", "+"));
        }
    }
}