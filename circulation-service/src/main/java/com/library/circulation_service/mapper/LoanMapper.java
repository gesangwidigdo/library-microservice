package com.library.circulation_service.mapper;

import com.library.circulation_service.dto.Loan.LoanRequest;
import com.library.circulation_service.dto.Loan.LoanResponse;
import com.library.circulation_service.dto.returns.ReturnResponse;
import com.library.circulation_service.model.Loan;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LoanMapper {
    LoanResponse toDto(Loan entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "borrowedAt", ignore = true)
    @Mapping(target = "dueAt", ignore = true)
    @Mapping(target = "returnedAt", ignore = true)
    Loan toEntity(LoanRequest request);

    ReturnResponse toReturnResponse(Loan entity);
}
