package com.yuejun.springboot.nettyserver;


import com.yuejun.springboot.fgmjk.util.BaseException;
import com.yuejun.springboot.fgmjk.util.BaseRuntimeException;
import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;


import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

/**
 * @author fgm
 * @create 2023-01-09 13:14
 */
@Service
public class PushMsgServiceImpl implements PushMsgService {

    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd :hh:mm:ss");

    @Override
    public void pushMsgToOne(String userId, String msg){
        try {
            if(!StringUtils.isEmpty(userId)){
                Channel channel = NettyConfig.getChannel(userId);
                if (!Objects.isNull(channel)) {
                    channel.writeAndFlush(new TextWebSocketFrame(dateFormat.format(new Date())+">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>"+msg));
                    //throw new RuntimeException("未连接socket服务器");
                    //throwException("未连接WebSocket服务器!!!", -1);
                }
            }
        } catch (Exception e) {
            System.out.println("未连接WebSocket服务器,不做处理..................");
            e.printStackTrace();
        }
    }

    @Override
    public void pushMsgToAll(String msg) {
        NettyConfig.getChannelGroup().writeAndFlush(new TextWebSocketFrame(dateFormat.format(new Date())+"---------->>>>>>>>>>"+msg));
    }

    /**
     * 抛出错误
     * @param argErrMessage 异常信息
     */
    private void throwException(String argErrMessage, int errorCode) throws BaseException {
        BaseRuntimeException baseEx = new BaseRuntimeException();
        baseEx.setAlterErrMessage(argErrMessage);
        baseEx.setErrorCode(errorCode);
        // 抛出异常
        throw baseEx;
    }

}
