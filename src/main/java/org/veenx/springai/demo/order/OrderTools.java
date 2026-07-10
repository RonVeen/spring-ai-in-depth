package org.veenx.springai.demo.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class OrderTools {

    private static final Logger log = LoggerFactory.getLogger(OrderTools.class);

    private final OrderRepository orderRepository;

    public OrderTools(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Tool(description = """
            Look up a BrightCart order by its order number. Returns the product,
            current status, order date, estimated delivery date, and customer email.
            Use this whenever a ticket references a specific order number to verify
            the order's real status.
            """)
    public Order getOrderByNumber(
            @ToolParam(description = "The order number, e.g. BC-48291") String orderNumber) {
        log.info("Tool called: getOrderByNumber({})", orderNumber);
        return orderRepository.findByOrderNumber(orderNumber);
    }
}
