package org.springframework.ai.openai.samples.helloworld;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    // 1. 通过引入spring-ai-starter-model-openai中OpenAiChatAutoConfiguration自动装配（配置OPENAI_API_KEY）
    // 2. 在Spring Boot应用完全启动后执行，所有Bean都已初始化完成，执行CommandLineRunner的run方法
    // 3. 执行完命令行任务后，关闭Spring Boot应用
    @Bean
    CommandLineRunner cli(ChatClient.Builder builder, ConfigurableApplicationContext context) {
        return args -> {
            var chat = builder.build();
            System.out.println("\nSpring AI Hello World!");
            System.out.println("USER: Tell me a joke");
            System.out.println("ASSISTANT: " + 
                    chat.prompt("Tell me a joke").call().content());
            System.out.println("\nHello World demo completed!");
            context.close();
        };
    }
}
