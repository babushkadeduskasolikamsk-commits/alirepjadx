package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import java.util.Calendar;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.kf */
/* loaded from: classes6.dex */
public abstract class AbstractC16383kf {

    /* renamed from: a */
    public static final Map f48052a;

    /* renamed from: b */
    public static final SparseArray f48053b;

    /* renamed from: c */
    public static final Map f48054c;

    /* renamed from: d */
    public static final Map f48055d;

    static {
        HashMap map = new HashMap();
        EnumC16163bk enumC16163bk = EnumC16163bk.FOREGROUND;
        map.put(enumC16163bk, 0);
        EnumC16163bk enumC16163bk2 = EnumC16163bk.BACKGROUND;
        map.put(enumC16163bk2, 1);
        f48052a = Collections.unmodifiableMap(map);
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, enumC16163bk);
        sparseArray.put(1, enumC16163bk2);
        f48053b = sparseArray;
        HashMap map2 = new HashMap();
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_INIT;
        map2.put(enumC15935Sa, 1);
        EnumC15935Sa enumC15935Sa2 = EnumC15935Sa.EVENT_TYPE_REGULAR;
        map2.put(enumC15935Sa2, 4);
        EnumC15935Sa enumC15935Sa3 = EnumC15935Sa.EVENT_TYPE_SEND_REFERRER;
        map2.put(enumC15935Sa3, 5);
        EnumC15935Sa enumC15935Sa4 = EnumC15935Sa.EVENT_TYPE_ALIVE;
        map2.put(enumC15935Sa4, 7);
        EnumC15935Sa enumC15935Sa5 = EnumC15935Sa.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF;
        map2.put(enumC15935Sa5, 26);
        EnumC15935Sa enumC15935Sa6 = EnumC15935Sa.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT;
        map2.put(enumC15935Sa6, 26);
        EnumC15935Sa enumC15935Sa7 = EnumC15935Sa.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE;
        map2.put(enumC15935Sa7, 26);
        EnumC15935Sa enumC15935Sa8 = EnumC15935Sa.EVENT_TYPE_ANR;
        map2.put(enumC15935Sa8, 25);
        EnumC15935Sa enumC15935Sa9 = EnumC15935Sa.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        map2.put(enumC15935Sa9, 26);
        EnumC15935Sa enumC15935Sa10 = EnumC15935Sa.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF;
        map2.put(enumC15935Sa10, 26);
        EnumC15935Sa enumC15935Sa11 = EnumC15935Sa.EVENT_TYPE_EXCEPTION_USER_PROTOBUF;
        map2.put(enumC15935Sa11, 27);
        EnumC15935Sa enumC15935Sa12 = EnumC15935Sa.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF;
        map2.put(enumC15935Sa12, 27);
        EnumC15935Sa enumC15935Sa13 = EnumC15935Sa.EVENT_TYPE_FIRST_ACTIVATION;
        map2.put(enumC15935Sa13, 13);
        EnumC15935Sa enumC15935Sa14 = EnumC15935Sa.EVENT_TYPE_START;
        map2.put(enumC15935Sa14, 2);
        EnumC15935Sa enumC15935Sa15 = EnumC15935Sa.EVENT_TYPE_APP_OPEN;
        map2.put(enumC15935Sa15, 16);
        EnumC15935Sa enumC15935Sa16 = EnumC15935Sa.EVENT_TYPE_APP_UPDATE;
        map2.put(enumC15935Sa16, 17);
        EnumC15935Sa enumC15935Sa17 = EnumC15935Sa.EVENT_TYPE_PERMISSIONS;
        map2.put(enumC15935Sa17, 18);
        EnumC15935Sa enumC15935Sa18 = EnumC15935Sa.EVENT_TYPE_APP_FEATURES;
        map2.put(enumC15935Sa18, 19);
        EnumC15935Sa enumC15935Sa19 = EnumC15935Sa.EVENT_TYPE_SEND_USER_PROFILE;
        map2.put(enumC15935Sa19, 20);
        EnumC15935Sa enumC15935Sa20 = EnumC15935Sa.EVENT_TYPE_SEND_REVENUE_EVENT;
        map2.put(enumC15935Sa20, 21);
        EnumC15935Sa enumC15935Sa21 = EnumC15935Sa.EVENT_TYPE_SEND_AD_REVENUE_EVENT;
        map2.put(enumC15935Sa21, 40);
        EnumC15935Sa enumC15935Sa22 = EnumC15935Sa.EVENT_TYPE_SEND_ECOMMERCE_EVENT;
        map2.put(enumC15935Sa22, 35);
        map2.put(EnumC15935Sa.EVENT_TYPE_CLEANUP, 29);
        EnumC15935Sa enumC15935Sa23 = EnumC15935Sa.EVENT_TYPE_WEBVIEW_SYNC;
        map2.put(enumC15935Sa23, 38);
        EnumC15935Sa enumC15935Sa24 = EnumC15935Sa.EVENT_CLIENT_EXTERNAL_ATTRIBUTION;
        map2.put(enumC15935Sa24, 42);
        f48054c = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap();
        C16601t8 c16601t8 = new C16601t8();
        C16751z8 c16751z8 = new C16751z8(new C15568D8());
        C16626u8 c16626u8 = new C16626u8();
        C15538C3 c15538c3 = new C15538C3(new C15568D8());
        C15852Om c15852Om = new C15852Om(new C15568D8());
        C16283gf c16283gf = new C16283gf();
        C15909R8 c15909r8M54214a = C15933S8.m54214a();
        c15909r8M54214a.f46773b = c16283gf;
        c15909r8M54214a.f46774c = c16283gf;
        C15933S8 c15933s8 = new C15933S8(c15909r8M54214a);
        C15909R8 c15909r8M54214a2 = C15933S8.m54214a();
        c15909r8M54214a2.f46773b = c16751z8;
        C15933S8 c15933s82 = new C15933S8(c15909r8M54214a2);
        C15909R8 c15909r8M54214a3 = C15933S8.m54214a();
        c15909r8M54214a3.f46773b = c15538c3;
        C15933S8 c15933s83 = new C15933S8(c15909r8M54214a3);
        C15909R8 c15909r8M54214a4 = C15933S8.m54214a();
        c15909r8M54214a4.f46773b = c15852Om;
        C15933S8 c15933s84 = new C15933S8(c15909r8M54214a4);
        C15909R8 c15909r8M54214a5 = C15933S8.m54214a();
        c15909r8M54214a5.f46772a = c16601t8;
        C15933S8 c15933s85 = new C15933S8(c15909r8M54214a5);
        C15909R8 c15909r8M54214a6 = C15933S8.m54214a();
        c15909r8M54214a6.f46773b = new C16616tn(new C16751z8());
        C15933S8 c15933s86 = new C15933S8(c15909r8M54214a6);
        map3.put(enumC15935Sa2, c15933s82);
        C15909R8 c15909r8M54214a7 = C15933S8.m54214a();
        c15909r8M54214a7.f46773b = new C16333if();
        map3.put(enumC15935Sa3, new C15933S8(c15909r8M54214a7));
        C15909R8 c15909r8M54214a8 = C15933S8.m54214a();
        c15909r8M54214a8.f46772a = c16601t8;
        c15909r8M54214a8.f46773b = c16626u8;
        c15909r8M54214a8.f46776e = new C15980U7();
        c15909r8M54214a8.f46777f = new C16004V7();
        map3.put(enumC15935Sa4, new C15933S8(c15909r8M54214a8));
        map3.put(enumC15935Sa9, c15933s8);
        map3.put(enumC15935Sa10, c15933s8);
        map3.put(enumC15935Sa11, c15933s83);
        map3.put(enumC15935Sa12, c15933s83);
        map3.put(enumC15935Sa5, c15933s83);
        map3.put(enumC15935Sa6, c15933s83);
        map3.put(enumC15935Sa7, c15933s83);
        map3.put(enumC15935Sa8, c15933s83);
        C15909R8 c15909r8M54214a9 = C15933S8.m54214a();
        c15909r8M54214a9.f46772a = new C16601t8();
        c15909r8M54214a9.f46773b = c15538c3;
        map3.put(enumC15935Sa14, new C15933S8(c15909r8M54214a9));
        EnumC15935Sa enumC15935Sa25 = EnumC15935Sa.EVENT_TYPE_CUSTOM_EVENT;
        C15909R8 c15909r8M54214a10 = C15933S8.m54214a();
        c15909r8M54214a10.f46775d = new C16358jf();
        map3.put(enumC15935Sa25, new C15933S8(c15909r8M54214a10));
        map3.put(enumC15935Sa15, c15933s82);
        map3.put(enumC15935Sa17, c15933s85);
        map3.put(enumC15935Sa18, c15933s85);
        map3.put(enumC15935Sa19, c15933s83);
        map3.put(enumC15935Sa20, c15933s83);
        map3.put(enumC15935Sa21, c15933s83);
        map3.put(enumC15935Sa22, c15933s84);
        map3.put(enumC15935Sa, c15933s86);
        map3.put(enumC15935Sa16, c15933s86);
        map3.put(enumC15935Sa13, c15933s82);
        map3.put(enumC15935Sa23, c15933s82);
        map3.put(enumC15935Sa24, c15933s83);
        f48055d = Collections.unmodifiableMap(map3);
    }

    /* renamed from: a */
    public static C16277g9 m55046a(Long l11, Long l12, Boolean bool) {
        C16277g9 c16277g9 = new C16277g9();
        if (l11 != null) {
            c16277g9.f47724a = l11.longValue();
            c16277g9.f47725b = ((GregorianCalendar) Calendar.getInstance()).getTimeZone().getOffset(l11.longValue() * 1000) / 1000;
        }
        if (l12 != null) {
            c16277g9.f47726c = l12.longValue();
        }
        if (bool != null) {
            c16277g9.f47727d = bool.booleanValue();
        }
        return c16277g9;
    }
}
