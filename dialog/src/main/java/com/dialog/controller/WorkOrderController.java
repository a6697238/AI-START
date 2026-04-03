package com.dialog.controller;

import com.dialog.common.Result;
import com.dialog.service.IWorkOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.Map;

/**
 * 工单管理模块接口 (16个核心接口)
 */
@RestController
@RequestMapping("/api/workorder")
public class WorkOrderController {

    @Autowired
    private IWorkOrderService workOrderService;

    // 9. 创建工单
    @PostMapping("/create")
    public Result<?> createOrder(@RequestBody Map<String, Object> params) {
        return workOrderService.createOrder(params);
    }

    // 10. 查询工单列表
    @GetMapping("/list")
    public Result<?> getOrderList(@RequestParam Map<String, Object> params) {
        return workOrderService.getOrderList(params);
    }

    // 11. 分配工单
    @PutMapping("/assign")
    public Result<?> assignOrder(@RequestBody Map<String, Object> params) {
        return workOrderService.assignOrder(params);
    }

    // 12. 处理工单
    @PutMapping("/handle")
    public Result<?> handleOrder(@RequestBody Map<String, Object> params) {
        return workOrderService.handleOrder(params);
    }

    // 13. 修改工单信息
    @PutMapping("/update")
    public Result<?> updateOrder(@RequestBody Map<String, Object> params) {
        return workOrderService.updateOrder(params);
    }

    // 14. 关闭工单
    @PutMapping("/close")
    public Result<?> closeOrder(@RequestBody Map<String, Object> params) {
        return workOrderService.closeOrder(params);
    }

    // 15. 工单催办 (Mock)
    @PostMapping("/urge")
    public Result<?> urgeOrder(@RequestBody Map<String, Object> params) {
        return Result.success("催办成功");
    }

    // 16. 上传工单附件 (Mock)
    @PostMapping("/attachment/upload")
    public Result<?> uploadAttachment(@RequestParam("orderId") Long orderId, @RequestParam("file") MultipartFile file) {
        return Result.success("附件上传成功");
    }

    // 17. 工单数据统计 (Mock)
    @GetMapping("/statistics")
    public Result<?> statistics(@RequestParam Map<String, Object> params) {
        return Result.success("获取工单统计数据成功");
    }

    // 33. 工单分类管理 (Mock)
    @PostMapping("/category/manage")
    public Result<?> manageCategory(@RequestBody Map<String, Object> params) {
        return Result.success("工单分类管理成功");
    }

    // 34. 工单优先级设置
    @PutMapping("/priority/set")
    public Result<?> setPriority(@RequestBody Map<String, Object> params) {
        return workOrderService.setPriority(params);
    }

    // 35. 工单批量处理 (Mock)
    @PutMapping("/batch/handle")
    public Result<?> batchHandle(@RequestBody Map<String, Object> params) {
        return Result.success("批量处理工单成功");
    }

    // 36. 工单附件下载 (Mock)
    @GetMapping("/attachment/download")
    public Result<?> downloadAttachment(@RequestParam Map<String, Object> params) {
        return Result.success("附件下载成功");
    }

    // 37. 工单评论互动 (Mock)
    @PostMapping("/comment")
    public Result<?> addComment(@RequestBody Map<String, Object> params) {
        return Result.success("添加工单评论成功");
    }

    // 38. 超时工单提醒 (Mock)
    @GetMapping("/timeout/remind")
    public Result<?> timeoutRemind(@RequestParam Map<String, Object> params) {
        return Result.success("获取超时工单提醒成功");
    }

    // 39. 工单导出 (Mock)
    @GetMapping("/export")
    public Result<?> exportOrder(@RequestParam Map<String, Object> params) {
        return Result.success("工单导出成功");
    }
}\n