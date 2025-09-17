package com.project.Maven_Project.dao;

import com.project.Maven_Project.model.Employee;
import com.project.Maven_Project.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class EmployeeDAO {

    public void addEmployee(Employee emp) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(emp);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public List<Employee> getAllEmployees() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Employee", Employee.class).list();
        }
    }

    // ✅ Missing method added
    public Employee getEmployeeById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Employee.class, id);
        }
    }

    public boolean updateEmployee(Employee emp) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(emp);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteEmployee(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Employee emp = session.get(Employee.class, id);
            if (emp != null) {
                session.delete(emp);
                tx.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public List<Employee> getEmployeesByDepartment(String dept) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Employee> query = session.createQuery("from Employee where department = :dept", Employee.class);
            query.setParameter("dept", dept);
            return query.list();
        }
    }

    public List<Employee> getEmployeesBySalaryRange(double min, double max) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Employee> query = session.createQuery("from Employee where salary between :min and :max", Employee.class);
            query.setParameter("min", min);
            query.setParameter("max", max);
            return query.list();
        }
    }

    public List<Object[]> countEmployeesPerDepartment() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                    "select department, count(*) from Employee group by department", Object[].class);
            return query.list();
        }
    }

    public List<Employee> getEmployeesSorted(String sortBy) {
        String hql = "from Employee order by " + (sortBy.equalsIgnoreCase("salary") ? "salary" : "name");
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(hql, Employee.class).list();
        }
    }
}
