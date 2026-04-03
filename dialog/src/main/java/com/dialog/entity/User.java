package com.dialog.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Long userId;
    private String userName;
    private String phone;
    private String email;
    private Integer channelType; // 用户接入渠道：1小程序 2APP 3网页
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}\n