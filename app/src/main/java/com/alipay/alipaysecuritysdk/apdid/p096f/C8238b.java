package com.alipay.alipaysecuritysdk.apdid.p096f;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.p129ut.device.UTDevice;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.f.b */
/* loaded from: classes.dex */
public final class C8238b {
    /* renamed from: a */
    public static String m30970a(Context context) {
        try {
            return (String) UTDevice.class.getMethod("getUtdid", Context.class).invoke(null, context);
        } catch (Exception e11) {
            C8256b.m31038a("SEC_SDK-apdid", "utdid error.", e11);
            return "";
        }
    }
}
