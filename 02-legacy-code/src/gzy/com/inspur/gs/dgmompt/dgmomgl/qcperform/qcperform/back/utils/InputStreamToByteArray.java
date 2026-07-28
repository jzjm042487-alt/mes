package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.utils;

import java.io.InputStream;
import java.io.IOException;

public class InputStreamToByteArray {
    public static byte[] readFully(InputStream inputStream) throws IOException {
        byte[] buffer = new byte[1024];
        int bytesRead = 0;
        int byteRead;
        while ((byteRead = inputStream.read(buffer, bytesRead, buffer.length - bytesRead)) != -1) {
            bytesRead += byteRead;
            if (bytesRead == buffer.length) {
                buffer = growBuffer(buffer, buffer.length * 2);
            }
        }
        return (bytesRead == buffer.length) ? buffer : copyOf(buffer, bytesRead);
    }

    private static byte[] growBuffer(byte[] buffer, int newLength) {
        return copyOf(buffer, newLength);
    }

    private static byte[] copyOf(byte[] original, int newLength) {
        byte[] copy = new byte[newLength];
        System.arraycopy(original, 0, copy, 0, Math.min(original.length, newLength));
        return copy;
    }
}
