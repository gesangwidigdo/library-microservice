package com.library.catalogue_service.controller;

import com.library.catalogue_service.dto.copy.CopyRequest;
import com.library.catalogue_service.dto.copy.CopyResponse;
import com.library.catalogue_service.service.BaseService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("copy")
public class CopyController extends BaseController<CopyResponse, CopyRequest, Long> {
    public CopyController(BaseService<CopyResponse, CopyRequest, Long> svc) {
        super(svc);
    }
}
