package com.codingshuttle.youtube.hospitalManegment.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.codingshuttle.youtube.hospitalManegment.Entity.user;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository  extends JpaRepository<user ,Long> {
    Optional<user> findByEmail(String email);
}
