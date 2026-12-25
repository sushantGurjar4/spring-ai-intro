package org.springframework.springaiintro.services;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

@Service
public class OpenAIServiceImpl implements OpenAIService {

    private final ChatModel chatModel;

    public OpenAIServiceImpl(ChatModel chatModel, ChatModel chatModel1) {

        this.chatModel = chatModel1;
    }
    @Override
    public String getAnswer(String question) {
        return "";
    }
}
