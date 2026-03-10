/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import jakarta.persistence.*;
import java.util.List;
import model.Student;

/**
 *
 * @author Admin
 */
public class StudentDAO {
    private static final EntityManagerFactory emf= Persistence.createEntityManagerFactory("StudentPU");
    
    public void addStudent(Student s){
        EntityManager em= emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(s);
        em.getTransaction().commit();
        em.close();
    }
    public List<Student> getAllStudent(){
        EntityManager em= emf.createEntityManager();
        List<Student> list= em.createQuery("SELECT s FROM Student s",Student.class).getResultList();
        em.close();
        return list;
    }
}
