package com.wushu.wushu.repo.common;

import com.wushu.wushu.entity.common.User;
import com.wushu.wushu.repo.BaseRepo;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepo extends BaseRepo<User, Integer> {

    Optional<User> findByEmail(String email);
}
