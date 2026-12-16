package com.demo.order;

import org.apache.ibatis.builder.xml.XMLMapperBuilder;
import org.apache.ibatis.session.Configuration;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderMapperTest {
    @Test void mapsPhoneNumber() throws Exception {
        String path = "mapper/order/OrderMapper.xml";
        var config = new Configuration();
        try (var in = getClass().getClassLoader().getResourceAsStream(path)) {
            new XMLMapperBuilder(in, config, path, config.getSqlFragments()).parse();
            var map = config.getResultMap("com.demo.order.OrderMapper.orderResultMap");
            assertTrue(map.getResultMappings().stream().anyMatch(m ->
                m.getProperty().equals("phoneNumber") && m.getColumn().equals("phone")));
        }
    }
}
