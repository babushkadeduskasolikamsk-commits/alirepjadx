package com.alipay.alipaysecuritysdk.apdid.p093c;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.p101a.C8251a;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p104d.C8261a;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import java.nio.ByteBuffer;
import java.util.UUID;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.c.b */
/* loaded from: classes.dex */
public final class C8228b {

    /* renamed from: a */
    private static final String f25342a = "EQopzyui)H)ipQW9";

    /* renamed from: a */
    private static String m30949a() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(48);
        byteBufferAllocate.putShort((short) 3);
        byteBufferAllocate.put(UUID.randomUUID().toString().getBytes());
        byteBufferAllocate.putLong(System.currentTimeMillis());
        byteBufferAllocate.flip();
        byteBufferAllocate.array();
        try {
            return C8251a.m31023a(f25342a, byteBufferAllocate.toString());
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-apdid", e11);
            return "";
        }
    }

    /* renamed from: a */
    public static String m30950a(Context context) {
        String strM31118a = C8261a.m31118a(context, "alipay_login_clientkey_random", "login_clientkey_random");
        if (C8267e.m31132c(strM31118a)) {
            strM31118a = "";
        }
        if (C8267e.m31132c(strM31118a)) {
            strM31118a = m30949a();
            if (C8267e.m31132c(strM31118a)) {
                return "";
            }
            C8261a.m31119a(context, "alipay_login_clientkey_random", "login_clientkey_random", strM31118a);
        }
        return strM31118a;
    }
}
