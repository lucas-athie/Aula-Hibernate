package aplicacao;

import dominio.Pessoa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Programa {

    public static void main(String[] args) {


        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        //ADICIONAR
        //em.getTransaction().begin();
        //em.persist(p1);
        //em.persist(p2);
        //em.persist(p3);
        //em.getTransaction().commit();

        //System.out.println(p1);
        //System.out.println(p2);
        //System.out.println(p3);

        //BUSCAR
        //Pessoa p = em.find(Pessoa.class, 1);

        //System.out.println(p);

        //REMOVER

        Pessoa p = em.find(Pessoa.class, 2);

        em.getTransaction().begin();
        em.remove(p);
        em.getTransaction().commit();


        System.out.println("Pronto");

        em.close();
        emf.close();
    }
}
