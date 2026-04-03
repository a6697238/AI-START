package com.dialog.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("work_order")
public class WorkOrder {
    @TableId(type = IdType.AUTO)
    private Long orderId;
    private Long sessionId;
    private Long userId;
    private Long csId;
    private String title;
    private String content;
    private Integer orderType;
    private Long categoryId; // 工单分类ID
    private Integer priority; // 优先级：1高 2中 3低
    private Integer orderStatus;
    private LocalDateTime deadlineTime; // 处理截止时间
    private LocalDateTime createTime;
}\n