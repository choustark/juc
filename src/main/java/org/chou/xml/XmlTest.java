package org.chou.xml;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import lombok.extern.slf4j.Slf4j;

/**
 * @author by Axel
 * @since 2024/6/27 下午9:46
 */
@Slf4j
public class XmlTest {
    public static void main(String[] args) throws JsonProcessingException {
        TransactionIDRequest request = TransactionIDRequest
                .builder()
                .transactions(Transactions
                        .builder()
                        .numberOfTxIds(1)
                        .build())
                .build();
        XmlMapper xmlMapper = new XmlMapper();
        xmlMapper.enable(SerializationFeature.INDENT_OUTPUT);
        xmlMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        xmlMapper.configure(SerializationFeature.WRAP_ROOT_VALUE, false);
        xmlMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        xmlMapper.setPropertyNamingStrategy(PropertyNamingStrategy.UPPER_CAMEL_CASE);

        String xmlContent = xmlMapper.writeValueAsString(request);
        log.info("xmlMapper.writeValueAsString(request) result:{}", xmlContent);
    }
}
