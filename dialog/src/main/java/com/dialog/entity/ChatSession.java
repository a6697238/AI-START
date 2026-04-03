package com.dialog.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("chat_session")
public class ChatSession {
    @TableId(type = IdType.AUTO)
    private Long sessionId;
    private Long userId;
    private Long csId;
    private Integer sessionStatus;
    private Integer evaluateScore;
    private Long tagId; // 会话标签ID
    private Integer transferCount; // 转接次数
    private LocalDateTime createTime;
    private LocalDateTime closeTime;
}\n