package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.OrderFgm;

import java.util.Date;
import java.util.List;

public class OrderFgmServiceImpl implements OrderFgmService {


    @Override
    public String createNewOrder(OrderFgm order) {
        return null;
    }

    @Override
    public OrderFgm findOrderById(String id) {
        OrderFgm order = new OrderFgm();
        order.setId("11111111111");
        order.setName("eeeeeeeeee");
        order.setAmount(8000.00);
        return order;
    }

    @Override
    public List<OrderFgm> findOrderByCreationDate(Date begin, Date end, Integer page, Integer limit) {
        return null;
    }

    @Override
    public void removeById(String id) {

    }


}
