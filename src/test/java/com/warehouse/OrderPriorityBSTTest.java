package com.warehouse;

import com.warehouse.entity.Order;
import com.warehouse.service.OrderPriorityBST;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderPriorityBSTTest {
    @Test
    public void testBSTInsertAndFindHighestLowest() {
        OrderPriorityBST bst = new OrderPriorityBST();
        Order o1 = new Order(); o1.setPriorityLevel(5); o1.setId(1L);
        Order o2 = new Order(); o2.setPriorityLevel(2); o2.setId(2L);
        Order o3 = new Order(); o3.setPriorityLevel(8); o3.setId(3L);
        bst.insert(o1); bst.insert(o2); bst.insert(o3);
        assertEquals(2, bst.findHighest().getPriorityLevel());
        assertEquals(8, bst.findLowest().getPriorityLevel());
    }
}
