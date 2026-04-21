package com.mobile_programming.midle_exam.dto.order;

import lombok.Data;

@Data
public class OrderSearchRequest {
    private String customerName;
    private String phoneNumber;
    private String status;
}
