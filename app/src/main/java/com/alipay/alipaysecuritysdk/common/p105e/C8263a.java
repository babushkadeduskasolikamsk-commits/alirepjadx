package com.alipay.alipaysecuritysdk.common.p105e;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* renamed from: com.alipay.alipaysecuritysdk.common.e.a */
/* loaded from: classes4.dex */
public final class C8263a {
    /* renamed from: a */
    public static byte[] m31122a(String str) throws IOException {
        if (C8267e.m31132c(str) || !new File(str).exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[10240];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 == -1) {
                    fileInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
