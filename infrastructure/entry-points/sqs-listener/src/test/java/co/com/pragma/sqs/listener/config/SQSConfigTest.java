package co.com.pragma.sqs.listener.config;

import co.com.pragma.sqs.listener.helper.SQSListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.metrics.LoggingMetricPublisher;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.DeleteMessageRequest;
import software.amazon.awssdk.services.sqs.model.DeleteMessageResponse;
import software.amazon.awssdk.services.sqs.model.Message;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageResponse;

import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class SQSConfigTest {

    @InjectMocks
    private SQSConfig sqsConfig;

    @Mock
    private SqsAsyncClient sqsAsyncClient;

    @Mock
    private SQSProperties sqsProperties;

    private Function<Message, Mono<Void>> processor;

    @BeforeEach
    void init() {
        MockitoAnnotations.openMocks(this);

        when(sqsProperties.region()).thenReturn("us-east-1");
        when(sqsProperties.queueUrl()).thenReturn("http://localhost:4566/00000000000/queue-sqs");
        when(sqsProperties.waitTimeSeconds()).thenReturn(20);
        when(sqsProperties.maxNumberOfMessages()).thenReturn(10);
        when(sqsProperties.numberOfThreads()).thenReturn(1);
        when(sqsProperties.endpoint()).thenReturn(null); // para el test de endpoint nulo

        var message = Message.builder().body("test-message").receiptHandle("abc123").build();
        var messageResponse = ReceiveMessageResponse.builder().messages(message).build();
        var deleteResponse = DeleteMessageResponse.builder().build();

        when(sqsAsyncClient.receiveMessage(any(ReceiveMessageRequest.class)))
                .thenReturn(CompletableFuture.completedFuture(messageResponse));
        when(sqsAsyncClient.deleteMessage(any(DeleteMessageRequest.class)))
                .thenReturn(CompletableFuture.completedFuture(deleteResponse));

        processor = msg -> Mono.empty();
    }

    @Test
    void configSQSListenerIsNotNull() {
        SQSListener listener = sqsConfig.sqsListener(sqsAsyncClient, sqsProperties, processor);
        assertThat(listener).isNotNull();
    }

    @Test
    void configSqsIsNotNull() {
        var publisher = LoggingMetricPublisher.create();
        var client = sqsConfig.configSqs(sqsProperties, publisher);
        assertThat(client).isNotNull();
    }

    @Test
    void configSqsWhenEndpointIsNotNull() {
        var publisher = LoggingMetricPublisher.create();
        when(sqsProperties.endpoint()).thenReturn("http://localhost:4566");
        var client = sqsConfig.configSqs(sqsProperties, publisher);
        assertThat(client).isNotNull();
    }

    @Test
    void resolveEndpointIsNull() {
        var endpoint = sqsConfig.resolveEndpoint(sqsProperties);
        assertThat(endpoint).isNull();
    }
}
