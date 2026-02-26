package com.alibaba.aliexpress.gundam.ocean.netscene;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.InterfaceC4062d;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanParam2Result;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.netscene.f */
/* loaded from: classes.dex */
public abstract class AbstractC4078f {

    /* renamed from: a */
    public static long f13901a;

    /* renamed from: b */
    public static InterfaceC4062d f13902b;

    /* renamed from: a */
    public static void m17137a(GdmOceanParam2Result gdmOceanParam2Result, String str) throws GdmOceanServerHeaderException {
        GdmOceanParam2Result.Head head;
        String str2;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        String str3 = str;
        if (gdmOceanParam2Result == null || (head = gdmOceanParam2Result.head) == null || head.code == null) {
            throw new GdmOceanServerHeaderException("Result is null", str3);
        }
        f13901a = head.serverTime - System.currentTimeMillis();
        if (f13902b != null && (str2 = gdmOceanParam2Result.head.f13892op) != null && str2.length() > 0) {
            f13902b.onEvent(gdmOceanParam2Result.head.f13892op);
        }
        if ("200".equals(gdmOceanParam2Result.head.code)) {
            return;
        }
        GdmOceanParam2Result.Head head2 = gdmOceanParam2Result.head;
        throw new GdmOceanServerHeaderException(head2.code, head2.message, head2.serverErrorCode, head2.traceId, str3);
    }

    /* renamed from: b */
    public static void m17138b(InterfaceC4062d interfaceC4062d) {
        f13902b = interfaceC4062d;
    }
}
