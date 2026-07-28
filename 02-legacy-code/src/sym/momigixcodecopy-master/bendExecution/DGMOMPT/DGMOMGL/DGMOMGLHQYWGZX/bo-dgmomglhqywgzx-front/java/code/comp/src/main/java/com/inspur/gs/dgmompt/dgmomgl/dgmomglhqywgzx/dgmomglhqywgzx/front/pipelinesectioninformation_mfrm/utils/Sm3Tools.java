package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils;

import cn.hutool.crypto.SmUtil;
import io.iec.edp.caf.commons.utils.ByteUtils;
import org.bouncycastle.crypto.digests.SM3Digest;

import java.io.UnsupportedEncodingException;

/**
 * SM3算法工具类
 */
public class Sm3Tools {

    /**
     * sm3加密
     * @param text： 要加密的文本
     */
    public static void Sm3EncryptByHutool(String text){
        String sm3 = SmUtil.sm3(text);
        System.out.println("[Sm3EncryptByHutool] hex:" + sm3);
    }

    /**
     * SM3加密
     * @param content  要加密的内容
     */
    public static String  Sm3EncryptText(String content) throws UnsupportedEncodingException {
        byte[] bytes = content.getBytes();
        byte[] hash = hash(bytes);
        String sm3 = ByteUtils.toHexString(hash);
        System.out.println("[Sm3EncryptText]sm3 hex:" + sm3);
        return sm3;
    }

    public static byte[] hash(byte[] srcData){
        SM3Digest digest=new SM3Digest();
        digest.update(srcData,0,srcData.length);
        byte[] bytes = new byte[digest.getDigestSize()];
        digest.doFinal(bytes,0);
        return bytes;
    }

    /**
     * 主函数
     * @param args
     */
    public static void main(String[] args) throws UnsupportedEncodingException {
        Sm3EncryptByHutool("abc");
        Sm3EncryptText("abc");
    }

}