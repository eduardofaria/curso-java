package teste.basico;

import modelo.basico.Usuario;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;

public class ObterUsuarios {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exercicios-jpa");
        EntityManager em = emf.createEntityManager();

        String jpql = "select u from Usuario u";
        // Java Persistence Query Language
        TypedQuery<Usuario> query = em.createQuery(jpql, Usuario.class);
        query.setMaxResults(5);
        List<Usuario> usuarios = query.getResultList();

        // Versão encadeada de uma linha só:
        // List<Usuario> usuarios = em
        //        .createQuery("select u from Usuario u", Usuario.class)
        //        .setMaxResults(5)
        //        .getResultList();

        for (Usuario u : usuarios) {
            System.out.println("ID: " + u.getId() + " Email: " + u.getEmail());
        }

        em.close();
        emf.close();


    }
}
