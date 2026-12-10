package com.library.catalogue_service.service.book;

import com.library.catalogue_service.dto.book.BookRequest;
import com.library.catalogue_service.dto.book.BookResponse;
import com.library.catalogue_service.service.BaseService;

public interface BookService extends BaseService<BookResponse, BookRequest, Long> {
}
