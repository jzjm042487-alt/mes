package com.yuejun.springboot.wjjk.inventoryInquiry.dao;

public class QueryReservoirAreaDao {
    private String houseId;
    private String goodsAllocationId;

    public String getHouseId() {
        return houseId;
    }

    public void setHouseId(String houseId) {
        this.houseId = houseId;
    }

    public String getGoodsAllocationId() {
        return goodsAllocationId;
    }

    public void setGoodsAllocationId(String goodsAllocationId) {
        this.goodsAllocationId = goodsAllocationId;
    }
}
