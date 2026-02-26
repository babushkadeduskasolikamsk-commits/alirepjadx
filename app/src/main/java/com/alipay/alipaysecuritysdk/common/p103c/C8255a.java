package com.alipay.alipaysecuritysdk.common.p103c;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Map;

/* renamed from: com.alipay.alipaysecuritysdk.common.c.a */
/* loaded from: classes.dex */
public final class C8255a {

    /* renamed from: a */
    public static a f25393a;

    /* renamed from: com.alipay.alipaysecuritysdk.common.c.a$a */
    /* loaded from: classes4.dex */
    public interface a {
        /* renamed from: on */
        void mo31034on(String str, String str2, String str3, Map<String, String> map);
    }

    /* renamed from: a */
    public static void m31033a(String str, String str2, String str3) {
        C8256b.m31037a("SEC_SDK-event", "event: " + str + AVFSCacheConstants.COMMA_SEP + str2 + AVFSCacheConstants.COMMA_SEP + str3 + AVFSCacheConstants.COMMA_SEP);
        a aVar = f25393a;
        if (aVar != null) {
            aVar.mo31034on(str, str2, str3, null);
        }
    }
}
