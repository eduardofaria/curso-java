package teste.basico;

import modelo.basico.Usuario;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class AlterarUsuario3 {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exercicios-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        Usuario usuario3 = em.find(Usuario.class,7L);
        em.detach(usuario3);
        usuario3.setNome("Du Dudu Edu");

        em.merge(usuario3);


        em.getTransaction().commit();
        em.close();
        emf.close();
    }
}
