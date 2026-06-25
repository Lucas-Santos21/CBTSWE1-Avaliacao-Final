package com.tp;

//Nome e prontuário da dupla:
//Lucas da Silva Santos CB3030598
//Kaueh Farias Ferreira dos Santos CB3031438

import java.io.IOException;
import java.text.SimpleDateFormat;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/orders")
public class OrdersServlet extends HttpServlet {

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

		String action = req.getParameter("action");
		
		OrdersDAO dao = new OrdersDAO();
		
		if("delete".equals(action)){
		
			int id =
			      Integer.parseInt(
			      req.getParameter("id"));
			
			dao.delete(id);
		
		}else{
		
			try{
			
			  Orders o =
			          new Orders();
			
			  o.setPurchAmt(
			          Double.parseDouble(
			          req.getParameter("purchAmt")));
			
			  o.setDate(
			          new java.text.SimpleDateFormat(
			          "yyyy-MM-dd")
			          .parse(
			          req.getParameter("date")));
			
			  o.setCustomerId(
			          Integer.parseInt(
			          req.getParameter("customerId")));
			
			  o.setSalesmanId(
			          Integer.parseInt(
			          req.getParameter("salesmanId")));
			
			  dao.insert(o);
			
			}catch(Exception e){
			  e.printStackTrace();
			}
		}
		
		resp.sendRedirect("orders.jsp");
	}
}