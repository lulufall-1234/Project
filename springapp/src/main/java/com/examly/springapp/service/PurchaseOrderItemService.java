package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.PurchaseOrderItem;

public interface PurchaseOrderItemService {
    PurchaseOrderItem savePurchaseOrderItem(PurchaseOrderItem item);
    List<PurchaseOrderItem> getItemsByPurchaseOrderId(Long orderId);
} 