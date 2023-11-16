package cn.edu.zsc.scaffold.framework.message.sms;


import cn.hutool.core.util.ObjectUtil;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author pegnzheng
 */
@AllArgsConstructor
@Component
public class SmsSender {

    private final SmsProperties properties;
    @Qualifier("apiRestTemplate")
    private final RestTemplate restTemplate;

    @Async
    public void send(String mobile, String text) {
        MultiValueMap<String, Object> params = new LinkedMultiValueMap<>();
        params.add("apikey", properties.apiKey);
        params.add("mobile", mobile);
        params.add("text", text);
        restTemplate.postForObject(properties.singleSendUrl, params, String.class);
    }

    @Async
    public void send(Set<String> mobiles, String text) {
        MultiValueMap<String, Object> params = new LinkedMultiValueMap<>();
        params.add("apikey", properties.apiKey);
        params.add("mobile", mobiles.stream().filter(ObjectUtil::isNotEmpty).collect(Collectors.joining(",")));
        params.add("text", text);
        restTemplate.postForObject(properties.batchSendUrl, params, String.class);
    }

}
