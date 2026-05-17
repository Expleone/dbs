package DAO;

import entities.Party;
import jakarta.persistence.EntityManager;

import java.util.List;

public class PartyDao {

    private EntityManager em;

    public PartyDao(EntityManager em) {
        this.em = em;
    }

    public void create(Party party) {
        em.persist(party);
    }

    public Party findById(Integer id) {
        return em.find(Party.class, id);
    }

    public Party update(Party party) {
        return em.merge(party);
    }

    public void delete(Party party) {
        em.remove(em.contains(party) ? party : em.merge(party));
    }
    /**
     * Finds parties whose address contains the specified string.
     */
    public List<Party> findByAddress(String partialAddress) {
        return em.createQuery(
                        "SELECT p FROM Party p WHERE p.address LIKE :addressString",
                        Party.class)
                .setParameter("addressString", "%" + partialAddress + "%")
                .getResultList();
    }
}