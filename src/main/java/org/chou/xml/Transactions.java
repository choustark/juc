package org.chou.xml;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

 /**
 * @author zhouchengjin
 * @since 2024/6/27 下午4:48
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JacksonXmlRootElement(namespace = "")
public class Transactions {
    @JacksonXmlProperty(localName = "ns2:NumberOfTxIds")
    private int numberOfTxIds;
}
