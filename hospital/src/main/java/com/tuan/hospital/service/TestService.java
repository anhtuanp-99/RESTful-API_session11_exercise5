package com.tuan.hospital.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class TestService {

    public void testLogService() {
        log.info(">>> Service: Đang xử lý test (INFO)");
        log.warn(">>> Service: Cảnh báo test (WARN)");
        log.error(">>> Service: Lỗi test (ERROR)");
    }
}