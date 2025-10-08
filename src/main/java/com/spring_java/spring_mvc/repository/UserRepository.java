package com.spring_java.spring_mvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.spring_java.spring_mvc.domain.User;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    User save(User hieunumdum);

    List<User> findByEmailAndAddress(String email, String address);

}
