package com.ifsp.cjo_web2.domain;

import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

public record EventRequestDTO(
        String title,
        String description,
        Date date,
        String city,
        String state,
        boolean remote,
        String eventurl,
        MultipartFile image
) {
}