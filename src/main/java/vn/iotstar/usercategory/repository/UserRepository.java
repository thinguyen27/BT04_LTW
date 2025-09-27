package vn.iotstar.usercategory.repository;

import vn.iotstar.usercategory.entity.User;
import vn.iotstar.usercategory.util.JPAUtil;

import jakarta.persistence.EntityManager;

public class UserRepository {
    public User login(String username, String password) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT u FROM User u WHERE u.username=:u AND u.password=:p", User.class)
                    .setParameter("u", username)
                    .setParameter("p", password)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }
}
