package com.TaskManage.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskManage.Entity.UserProfileUpdate;

@Repository
public interface UserProfileUpdateRepository extends JpaRepository<UserProfileUpdate, Long>{
  Optional<UserProfileUpdate>findByUserOfficialEmail(String userOfficialEmail); 
}
