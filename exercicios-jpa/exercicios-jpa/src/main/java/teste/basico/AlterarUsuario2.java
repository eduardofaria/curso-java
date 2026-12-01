package teste.basico;

import modelo.basico.Usuario;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class AlterarUsuario2 {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exercicios-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        Usuario usuario2 = em.find(Usuario.class,7L);
        usuario2.setNome("Du Dudu Edu");
        usuario2.setEmail("dudu@lanche.com.br");

        //em.merge(usuario2);


        em.getTransaction().commit();
        em.close();
        emf.close();

    }
}
