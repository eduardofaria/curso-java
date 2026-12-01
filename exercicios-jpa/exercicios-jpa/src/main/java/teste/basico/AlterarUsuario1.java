package teste.basico;

import modelo.basico.Usuario;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class AlterarUsuario1 {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exercicios-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        Usuario usuario1 = em.find(Usuario.class, 7L);
        usuario1.setNome("Dudu");
        usuario1.setEmail("dudu@lanche.com.br");

        em.merge(usuario1); //alteração não é persist, mas sim merge, é o que faz update no banco.

        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}
