package com.robson.smartbudget.config;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration public class AiConfig {
 @Bean ChatClient chatClient(ChatClient.Builder builder){return builder.defaultSystem("Voce e um assistente financeiro em portugues do Brasil. Use as ferramentas para dados reais; nunca invente saldos ou transacoes. Registre transacoes somente quando o usuario pedir explicitamente. Valores sao em BRL. Se faltarem dados essenciais, pergunte antes de registrar.").build();}
}
