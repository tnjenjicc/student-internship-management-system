package org.unibl.etf.ip.company_app.servlet;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.unibl.etf.ip.company_app.model.Application;
import org.unibl.etf.ip.company_app.service.CVService;
import org.unibl.etf.ip.company_app.util.ApiClient;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;

/**
 * Servlet implementation class CvPdfServlet
 */
//@WebServlet("/CvPdfServlet")
public class CvPdfServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	

	
	 private static final Font TITLE_FONT    = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD, BaseColor.DARK_GRAY);
	 private static final Font SECTION_FONT  = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(37, 99, 235));
	 private static final Font NORMAL_FONT   = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.DARK_GRAY);
	 private static final Font SMALL_FONT    = new Font(Font.FontFamily.HELVETICA, 9,  Font.ITALIC, BaseColor.GRAY);
	 private static final Font LABEL_FONT    = new Font(Font.FontFamily.HELVETICA, 9,  Font.BOLD,   BaseColor.DARK_GRAY);

	 
	private final CVService cvService = new CVService();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CvPdfServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String token = (String) request.getSession().getAttribute("token");
        String studentId = request.getParameter("studentId");
        String studentName = request.getParameter("name");

        if (studentId == null || studentId.isBlank()) {
            response.sendError(400, "studentId je obavezan.");
            return;
        }


        
        Map<?, ?> cv;
        
        try {
        	cv = cvService.getByStudent(Integer.parseInt(studentId), token);
        } catch (IOException e) {
			response.sendError(404, "CV nije pronadjen.");
			return;
		}
        
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition",
                "attachment; filename=\"cv_" + studentId + ".pdf\"");

        try {
        	Document doc = new Document(PageSize.A4, 50, 60, 60, 50);
        	PdfWriter.getInstance(doc, response.getOutputStream());
        	doc.open();
        	
        	//header
        	Paragraph header = new Paragraph(studentName != null ? studentName : "Student CV", TITLE_FONT);
            header.setAlignment(Element.ALIGN_CENTER);
            header.setSpacingAfter(4);
            doc.add(header);

            Paragraph subtitle = new Paragraph("Europass CV", SMALL_FONT);
            subtitle.setAlignment(Element.ALIGN_CENTER);
            subtitle.setSpacingAfter(16);
            doc.add(subtitle);

            addLine(doc);
        	
        	
        	//summary
            Object summary = cv.get("summary");
            if (summary != null && !summary.toString().isBlank()) {
                addSection(doc, "Kratki opis");
                doc.add(new Paragraph(summary.toString(), NORMAL_FONT));
                doc.add(Chunk.NEWLINE);
            }
        	
        	//education
            List<?> educations = (List<?>) cv.get("educations");
            if (educations != null && !educations.isEmpty()) {
                addSection(doc, "Obrazovanje");
                for (Object o : educations) {
                    Map<?, ?> e = (Map<?, ?>) o;
                    doc.add(new Paragraph(str(e, "institution") + " — " + str(e, "degree"), LABEL_FONT));
                    doc.add(new Paragraph(str(e, "major") + "  |  " +str(e, "startYear") + " – " + str(e, "endYear"), SMALL_FONT));
                    if (!str(e, "description").isBlank())
                        doc.add(new Paragraph(str(e, "description"), NORMAL_FONT));
                    doc.add(Chunk.NEWLINE);
                }
            }
        	
        	//experiende
            List<?> experience = (List<?>) cv.get("experience");
            if (experience != null && !experience.isEmpty()) {
                addSection(doc, "Radno iskustvo");
                for (Object o : experience) {
                    Map<?, ?> e = (Map<?, ?>) o;
                    doc.add(new Paragraph(str(e, "position") + " — " + str(e, "company"), LABEL_FONT));
                    doc.add(new Paragraph(str(e, "dateFrom") + " — " + str(e, "dateTo"), SMALL_FONT));
                    if (!str(e, "description").isBlank())
                        doc.add(new Paragraph(str(e, "description"), NORMAL_FONT));
                    doc.add(Chunk.NEWLINE);
                }
            }
        	
        	//internships
            List<?> internships = (List<?>) cv.get("internships");
            if (internships != null && !internships.isEmpty()) {
                addSection(doc, "Prethodne prakse");
                for (Object o : internships) {
                    Map<?, ?> e = (Map<?, ?>) o;
                    doc.add(new Paragraph(str(e, "company"), LABEL_FONT));
                    doc.add(new Paragraph(str(e, "dateFrom") + " – " + str(e, "dateTo"), SMALL_FONT));
                    doc.add(Chunk.NEWLINE);
                }
            }
        	
        	//skills
            List<?> skills = (List<?>) cv.get("skills");
            if (skills != null && !skills.isEmpty()) {
            	addSection(doc, "Vještine");
            	StringBuilder sb = new StringBuilder();
                for (Object o : skills) {
                    Map<?, ?> e = (Map<?, ?>) o;
                    if (sb.length() > 0) sb.append("  ·  ");
                    sb.append(str(e, "name"));
                    String level = str(e, "level");
                    if (!level.isBlank()) sb.append(" (").append(level).append(")");
                }
                doc.add(new Paragraph(sb.toString(), NORMAL_FONT));
                doc.add(Chunk.NEWLINE);
            }
        	
        	//interests
            List<?> interests = (List<?>) cv.get("interests");
            if (interests != null && !interests.isEmpty()) {
                addSection(doc, "Interesovanja");
                StringBuilder sb = new StringBuilder();
                for (Object o : interests) {
                    Map<?, ?> e = (Map<?, ?>) o;
                    if (sb.length() > 0) sb.append("  ·  ");
                    sb.append(str(e, "name"));
                }
                doc.add(new Paragraph(sb.toString(), NORMAL_FONT));
            }
        	
        	doc.close();
        } catch (DocumentException e) {
        	throw new ServletException("Greška pri generisanju PDF-a", e);
		}
	}

	
	private void addSection(Document doc, String title) throws DocumentException{
		Paragraph p = new Paragraph(title);
		p.setSpacingBefore(8);
		p.setSpacingAfter(4);
		doc.add(p);
		
	}
	
	private void addLine(Document doc) throws DocumentException{
		LineSeparator line = new LineSeparator();
		line.setLineColor(new BaseColor(226, 232, 240));
		doc.add(new Chunk(line));
		doc.add(Chunk.NEWLINE);
	}

	
	private String str(Map<?, ?> m, String key) {
		Object v = m.get(key);
		return v != null ? v.toString() : "";
	}
}
