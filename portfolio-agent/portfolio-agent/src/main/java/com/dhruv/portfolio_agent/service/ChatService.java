package com.dhruv.portfolio_agent.service;

import com.dhruv.portfolio_agent.client.LlmClient;
import com.dhruv.portfolio_agent.dto.ResponseDto;
import com.dhruv.portfolio_agent.knowledge.KnowledgeLoader;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final KnowledgeLoader knowledgeLoader;
    private final LlmClient llmClient;

    public ChatService(KnowledgeLoader knowledgeLoader, LlmClient llmClient) {
        this.knowledgeLoader = knowledgeLoader;
        this.llmClient = llmClient;
    }
    public ResponseDto chatanswer(String question) {
        String core = knowledgeLoader.getCore();
        String first = llmClient.chat(core, question).trim();

        if (!first.startsWith("FILE:")) {
            return new ResponseDto(first);
        }

        String fileName = first.substring(6).trim();
        //System.out.println("fileName=[" + fileName + "]");
        String file = knowledgeLoader.getFile(fileName);

        if (file == null) {
            return new ResponseDto("Is baare mein meri paas jaankari nahi hai.");
        }

        String context = core + "\n\n" + file;
        //System.out.println("CALL 2 chal raha hai");
        String finalAnswer = llmClient.chat(context, question);
       // System.out.println("LLM ka jawab: " + finalAnswer);
        return new ResponseDto(finalAnswer);
    }

}
