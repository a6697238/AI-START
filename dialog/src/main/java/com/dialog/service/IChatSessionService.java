package com.dialog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dialog.entity.ChatSession;
import com.dialog.common.Result;
import java.util.Map;

public interface IChatSessionService extends IService<ChatSession> {
    Result<?> createSession(Map<String, Object> params);
    Result<?> transfer(Map<String, Object> params);
    Result<?> closeSession(Map<String, Object> params);
    Result<?> evaluate(Map<String, Object> params);
    Result<?> tagSession(Map<String, Object> params);
    Result<?> channelAccess(Map<String, Object> params);
}\n