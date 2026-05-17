package DAO;

import entities.User;
import jakarta.persistence.EntityManager;

import java.util.List;

public class UserDao {

    private EntityManager em;

    public UserDao(EntityManager em) {
        this.em = em;
    }

    // 1. Create (Persist)
    public void create(User user) {
        em.persist(user);
    }

    // 2. Read (Find by ID)
    public User findById(String login) {
        return em.find(User.class, login);
    }

    // 3. Update (Merge)
    public User update(User user) {
        return em.merge(user);
    }

    // 4. Delete (Remove)
    public void delete(User user) {
        em.remove(em.contains(user) ? user : em.merge(user));
    }

    // --------------------------------------------------------
    // Parameterized Query Example
    // --------------------------------------------------------

    /**
     * Finds users by their last name.
     * This query automatically handles the join with the real_name secondary table.
     */
    public List<User> findByLastName(String lastName) {
        return em.createQuery(
                        "SELECT u FROM User u WHERE u.lastName = :targetLastName",
                        User.class)
                .setParameter("targetLastName", lastName)
                .getResultList();
    }
}