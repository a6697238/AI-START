package com.dialog.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("chat_message")
public class ChatMessage {
    @TableId(type = IdType.AUTO)
    private Long msgId;
    private Long sessionId;
    private Integer senderType;
    private String content;
    private Integer isRuleViolation; // 是否违规：0否 1是
    private LocalDateTime createTime;
}\n