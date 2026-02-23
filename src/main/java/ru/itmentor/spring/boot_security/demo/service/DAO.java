package ru.itmentor.spring.boot_security.demo.service;

import org.springframework.stereotype.Repository;
import ru.itmentor.spring.boot_security.demo.entities.User;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class DAO {
    @PersistenceContext
    private EntityManager entityManager;

    public List<User> findAll(){
        return entityManager.createQuery("SELECT u FROM User u", User.class).getResultList();
    }

    public User findById(Long id){
        return entityManager.find(User.class, id);
    }

    public User findByUsername(String username){
        return entityManager.createQuery("SELECT u FROM User u WHERE u.username = :username", User.class)
                .setParameter("username", username).getSingleResult();
    }

    public void save(User user){
        entityManager.persist(user);
    }

    public void update(User user){
        entityManager.merge(user);
    }
    public void delete(Long id){
        User user = findById(id);
        entityManager.remove(user);
    }


}
