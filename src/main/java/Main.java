import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Card;
import model.Course;
import model.Student;
import model.TypeEducation;
import org.hibernate.jpa.boot.spi.EntityManagerFactoryBuilder;

public class Main {
    public static void main(String[] args) {

        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("universidadcalle");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        entityManager.getTransaction().begin();

        Course course = new Course();
        course.setDescription("Etimología Vallecana III");
        course.setBegindate("11/11/2011");
        course.setEnddate("22/22/2022");

        Student studentOne = new Student();
        studentOne.setName("Juan Francisco de Montesino y Argüelles Boscoe");
        studentOne.setPhone("+34666666666");

        Card cardOne = new Card();
        cardOne.setCode("V4113K45");
        cardOne.setType(TypeEducation.FP);

        studentOne.setIdentification(cardOne);
        course.getStudents().add(studentOne);

        Student studentTwo = new Student();
        studentTwo.setName("Emilio Laureano del Rio de Hevia");
        studentTwo.setPhone("+34777777777");

        Card cardTwo = new Card();
        cardTwo.setCode("G374F3");
        cardTwo.setType(TypeEducation.BACHILLERATO);

        studentTwo.setIdentification(cardTwo);
        course.getStudents().add(studentTwo);

        entityManager.persist(course);
        entityManager.persist(studentOne);
        entityManager.persist(cardOne);
        entityManager.persist(studentTwo);
        entityManager.persist(cardTwo);

        entityManager.getTransaction().commit();

    }
}
