package com.dialog.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("customer_service")
public class CustomerService {
    @TableId(type = IdType.AUTO)
    private Long csId;

    // 补充其他字段
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}\n