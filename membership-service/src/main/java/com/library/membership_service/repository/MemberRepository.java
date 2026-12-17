package com.library.membership_service.repository;

import com.library.membership_service.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByDeletedAtIsNull();
    Optional<Member> findByIdAndDeletedAtIsNull(Long id);
}
