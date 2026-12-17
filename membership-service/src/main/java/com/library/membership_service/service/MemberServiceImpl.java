package com.library.membership_service.service;

import com.library.membership_service.dto.MemberRequest;
import com.library.membership_service.dto.MemberResponse;
import com.library.membership_service.mapper.MemberMapper;
import com.library.membership_service.model.Member;
import com.library.membership_service.repository.MemberRepository;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {
    private final MemberRepository repo;
    private final MemberMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<MemberResponse> getAll() {
        return repo.findByDeletedAtIsNull().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MemberResponse getById(Long id) {
        return repo.findByIdAndDeletedAtIsNull(id).map(mapper::toDto)
                .orElseThrow(() -> new NotFoundException("member not found"));
    }

    @Override
    @Transactional
    public MemberResponse create(MemberRequest request) {
        Member member = mapper.toEntity(request);
        member.setCreatedAt(LocalDateTime.now());
        Member saved = repo.save(member);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public MemberResponse update(Long id, MemberRequest request) {
        Member member = repo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("member not found"));

        member.setName(request.name());
        member.setEmail(request.email());
        member.setUpdatedAt(LocalDateTime.now());

        Member saved = repo.save(member);

        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Member member = repo.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("member not found"));

        member.setDeletedAt(LocalDateTime.now());
    }
}
