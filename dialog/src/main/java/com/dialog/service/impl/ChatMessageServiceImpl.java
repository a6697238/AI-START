package com.dialog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dialog.common.Result;
import com.dialog.entity.ChatMessage;
import com.dialog.entity.ChatSession;
import com.dialog.mapper.ChatMessageMapper;
import com.dialog.service.IChatMessageService;
import com.dialog.service.IChatSessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChatMessageServiceImpl extends ServiceImpl<ChatMessageMapper, ChatMessage> implements IChatMessageService {

    @Autowired
    private IChatSessionService chatSessionService;

    @Override
    public Result<?> sendMessage(Map<String, Object> params) {
        Long sessionId = Long.valueOf(params.get("sessionId").toString());
        String content = (String) params.get("content");
        
        ChatSession session = chatSessionService.getById(sessionId);
        if (session == null || session.getSessionStatus() != 0) {
            return Result.error(400, "会话不可用或已关闭");
        }
        
        // 保存用户消息
        ChatMessage userMsg = new ChatMessage();
        userMsg.setSessionId(sessionId);
        userMsg.setSenderType(0); // 0 用户
        userMsg.setContent(content);
        userMsg.setCreateTime(LocalDateTime.now());
        this.save(userMsg);
        
        // 模拟AI匹配并回复
        ChatMessage aiMsg = new ChatMessage();
        aiMsg.setSessionId(sessionId);
        aiMsg.setSenderType(2); // 2 机器人
        aiMsg.setContent("AI已收到您的消息: " + content + "，正在为您处理...");
        aiMsg.setCreateTime(LocalDateTime.now());
        this.save(aiMsg);
        
        Map<String, Object> res = new HashMap<>();
        res.put("messageId", userMsg.getMsgId());
        res.put("replyContent", aiMsg.getContent());
        res.put("sendTime", aiMsg.getCreateTime());
        return Result.success(res);
    }

    @Override
    public Result<?> getHistory(Long sessionId) {
        QueryWrapper<ChatMessage> query = new QueryWrapper<>();
        query.eq("session_id", sessionId).orderByAsc("create_time");
        List<ChatMessage> list = this.list(query);
        return Result.success(list);
    }
}\n