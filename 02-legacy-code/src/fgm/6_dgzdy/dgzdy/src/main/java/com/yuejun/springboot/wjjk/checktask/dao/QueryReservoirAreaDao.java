package com.yuejun.springboot.wjjk.checktask.dao;

public class QueryReservoirAreaDao {
    private String houseId;
    private String goodsAllocationId;
    private String drawing;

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

    public String getDrawing() {
        return drawing;
    }

    public void setDrawing(String drawing) {
        this.drawing = drawing;
    }
}
