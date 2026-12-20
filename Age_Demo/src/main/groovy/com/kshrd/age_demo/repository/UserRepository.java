package com.kshrd.age_demo.repository;

import com.kshrd.age_demo.entity.User;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    List findByAgeGreaterThanEqual (int minAge);

    @Query("SELECT u from User u join fetch u.orders o where o.totalAmount >= :minAmount")
    List findUsersWithOrdersAboveAmount(@Param("minAmount")BigDecimal num);

    @Query(value = "SELECT * from users where active = true order by age desc limit :limit", nativeQuery = true)
    List findTopActiveUser(@Param("limit") int limit);

}
