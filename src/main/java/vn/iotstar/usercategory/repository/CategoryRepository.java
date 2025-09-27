package vn.iotstar.usercategory.repository;

import vn.iotstar.usercategory.entity.Category;
import vn.iotstar.usercategory.entity.User;
import vn.iotstar.usercategory.util.JPAUtil;

import jakarta.persistence.EntityManager;
import java.util.List;

public class CategoryRepository {

    public List<Category> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Category c", Category.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Category> findByUser(User u) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Category c WHERE c.user.id = :uid", Category.class)
                     .setParameter("uid", u.getId())
                     .getResultList();
        } finally {
            em.close();
        }
    }

    public Category findById(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Category.class, id);
        } finally {
            em.close();
        }
    }

    public void save(Category c) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(c);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void update(Category c) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(c);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void delete(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Category c = em.find(Category.class, id);
            if (c != null) {
                em.remove(c);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}
