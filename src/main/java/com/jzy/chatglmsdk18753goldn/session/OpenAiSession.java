package com.jzy.chatglmsdk18753goldn.session;

import com.jzy.chatglmsdk18753goldn.domain.zhipu.chat.ChatCompletionRequest;
import com.jzy.chatglmsdk18753goldn.domain.zhipu.chat.ChatCompletionSyncResponse;
import com.jzy.chatglmsdk18753goldn.domain.zhipu.chat.ImageCompletionRequest;
import com.jzy.chatglmsdk18753goldn.domain.zhipu.chat.ImageCompletionResponse;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;

import java.util.concurrent.CompletableFuture;

/**
 * @description 会话服务接口
 */
public interface OpenAiSession {

    EventSource completions(ChatCompletionRequest chatCompletionRequest, EventSourceListener eventSourceListener) throws Exception;

    CompletableFuture<String> completions(ChatCompletionRequest chatCompletionRequest) throws Exception;

    ChatCompletionSyncResponse completionsSync(ChatCompletionRequest chatCompletionRequest) throws Exception;

    ImageCompletionResponse genImages(ImageCompletionRequest imageCompletionRequest) throws Exception;

    Configuration configuration();

}
