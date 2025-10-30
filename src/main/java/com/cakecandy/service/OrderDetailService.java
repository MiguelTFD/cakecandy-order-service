package com.cakecandy.service;

import com.cakecandy.dto.orderDetail.OrderDetailRequestDto;
import com.cakecandy.dto.orderDetail.OrderDetailResponseDto;

import java.util.List;

public interface OrderDetailService {
  List<OrderDetailResponseDto> getAllDetailsByOrderId(Long orderId);
  OrderDetailResponseDto updateOrderDetail(Long orderId, Long productId, OrderDetailRequestDto dto);
}
