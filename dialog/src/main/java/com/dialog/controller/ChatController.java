package com.dialog.controller;

import com.dialog.common.Result;
import com.dialog.service.IChatMessageService;
import com.dialog.service.IChatSessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

/**
 * 智能对话模块接口 (15个核心接口)
 */
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private IChatSessionService chatSessionService;
    
    @Autowired
    private IChatMessageService chatMessageService;

    // 1. 创建用户对话会话
    @PostMapping("/session/create")
    public Result<?> createSession(@RequestBody Map<String, Object> params) {
        return chatSessionService.createSession(params);
    }

    // 2. 发送智能对话消息
    @PostMapping("/message/send")
    public Result<?> sendMessage(@RequestBody Map<String, Object> params) {
        return chatMessageService.sendMessage(params);
    }

    // 3. 查询对话历史记录
    @GetMapping("/history/{sessionId}")
    public Result<?> getHistory(@PathVariable Long sessionId) {
        return chatMessageService.getHistory(sessionId);
    }

    // 4. 转接人工客服
    @PostMapping("/transfer")
    public Result<?> transfer(@RequestBody Map<String, Object> params) {
        return chatSessionService.transfer(params);
    }

    // 5. 关闭对话会话
    @PutMapping("/session/close")
    public Result<?> closeSession(@RequestBody Map<String, Object> params) {
        return chatSessionService.closeSession(params);
    }

    // 6. 会话满意度评价
    @PostMapping("/evaluate")
    public Result<?> evaluate(@RequestBody Map<String, Object> params) {
        return chatSessionService.evaluate(params);
    }

    // 7. 获取客服快捷回复 (此处暂保留Mock)
    @GetMapping("/quickReply")
    public Result<?> getQuickReply(@RequestParam Long csId) {
        return Result.success("获取快捷回复成功");
    }

    // 8. 知识库智能检索 (此处暂保留Mock)
    @GetMapping("/knowledge")
    public Result<?> searchKnowledge(@RequestParam String keyword) {
        return Result.success("知识库检索成功");
    }

    // 26. 客服快捷回复管理 (此处暂保留Mock)
    @PostMapping("/quickReply/manage")
    public Result<?> manageQuickReply(@RequestBody Map<String, Object> params) {
        return Result.success("快捷回复管理成功");
    }

    // 27. 对话会话转接记录查询 (此处暂保留Mock)
    @GetMapping("/transfer/record")
    public Result<?> getTransferRecord(@RequestParam Map<String, Object> params) {
        return Result.success("获取转接记录成功");
    }

    // 28. 知识库内容维护 (此处暂保留Mock)
    @PostMapping("/knowledge/maintain")
    public Result<?> maintainKnowledge(@RequestBody Map<String, Object> params) {
        return Result.success("知识库维护成功");
    }

    // 29. AI机器人话术配置 (此处暂保留Mock)
    @PutMapping("/robot/config")
    public Result<?> configRobot(@RequestBody Map<String, Object> params) {
        return Result.success("机器人配置成功");
    }

    // 30. 用户对话标签标注
    @PostMapping("/session/tag")
    public Result<?> tagSession(@RequestBody Map<String, Object> params) {
        return chatSessionService.tagSession(params);
    }

    // 31. 对话会话超时提醒 (此处暂保留Mock)
    @GetMapping("/session/timeout/remind")
    public Result<?> timeoutRemind(@RequestParam Map<String, Object> params) {
        return Result.success("获取会话超时提醒成功");
    }

    // 32. 多渠道对话接入
    @PostMapping("/channel/access")
    public Result<?> channelAccess(@RequestBody Map<String, Object> params) {
        return chatSessionService.channelAccess(params);
    }
}\n