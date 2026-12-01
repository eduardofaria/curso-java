package infra;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;

public class DAO<E> {
    private  static EntityManagerFactory emf;
    private EntityManager em;
    private Class<E> classe;

    static { // Bloco static, é carregado apenas uma vez quando a classe for carregada pelo JAVA
        try {// Quando usar bloco static, SEMPRE use o try/catch para tratar erros, pois erros aqui são muito graves se não tratados.
            emf = Persistence.createEntityManagerFactory("exercicios-jpa");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public DAO() {
        this(null);
    }

    public DAO(Class<E> classe) {
        this.classe = classe;
        em = emf.createEntityManager();
    }

    public DAO<E> abrirT(){
        em.getTransaction().begin();
        return this;
    }

    public DAO<E> fecharT(){
        em.getTransaction().commit();
        return this;
    }

    public DAO<E> incluir(E entidade){
        em.persist(entidade);
        return this;
    }

    public DAO<E> incluirAtomico(E entidade) {
        return this.abrirT().incluir(entidade).fecharT();
    }

    public List<E> obterTodos(){
        return this.obterTodos(10, 0);
    }

    public List<E> obterTodos(int qtd, int deslocamento){//deslocamento = offset no SQL
        if(classe == null) {
            throw new UnsupportedOperationException("Classe nula.");
        }
        String jpql = "SELECT e from " + classe.getName() + " e ";

        TypedQuery<E> query = em.createQuery(jpql, classe);
        query.setMaxResults(qtd).setFirstResult(deslocamento);
        return query.getResultList();

    }

    public void fechar(){
        em.close();//Não quero fechar o emf aqui, apenas o em, pois o emf vai servir para vários outros DAO criados na aplicação. Por isso emf é static. Apenas o "em" que é instaciável, o "emf", não.
    }
/*
    public DAO<E> teste(){ // um metodo que retorne a própria classe atual (return this), possibilita chamar o metodo de forma encadeada.
        //Ex: new DAO<Produto>().teste().teste().teste();
        return this;
    }
 */
}
