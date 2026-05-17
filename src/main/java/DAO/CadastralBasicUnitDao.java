package DAO;

import entities.CadastralBasicUnit;
import jakarta.persistence.EntityManager;

import java.time.LocalDate;
import java.util.List;

public class CadastralBasicUnitDao {

    private EntityManager em;

    public CadastralBasicUnitDao(EntityManager em) {
        this.em = em;
    }

    public void create(CadastralBasicUnit cbu) {
        em.persist(cbu);
    }

    public CadastralBasicUnit findById(Integer id) {
        return em.find(CadastralBasicUnit.class, id);
    }

    public CadastralBasicUnit update(CadastralBasicUnit cbu) {
        return em.merge(cbu);
    }

    public void delete(CadastralBasicUnit cbu) {
        em.remove(em.contains(cbu) ? cbu : em.merge(cbu));
    }


    public List<CadastralBasicUnit> findRegisteredAfter(LocalDate date) {
        return em.createQuery(
                        "SELECT c FROM CadastralBasicUnit c WHERE c.registrationDate > :targetDate",
                        CadastralBasicUnit.class)
                .setParameter("targetDate", date)
                .getResultList();
    }
}