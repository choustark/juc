package org.chou.xml;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 交易id请求对象
 * xml 格式 <ns2:TransactionIDRequest xmlns:ns2="http://www.ros.ie/schemas/customs/transactionidrequest/v1&#34;&gt;
 *     			<ns2:Transactions>
 *     		    	<ns2:NumberOfTxIds>1</ns2:NumberOfTxIds>
 *     			</ns2:Transactions>
 *     	    </ns2:TransactionIDRequest>
 * @author zhouchengjin
 * @since 2024/6/27 下午4:07
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JacksonXmlRootElement(namespace = "http://www.ros.ie/schemas/customs/transactionidrequest/v1", localName = "ns2:TransactionIDRequest")
public class TransactionIDRequest implements Serializable {

    @JacksonXmlProperty(localName = "xmlns:ns2", isAttribute = true)
    private String xmlns;

    private static final long serialVersionUID = -1283586335168772017L;

    @JacksonXmlProperty(localName = "ns2:Transactions")
    private Transactions transactions;
}

