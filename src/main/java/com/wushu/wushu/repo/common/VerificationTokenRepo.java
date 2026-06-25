package com.wushu.wushu.repo.common;

import com.wushu.wushu.entity.common.VerificationToken;
import com.wushu.wushu.repo.BaseRepo;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VerificationTokenRepo extends BaseRepo<VerificationToken, Integer> {

    Optional<VerificationToken> findByTokenAndUsedFalse(String token);

    Optional<VerificationToken> findByUserIdAndUsedFalse(Integer userId);

    void deleteByUserId(Integer userId);
}
