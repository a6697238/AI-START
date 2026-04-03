package com.dialog.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dialog.common.Result;
import com.dialog.entity.ChatSession;
import com.dialog.mapper.ChatSessionMapper;
import com.dialog.service.IChatSessionService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class ChatSessionServiceImpl extends ServiceImpl<ChatSessionMapper, ChatSession> implements IChatSessionService {

    @Override
    public Result<?> createSession(Map<String, Object> params) {
        Long userId = Long.valueOf(params.get("userId").toString());
        ChatSession session = new ChatSession();
        session.setUserId(userId);
        session.setSessionStatus(0); // 0: 进行中
        session.setTransferCount(0);
        session.setCreateTime(LocalDateTime.now());
        this.save(session);
        
        Map<String, Object> res = new HashMap<>();
        res.put("sessionId", session.getSessionId());
        res.put("createTime", session.getCreateTime());
        return Result.success(res);
    }

    @Override
    public Result<?> transfer(Map<String, Object> params) {
        Long sessionId = Long.valueOf(params.get("sessionId").toString());
        Long csId = Long.valueOf(params.get("csId").toString());
        
        ChatSession session = this.getById(sessionId);
        if (session == null || session.getSessionStatus() != 0) {
            return Result.error(400, "会话不存在或已关闭");
        }
        
        session.setCsId(csId);
        session.setTransferCount(session.getTransferCount() == null ? 1 : session.getTransferCount() + 1);
        this.updateById(session);
        
        Map<String, Object> res = new HashMap<>();
        res.put("csId", csId);
        res.put("csStatus", "在线"); // Mock状态
        res.put("transferTime", LocalDateTime.now());
        return Result.success(res);
    }

    @Override
    public Result<?> closeSession(Map<String, Object> params) {
        Long sessionId = Long.valueOf(params.get("sessionId").toString());
        ChatSession session = this.getById(sessionId);
        if (session != null && session.getSessionStatus() == 0) {
            session.setSessionStatus(1);
            session.setCloseTime(LocalDateTime.now());
            this.updateById(session);
        }
        return Result.success("sessionStatus=closed");
    }

    @Override
    public Result<?> evaluate(Map<String, Object> params) {
        Long sessionId = Long.valueOf(params.get("sessionId").toString());
        Integer score = Integer.valueOf(params.get("score").toString());
        
        ChatSession session = this.getById(sessionId);
        if (session != null && session.getSessionStatus() == 1) { // 必须是已关闭才能评价
            session.setEvaluateScore(score);
            this.updateById(session);
            Map<String, Object> res = new HashMap<>();
            res.put("evaluateId", System.currentTimeMillis());
            res.put("status", "success");
            return Result.success(res);
        }
        return Result.error(400, "会话未关闭或不存在");
    }

    @Override
    public Result<?> tagSession(Map<String, Object> params) {
        Long sessionId = Long.valueOf(params.get("sessionId").toString());
        Long tagId = Long.valueOf(params.get("tagId").toString());
        ChatSession session = this.getById(sessionId);
        if (session != null) {
            session.setTagId(tagId);
            this.updateById(session);
            Map<String, Object> res = new HashMap<>();
            res.put("tagRecordId", System.currentTimeMillis());
            res.put("status", "success");
            return Result.success(res);
        }
        return Result.error(400, "会话不存在");
    }

    @Override
    public Result<?> channelAccess(Map<String, Object> params) {
        // 多渠道接入简易实现 (基于创建新会话)
        return createSession(params);
    }
}\n