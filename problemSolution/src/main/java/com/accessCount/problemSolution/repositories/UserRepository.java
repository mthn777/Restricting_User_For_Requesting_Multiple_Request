package com.accessCount.problemSolution.repositories;

import com.accessCount.problemSolution.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Boolean existsByUserName(String name);

    @Query(nativeQuery = true, value = "SELECT * FROM user_entity WHERE user_name = :name ORDER BY curr_time DESC LIMIT 1")
    UserEntity findByUserName(@Param("name") String name);

}
