package com.dialog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dialog.entity.ChatMessage;
import com.dialog.common.Result;
import java.util.Map;

public interface IChatMessageService extends IService<ChatMessage> {
    Result<?> sendMessage(Map<String, Object> params);
    Result<?> getHistory(Long sessionId);
}\n