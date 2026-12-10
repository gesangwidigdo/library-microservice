package com.library.catalogue_service.controller;

import com.library.catalogue_service.dto.book.*;
import com.library.catalogue_service.service.BaseService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("book")
public class BookController extends BaseController<BookResponse, BookRequest, Long> {
    public BookController(BaseService<BookResponse, BookRequest, Long> svc) {
        super(svc);
    }
}
