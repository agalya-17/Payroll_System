package com.wipro.payroll.service;

import java.time.LocalDate;

import com.wipro.payroll.bean.PayslipBean;
import com.wipro.payroll.dao.PayslipDAO;
import com.wipro.payroll.util.InvalidInputException;

public class Administrator {

    PayslipDAO _payslipdao = new PayslipDAO();
    private double incomeTax;

    public String addPayslip(PayslipBean payslipBean) throws InvalidInputException {

        if (payslipBean != null &&
            payslipBean.getEmpid() != null &&
            payslipBean.getMonth() != null &&
            payslipBean.getYear() != null &&
            payslipBean.getBasic() > 0 &&
            payslipBean.getCommutation() > 0 &&
            payslipBean.getHrAllowance() > 0) {

            // Convert month to first 3 letters
            payslipBean.setMonth(payslipBean.getMonth().substring(0, 3));

            if (payslipBean.getMonth().equalsIgnoreCase(
                    LocalDate.now().getMonth().name().substring(0, 3))) {

                if (Integer.parseInt(payslipBean.getYear()) == LocalDate.now().getYear()) {

                    if (!_payslipdao.payslipExists(payslipBean.getEmpid())) {

                        double salary = payslipBean.getBasic();

                        payslipBean.setProvidentFund(0.12 * salary);

                        if (salary > 84000)
                            incomeTax = 0.30 * salary;
                        else if (salary >= 42001)
                            incomeTax = 0.20 * salary;
                        else if (salary >= 21001)
                            incomeTax = 0.10 * salary;
                        else
                            incomeTax = 0;

                        payslipBean.setIncomeTax(incomeTax);

                        payslipBean.setTotalSalary(
                                payslipBean.getBasic()
                                + payslipBean.getCommutation()
                                + payslipBean.getHrAllowance());

                        payslipBean.setPayableAmount(
                                payslipBean.getTotalSalary()
                                - payslipBean.getIncomeTax()
                                - payslipBean.getProvidentFund());

                        if (PayslipDAO.createPayslip(payslipBean).equals("Success"))
                            return "Success";
                        else
                            return "Fail";
                    }

                    return "ALREADY EXISTS";
                }

                return "Invalid Year";
            }

            return "Invalid Month";
        }

        throw new InvalidInputException();
    }

    public PayslipBean viewPayslip(String empid) {

        if (empid != null)
            return _payslipdao.fetchPayslip(empid);

        return null;
    }
}