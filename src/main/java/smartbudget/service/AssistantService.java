package com.robson.smartbudget.service;
import com.robson.smartbudget.tools.FinancialTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
@Service public class AssistantService {
 private final ChatClient client;private final FinancialTools tools;
 public AssistantService(ChatClient client,FinancialTools tools){this.client=client;this.tools=tools;}
 public String ask(String message){return client.prompt().user(message).tools(tools).call().content();}
}
