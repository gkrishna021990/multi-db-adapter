package com.helper.multidbadapter.primary.repo;

import com.helper.multidbadapter.primary.entity.UserPrimary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;


@Repository
@Transactional
public interface UserPrimaryRepository extends JpaRepository<UserPrimary, Long> {

}
