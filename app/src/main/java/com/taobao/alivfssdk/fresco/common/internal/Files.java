package com.taobao.alivfssdk.fresco.common.internal;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes5.dex */
public class Files {
    private Files() {
    }

    public static byte[] readFile(InputStream inputStream, long j11) throws IOException {
        if (j11 <= 2147483647L) {
            return j11 == 0 ? ByteStreams.toByteArray(inputStream) : ByteStreams.toByteArray(inputStream, (int) j11);
        }
        throw new OutOfMemoryError("file is too large to fit in a byte array: " + j11 + " bytes");
    }

    public static byte[] toByteArray(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] file2 = readFile(fileInputStream, fileInputStream.getChannel().size());
            fileInputStream.close();
            return file2;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            throw th;
        }
    }
}
