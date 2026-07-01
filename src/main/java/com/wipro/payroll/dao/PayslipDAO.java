package com.wipro.payroll.dao;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.wipro.payroll.bean.PayslipBean;
import com.wipro.payroll.util.HibernateUtil;

public class PayslipDAO {

    public static String createPayslip(PayslipBean payslipBean) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            session.beginTransaction();
            session.persist(payslipBean);
            session.getTransaction().commit();

            return "Success";

        } catch (Exception e) {
            e.printStackTrace();
            return "Fail";
        }
    }

    public PayslipBean fetchPayslip(String empid) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.get(PayslipBean.class, empid);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean payslipExists(String empid) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.get(PayslipBean.class, empid) != null;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}