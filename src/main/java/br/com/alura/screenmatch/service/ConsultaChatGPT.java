


// como eu não tenho créditos dentro do chatgpt API eu não pude utilizar o código abaixo





//package br.com.alura.Screenmatch.service;
//
//import com.theokanning.openai.completion.CompletionRequest;
//import com.theokanning.openai.service.OpenAiService;
//
//public class ConsultaChatGPT {
//    public static String obterTraducao(String texto) {
//        OpenAiService service = new OpenAiService("SUA API");
//
//        CompletionRequest requisicao = CompletionRequest.builder()
//                .model("gpt-3.5-turbo-instruct")
//                .prompt("traduza para o português o texto: " + texto)
//                .maxTokens(1000)
//                .temperature(0.7)
//                .build();
//
//        var resposta = service.createCompletion(requisicao);
//        return resposta.getChoices().get(0).getText();
//    }
//}
//                            // VERSÃO MAIS RECENTE PARA FAZER O MESMO SERVIÇO
//
//		<dependency>
//			<groupId>com.openai</groupId>
//			<artifactId>openai-java</artifactId>
//			<version>4.20.0</version>
//			<scope>compile</scope>
//		</dependency>
//
//
//
//package br.com.alura.Screenmatch.service;
//
//import com.openai.client.OpenAIClient;
//import com.openai.client.okhttp.OpenAIOkHttpClient;
//import com.openai.models.ChatModel;
//import com.openai.models.chat.completions.ChatCompletion;
//import com.openai.models.chat.completions.ChatCompletionCreateParams;
//
//public class ConsultaChatGPT {
//
//    private static final OpenAIClient client = OpenAIOkHttpClient.builder()
//            .apiKey("SUA API")
//            .build();
//
//    public static String obterTraducao(String texto) {
//
//        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
//                .model(ChatModel.GPT_4_1_MINI)
//                .temperature(0.2)
//                .maxCompletionTokens(200)
//                .addUserMessage("traduza para o português o texto: " + texto)
//                .build();
//
//        ChatCompletion resp = client.chat().completions().create(params);
//
//        return resp.choices().get(0).message().content().orElse("");
//    }
//}