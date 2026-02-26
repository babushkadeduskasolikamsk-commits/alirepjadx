package com.alipay.alipaysecuritysdk.common.p102b;

import android.util.Base64;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.taobao.orange.OConstant;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.alipay.alipaysecuritysdk.common.b.c */
/* loaded from: classes.dex */
public final class C8254c {
    /* renamed from: a */
    public static String m31032a(String str) throws IOException {
        if (C8267e.m31132c(str)) {
            return "";
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes(OConstant.UTF_8));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = byteArrayInputStream.read(bArr, 0, 1024);
                if (i11 == -1) {
                    gZIPOutputStream.flush();
                    gZIPOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    byteArrayInputStream.close();
                    return new String(Base64.encode(byteArray, 2));
                }
                gZIPOutputStream.write(bArr, 0, i11);
            }
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-tool", e11);
            return "";
        }
    }
}
