package DAO;

import entities.ProposalForEntry;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ProposalForEntryDao {

    private EntityManager em;

    public ProposalForEntryDao(EntityManager em) {
        this.em = em;
    }

    // 1. Create (Persist)
    public void create(ProposalForEntry proposal) {
        em.persist(proposal);
    }

    // 2. Read (Find by ID)
    // The primary key for ProposalForEntry is a String (proposalNumber)
    public ProposalForEntry findById(String proposalNumber) {
        return em.find(ProposalForEntry.class, proposalNumber);
    }

    // 3. Update (Merge)
    public ProposalForEntry update(ProposalForEntry proposal) {
        return em.merge(proposal);
    }

    // 4. Delete (Remove)
    public void delete(ProposalForEntry proposal) {
        em.remove(em.contains(proposal) ? proposal : em.merge(proposal));
    }


    /**
     * Finds all proposals that are currently in a specific status.
     * Useful for fetching all "PENDING" or "APPROVED" proposals.
     */
    public List<ProposalForEntry> findByStatus(String status) {
        return em.createQuery(
                        "SELECT p FROM ProposalForEntry p WHERE p.status = :targetStatus",
                        ProposalForEntry.class)
                .setParameter("targetStatus", status)
                .getResultList();
    }
}