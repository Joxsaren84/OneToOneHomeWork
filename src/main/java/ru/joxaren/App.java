package ru.joxaren;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import ru.joxaren.models.Principal;
import ru.joxaren.models.School;

public class App {
    public static void main(String[] args) {

        Configuration configuration = new Configuration()
                .addAnnotatedClass(Principal.class)
                    .addAnnotatedClass(School.class);

        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.getCurrentSession();

        try{
            session.beginTransaction();

            /*
            //С помощью Hibernate получите любого директора, а затем получите его школу.
            Principal principal = session.get(Principal.class, 2);

            System.out.println(principal.getId() + " "
                    + principal.getName() + " "
                        + principal.getAge() + " "
                            + principal.getSchool().getSchool_number());
            */

            /*
            //Получите любую школу, а затем получите ее директора.
            School school = session.get(School.class, 3);

            System.out.println(school.getId() + " "
                    + school.getSchool_number() + " "
                        + school.getPrincipal().getName());
            */

            /*
            //Создайте нового директора и новую школу и свяжите эти сущности.
            School school = new School();
            school.setSchool_number(555);

            Principal principal = new Principal();
            principal.setName("Jac");
            principal.setAge(68);

            school.setPrincipal(principal);
            principal.setSchool(school);

            session.save(principal);
            */

            /*
            //Смените директора у существующей школы.
            School school = session.get(School.class, 1);
            school.setPrincipal(session.get(Principal.class, 5));
            */

            //Попробуйте добавить вторую школу для существующего директора иизучите возникающую ошибку.
            School school = session.get(School.class, 2);
            school.setPrincipal(session.get(Principal.class, 5));

            session.getTransaction().commit();
        }finally {
            sessionFactory.close();
        }


    }
}
