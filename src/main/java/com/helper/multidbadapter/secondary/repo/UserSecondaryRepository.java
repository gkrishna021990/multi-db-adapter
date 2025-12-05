package com.helper.multidbadapter.secondary.repo;


import com.helper.multidbadapter.secondary.entity.UserSecondary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public interface UserSecondaryRepository extends JpaRepository<UserSecondary, Long> {

}
