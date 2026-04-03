package com.dialog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dialog.common.Result;
import com.dialog.entity.WorkOrder;
import com.dialog.mapper.WorkOrderMapper;
import com.dialog.service.IWorkOrderService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class WorkOrderServiceImpl extends ServiceImpl<WorkOrderMapper, WorkOrder> implements IWorkOrderService {

    @Override
    public Result<?> createOrder(Map<String, Object> params) {
        WorkOrder order = new WorkOrder();
        if (params.get("sessionId") != null) {
            order.setSessionId(Long.valueOf(params.get("sessionId").toString()));
        }
        order.setUserId(Long.valueOf(params.get("userId").toString()));
        order.setTitle((String) params.get("title"));
        order.setContent((String) params.get("content"));
        order.setOrderType(Integer.valueOf(params.get("type").toString()));
        order.setOrderStatus(0); // 0 待分配
        order.setPriority(2); // 默认 2 中等
        order.setCreateTime(LocalDateTime.now());
        this.save(order);
        
        Map<String, Object> res = new HashMap<>();
        res.put("orderId", order.getOrderId());
        res.put("orderStatus", order.getOrderStatus());
        return Result.success(res);
    }

    @Override
    public Result<?> assignOrder(Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        Long csId = Long.valueOf(params.get("csId").toString());
        
        WorkOrder order = this.getById(orderId);
        if (order != null && order.getOrderStatus() == 0) {
            order.setCsId(csId);
            order.setOrderStatus(1); // 1 处理中
            this.updateById(order);
            return Result.success("orderStatus=assigned");
        }
        return Result.error(400, "工单不可分配");
    }

    @Override
    public Result<?> handleOrder(Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        WorkOrder order = this.getById(orderId);
        if (order != null) {
            order.setOrderStatus(1); // 1 处理中
            this.updateById(order);
            return Result.success("orderStatus=processing");
        }
        return Result.error(400, "工单不存在");
    }

    @Override
    public Result<?> updateOrder(Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        WorkOrder order = this.getById(orderId);
        if (order != null) {
            if (params.get("title") != null) order.setTitle((String) params.get("title"));
            if (params.get("content") != null) order.setContent((String) params.get("content"));
            if (params.get("type") != null) order.setOrderType(Integer.valueOf(params.get("type").toString()));
            this.updateById(order);
            return Result.success(order);
        }
        return Result.error(400, "工单不存在");
    }

    @Override
    public Result<?> closeOrder(Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        WorkOrder order = this.getById(orderId);
        if (order != null) {
            order.setOrderStatus(3); // 3 已关闭
            this.updateById(order);
            return Result.success("orderStatus=closed");
        }
        return Result.error(400, "工单不存在");
    }

    @Override
    public Result<?> setPriority(Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        Integer priority = Integer.valueOf(params.get("priority").toString());
        WorkOrder order = this.getById(orderId);
        if (order != null) {
            order.setPriority(priority);
            this.updateById(order);
            Map<String, Object> res = new HashMap<>();
            res.put("orderId", orderId);
            res.put("priority", priority);
            res.put("updateTime", LocalDateTime.now());
            return Result.success(res);
        }
        return Result.error(400, "工单不存在");
    }

    @Override
    public Result<?> getOrderList(Map<String, Object> params) {
        QueryWrapper<WorkOrder> query = new QueryWrapper<>();
        if (params.get("userId") != null) query.eq("user_id", params.get("userId"));
        if (params.get("csId") != null) query.eq("cs_id", params.get("csId"));
        if (params.get("status") != null) query.eq("order_status", params.get("status"));
        query.orderByDesc("create_time");
        return Result.success(this.list(query));
    }
}\n