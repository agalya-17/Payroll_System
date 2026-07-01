package com.wipro.payroll.servlets;

import java.io.IOException;

import com.wipro.payroll.bean.PayslipBean;
import com.wipro.payroll.service.Administrator;
import com.wipro.payroll.util.InvalidInputException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		Administrator ad = new Administrator();

		String operation = request.getParameter("operation");

		if (operation.equalsIgnoreCase("generate")) {

			PayslipBean _payslipbean = new PayslipBean();

			_payslipbean.setEmpid(request.getParameter("empid"));
			_payslipbean.setMonth(request.getParameter("month"));
			_payslipbean.setYear(request.getParameter("year"));
			_payslipbean.setBasic(Double.parseDouble(request.getParameter("basic")));
			_payslipbean.setCommutation(Double.parseDouble(request.getParameter("commutation")));
			_payslipbean.setHrAllowance(Double.parseDouble(request.getParameter("hr")));

			try {

				String result = ad.addPayslip(_payslipbean);

				System.out.println("Result = " + result);

				if (result.equals("Success")) {

					RequestDispatcher rd = request.getRequestDispatcher("success.html");
					rd.forward(request, response);

				} else {

					request.setAttribute("message", result);

					RequestDispatcher rd = request.getRequestDispatcher("error.html");
					rd.forward(request, response);
				}

			} catch (InvalidInputException e) {

				request.setAttribute("message", "Invalid Input");

				RequestDispatcher rd = request.getRequestDispatcher("error.html");
				rd.forward(request, response);
			}

		}

		else if (operation.equalsIgnoreCase("view")) {

			String empid = request.getParameter("empid");

			PayslipBean _payslipbean = ad.viewPayslip(empid);

			request.setAttribute("_payslipbean", _payslipbean);

			RequestDispatcher rd = request.getRequestDispatcher("displayPayslip.jsp");
			rd.forward(request, response);

		}

		else {

			request.setAttribute("message", "Invalid Operation");

			RequestDispatcher rd = request.getRequestDispatcher("error.jsp");
			rd.forward(request, response);
		}
	}
}