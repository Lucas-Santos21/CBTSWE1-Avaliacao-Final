package com.tp;

//Nome e prontuário da dupla:
//Lucas da Silva Santos CB3030598
//Kaueh Farias Ferreira dos Santos CB3031438

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/customer")
public class CustomerServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        CustomerDAO dao = new CustomerDAO();

        if ("delete".equals(action)) {

            int id =
                    Integer.parseInt(req.getParameter("id"));

            dao.delete(id);

        } else {

            Customer c = new Customer();

            c.setName(req.getParameter("name"));
            c.setCity(req.getParameter("city"));
            c.setGrade(
                    Integer.parseInt(req.getParameter("grade")));

            c.setSalesmanId(
                    Integer.parseInt(req.getParameter("salesmanId")));

            dao.insert(c);
        }

        resp.sendRedirect("customer.jsp");
    }
}