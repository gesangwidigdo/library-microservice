package com.library.catalogue_service.controller;

import com.library.catalogue_service.dto.author.AuthorRequest;
import com.library.catalogue_service.dto.author.AuthorResponse;
import com.library.catalogue_service.service.BaseService;
import com.library.catalogue_service.service.author.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("author")
public class AuthorController extends BaseController<AuthorResponse, AuthorRequest, Long> {
    public AuthorController(BaseService<AuthorResponse, AuthorRequest, Long> svc) {
        super(svc);
    }
}