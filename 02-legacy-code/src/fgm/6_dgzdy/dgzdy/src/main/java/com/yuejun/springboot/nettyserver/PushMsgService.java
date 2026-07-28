package com.yuejun.springboot.nettyserver;


/**
 * @author fgm
 * @create 2023-01-09 13:13
 */
public interface PushMsgService {



    /**
     * 推送给指定用户
     */
    void pushMsgToOne(String userId, String msg);

    /**
     * 推送给所有用户
     */
    void pushMsgToAll(String msg);

}
