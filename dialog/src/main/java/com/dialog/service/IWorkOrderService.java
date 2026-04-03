package com.dialog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dialog.entity.WorkOrder;
import com.dialog.common.Result;
import java.util.Map;

public interface IWorkOrderService extends IService<WorkOrder> {
    Result<?> createOrder(Map<String, Object> params);
    Result<?> assignOrder(Map<String, Object> params);
    Result<?> handleOrder(Map<String, Object> params);
    Result<?> updateOrder(Map<String, Object> params);
    Result<?> closeOrder(Map<String, Object> params);
    Result<?> setPriority(Map<String, Object> params);
    Result<?> getOrderList(Map<String, Object> params);
}\n