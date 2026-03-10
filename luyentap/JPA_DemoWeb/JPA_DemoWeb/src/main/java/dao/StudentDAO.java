package dao;

import jakarta.persistence.*;
import java.util.List;
import model.Student;

public class StudentDAO {

    private static final EntityManagerFactory emf
            = Persistence.createEntityManagerFactory("StudentPU");

    public void addStudent(Student s) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(s);
        em.getTransaction().commit();
        em.close();
    }
    public Student getStudentbyId(int id){
       EntityManager em = emf.createEntityManager();
       Student student = null;
    try {
        em.getTransaction().begin();
        student = em.find(Student.class, id);
        em.getTransaction().commit();
    } catch (Exception e) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    } finally {
        em.close();
    }
    return student;
    }
   public void removeStudent(Student s){
     EntityManager em= emf.createEntityManager();
     em.getTransaction().begin();
     Student ss= getStudentbyId(s.getId());
     em.remove(ss);
     em.getTransaction().commit();
     em.close();
     
 }
    public List<Student> getAllStudents() {
        EntityManager em = emf.createEntityManager();
        List<Student> list = em.createQuery("SELECT s FROM Student s", Student.class).getResultList();
        em.close();
        return list;
    }
    public void editsStudent(Student s){
        EntityManager em=emf.createEntityManager();
        em.getTransaction().begin();
        Student ss= getStudentbyId(s.getId());
        ss.setName(s.getName());
        ss.setAge(s.getAge());
        em.getTransaction().commit();
        em.close();
    }
}
