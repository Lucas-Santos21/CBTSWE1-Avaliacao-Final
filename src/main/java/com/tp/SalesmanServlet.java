package com.tp;

//Nome e prontuário da dupla:
//Lucas da Silva Santos CB3030598
//Kaueh Farias Ferreira dos Santos CB3031438

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/salesman")
public class SalesmanServlet extends HttpServlet {

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

		String action = req.getParameter("action");
		
		SalesmanDAO dao = new SalesmanDAO();
		
		if("delete".equals(action)){
		
			int id = Integer.parseInt(req.getParameter("id"));
			
			dao.delete(id);
		
		}else{
		
			Salesman s = new Salesman();
			
			s.setName(req.getParameter("name"));
			s.setCity(req.getParameter("city"));
			
			s.setCommission(
			      Double.parseDouble(
			      req.getParameter("commission")));
			
			dao.insert(s);
		}
		
		resp.sendRedirect("salesman.jsp");
	}
}