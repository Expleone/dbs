package DAO;

import entities.Contract;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ContractDao {

    private EntityManager em;

    public ContractDao(EntityManager em) {
        this.em = em;
    }

    // 1. Create (Persist)
    public void create(Contract contract) {
        em.persist(contract);
    }

    // 2. Read (Find by ID)
    public Contract findById(String contractNumber) {
        return em.find(Contract.class, contractNumber);
    }

    // 3. Update (Merge)
    public Contract update(Contract contract) {
        return em.merge(contract);
    }

    // 4. Delete (Remove)
    public void delete(Contract contract) {
        em.remove(em.contains(contract) ? contract : em.merge(contract));
    }

    // --------------------------------------------------------
    // Parameterized Query Example
    // --------------------------------------------------------

    /**
     * Finds all contracts matching a specific status.
     */
    public List<Contract> findByStatus(String status) {
        return em.createQuery(
                        "SELECT c FROM Contract c WHERE c.status = :contractStatus",
                        Contract.class)
                .setParameter("contractStatus", status)
                .getResultList();
    }
}