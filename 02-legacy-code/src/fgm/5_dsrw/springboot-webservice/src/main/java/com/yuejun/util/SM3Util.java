package com.yuejun.util;

import org.bouncycastle.crypto.digests.SM3Digest;
import org.bouncycastle.util.encoders.Hex;

public class SM3Util {
    public static String sm3Digest(String msg) {
        SM3Digest digest = new SM3Digest();
        byte[] data = msg.getBytes();
        digest.update(data, 0, data.length);
        byte[] result = new byte[digest.getDigestSize()];
        digest.doFinal(result, 0);
        return new String(Hex.encode(result));
    }
}