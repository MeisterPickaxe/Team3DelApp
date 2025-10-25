package Payment_system;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor

public class TossPaymentClient {

    private final RestTemplate restTemplate;

    @Value("${payment.toss.secret-key}")
    private String secretKey;

    private static final String BASE_URL = "https://api.tosspayments.com/v1";

    /**
     * 결제 승인 API
     * POST /v1/payments/confirm
     */
    public Map<String, Object> confirmPayment(String paymentKey, String orderId, Long amount) {
        String url = BASE_URL + "/payments/confirm";

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("paymentKey", paymentKey);
        requestBody.put("orderId", orderId);
        requestBody.put("amount", amount);

        // HTTP 요청
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, createHeaders());

        log.info("토스 결제 승인 요청 - orderId: {}, amount: {}", orderId, amount);


        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);
            log.info("토스 결제 승인 성공 - paymentKey: {}", paymentKey);
            return response.getBody();
        } catch (HttpClientErrorException e) {
            log.error("토스 결제 승인 실패 - status: {}, body: {}",
                    e.getStatusCode(), e.getResponseBodyAsString());
            throw new RuntimeException("결제 승인 실패: " + e.getResponseBodyAsString());
        }
    }

    /**
     * 결제 취소 API
     * POST /v1/payments/{paymentKey}/cancel
     */

    public Map<String, Object> cancelPayment(String paymentKey, String cancelReason) {
        String url = BASE_URL + "/payments/" + paymentKey + "/cancel";

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("cancelReason", cancelReason);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, createHeaders());

        log.info("토스 결제 취소 요청 - paymentKey: {}, reason: {}", paymentKey, cancelReason);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);
            log.info("토스 결제 취소 성공 - paymentKey: {}", paymentKey);
            return response.getBody();

        } catch (HttpClientErrorException e) {
            log.error("토스 결제 취소 실패 - status: {}, body: {}",
                    e.getStatusCode(), e.getResponseBodyAsString());
            throw new RuntimeException("결제 취소 실패: " + e.getResponseBodyAsString());
        }
    }

    /**
     * 결제 조회 API
     * GET /v1/payments/{paymentKey}
     */
    public Map<String, Object> getPayment(String paymentKey) {
        String url = BASE_URL + "/payments/" + paymentKey;
        HttpEntity<Void> entity = new HttpEntity<>(createHeaders());

        try {
            ResponseEntity<Map> response = restTemplate.exchange(
                    url, HttpMethod.GET, entity, Map.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            throw new RuntimeException("결제 조회 실패: " + e.getResponseBodyAsString());
        }
    }


/**
 * HTTP 헤더 생성
 */
    private HttpHeaders createHeaders() {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Basic " + encodeSecretKey());
            headers.setContentType(MediaType.APPLICATION_JSON);
            return headers;
    }

    /*
    SecretKey Base64
     */
    private String encodeSecretKey() {
        String credentials = secretKey + ":";
        return Base64.getEncoder()
                .encodeToString(credentials.getBytes(StandardCharsets.UTF_8));
    }
}
