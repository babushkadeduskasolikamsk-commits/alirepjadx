package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.impl.fl */
/* loaded from: classes6.dex */
public final class C16264fl {

    /* renamed from: a */
    public final HashSet f47684a;

    /* renamed from: b */
    public final HashMap f47685b;

    /* renamed from: c */
    public final C16189cl f47686c;

    /* renamed from: d */
    public List f47687d;

    /* renamed from: e */
    public HashMap f47688e;

    /* renamed from: f */
    public long f47689f;

    /* renamed from: g */
    public boolean f47690g;

    /* renamed from: h */
    public long f47691h;

    /* renamed from: i */
    public final C16557re f47692i;

    /* renamed from: j */
    public final C15709J f47693j;

    /* renamed from: k */
    public final C16172c4 f47694k;

    /* renamed from: l */
    public final C16724y6 f47695l;

    /* renamed from: m */
    public final C15815N9 f47696m;

    /* renamed from: n */
    public final C15791M9 f47697n;

    /* renamed from: o */
    public final C16491on f47698o;

    public C16264fl(Context context, C16557re c16557re) {
        this(c16557re, new C15709J(), new C16172c4(), C16647v4.m55487h().m55488a(context), new C16724y6(), new C15815N9(), new C15791M9(), new C16491on());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean m54823a(java.util.List r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            java.util.Set r0 = io.appmetrica.analytics.impl.AbstractC16414ll.f48113a     // Catch: java.lang.Throwable -> L27
            java.util.Set r0 = kotlin.collections.CollectionsKt.intersect(r9, r0)     // Catch: java.lang.Throwable -> L27
            boolean r0 = r8.m54822a(r0)     // Catch: java.lang.Throwable -> L27
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L27
        Lf:
            boolean r1 = r9.hasNext()     // Catch: java.lang.Throwable -> L27
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L29
            java.lang.Object r1 = r9.next()     // Catch: java.lang.Throwable -> L27
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L27
            java.util.HashSet r4 = r8.f47684a     // Catch: java.lang.Throwable -> L27
            boolean r1 = r4.contains(r1)     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto Lf
            r9 = 1
            goto L2a
        L27:
            r9 = move-exception
            goto L46
        L29:
            r9 = 0
        L2a:
            long r4 = r8.f47691h     // Catch: java.lang.Throwable -> L27
            io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider r1 = io.appmetrica.analytics.impl.AbstractC16414ll.f48114b     // Catch: java.lang.Throwable -> L27
            long r6 = r1.currentTimeSeconds()     // Catch: java.lang.Throwable -> L27
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 <= 0) goto L38
            r1 = 1
            goto L39
        L38:
            r1 = 0
        L39:
            if (r0 == 0) goto L43
            if (r9 != 0) goto L43
            if (r1 != 0) goto L43
            boolean r9 = r8.f47690g     // Catch: java.lang.Throwable -> L27
            if (r9 == 0) goto L44
        L43:
            r2 = 1
        L44:
            monitor-exit(r8)
            return r2
        L46:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L27
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16264fl.m54823a(java.util.List):boolean");
    }

    /* renamed from: b */
    public final void m54824b(IdentifiersResult identifiersResult) {
        if (m54818a(identifiersResult)) {
            return;
        }
        this.f47685b.put("appmetrica_clids", identifiersResult);
    }

    /* renamed from: c */
    public final void m54827c(IdentifiersResult identifiersResult) {
        if (identifiersResult != null) {
            C16491on c16491on = this.f47698o;
            String str = identifiersResult.f48947id;
            c16491on.getClass();
            if (C16491on.m55212a(str)) {
                this.f47685b.put(StartupParamsCallback.APPMETRICA_UUID, identifiersResult);
            }
        }
    }

    /* renamed from: b */
    public final synchronized boolean m54825b() {
        return m54823a(Arrays.asList("appmetrica_clids", StartupParamsCallback.APPMETRICA_DEVICE_ID_HASH, StartupParamsCallback.APPMETRICA_DEVICE_ID, "appmetrica_get_ad_url", "appmetrica_report_ad_url", StartupParamsCallback.APPMETRICA_UUID));
    }

    /* renamed from: c */
    public final void m54826c() {
        C15863P9 c15863p9;
        C16557re c16557reM55325d = this.f47692i.m55341i((IdentifiersResult) this.f47685b.get(StartupParamsCallback.APPMETRICA_UUID)).m55329e((IdentifiersResult) this.f47685b.get(StartupParamsCallback.APPMETRICA_DEVICE_ID)).m55326d((IdentifiersResult) this.f47685b.get(StartupParamsCallback.APPMETRICA_DEVICE_ID_HASH)).m55315a((IdentifiersResult) this.f47685b.get("appmetrica_get_ad_url")).m55321b((IdentifiersResult) this.f47685b.get("appmetrica_report_ad_url")).m55328e(this.f47689f).m55338h((IdentifiersResult) this.f47685b.get("appmetrica_clids")).m55336g(AbstractC15899Ql.m54160a((Map) this.f47688e)).m55332f((IdentifiersResult) this.f47685b.get("appmetrica_google_adv_id")).m55335g((IdentifiersResult) this.f47685b.get("appmetrica_huawei_oaid")).m55344j((IdentifiersResult) this.f47685b.get("appmetrica_yandex_adv_id")).m55322b(this.f47690g).m55324c(this.f47695l.f48889d).m55325d(this.f47691h);
        C15815N9 c15815n9 = this.f47696m;
        synchronized (c15815n9) {
            c15863p9 = c15815n9.f46582b;
        }
        c16557reM55325d.m55314a(c15863p9).m55441b();
    }

    public C16264fl(C16557re c16557re, C15709J c15709j, C16172c4 c16172c4, C16081Yc c16081Yc, C16724y6 c16724y6, C15815N9 c15815n9, C15791M9 c15791m9, C16491on c16491on) {
        HashSet hashSet = new HashSet();
        this.f47684a = hashSet;
        this.f47685b = new HashMap();
        this.f47686c = new C16189cl();
        hashSet.add("appmetrica_google_adv_id");
        hashSet.add("appmetrica_huawei_oaid");
        hashSet.add("appmetrica_yandex_adv_id");
        this.f47692i = c16557re;
        this.f47693j = c15709j;
        this.f47694k = c16172c4;
        this.f47695l = c16724y6;
        this.f47696m = c15815n9;
        this.f47697n = c15791m9;
        this.f47698o = c16491on;
        m54827c(c16081Yc.m54496a());
        m54820a(StartupParamsCallback.APPMETRICA_DEVICE_ID, c16557re.m55342i());
        m54820a(StartupParamsCallback.APPMETRICA_DEVICE_ID_HASH, c16557re.m55340h());
        m54820a("appmetrica_get_ad_url", c16557re.m55327d());
        m54820a("appmetrica_report_ad_url", c16557re.m55330e());
        m54824b(c16557re.m55348n());
        m54820a("appmetrica_google_adv_id", c16557re.m55345k());
        m54820a("appmetrica_huawei_oaid", c16557re.m55346l());
        m54820a("appmetrica_yandex_adv_id", c16557re.m55351q());
        c16724y6.m55578a(c16557re.m55337g());
        c15815n9.m54076a(c16557re.m55343j());
        this.f47687d = c16557re.m55334f();
        String strM55333f = c16557re.m55333f((String) null);
        this.f47688e = strM55333f != null ? AbstractC15899Ql.m54161a(strM55333f) : null;
        this.f47690g = c16557re.m55319a(true);
        this.f47689f = c16557re.m55320b(0L);
        this.f47691h = c16557re.m55347m();
        m54826c();
    }

    /* renamed from: a */
    public final boolean m54821a() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.f47685b.get("appmetrica_clids");
        if (!m54818a(identifiersResult) && identifiersResult.f48947id.isEmpty()) {
            return AbstractC16391kn.m55075a((Map) this.f47688e);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m54819a(io.appmetrica.analytics.impl.C16497p4 r4) {
        /*
            r3 = this;
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r4.f48321a
            java.util.HashMap r1 = r3.f47685b
            java.lang.String r2 = "appmetrica_uuid"
            java.lang.Object r1 = r1.get(r2)
            io.appmetrica.analytics.internal.IdentifiersResult r1 = (io.appmetrica.analytics.internal.IdentifiersResult) r1
            if (r1 == 0) goto L1c
            io.appmetrica.analytics.impl.on r2 = r3.f47698o
            java.lang.String r1 = r1.f48947id
            r2.getClass()
            boolean r1 = io.appmetrica.analytics.impl.C16491on.m55212a(r1)
            if (r1 == 0) goto L1c
            goto L1f
        L1c:
            r3.m54827c(r0)
        L1f:
            java.lang.String r0 = "appmetrica_device_id"
            io.appmetrica.analytics.internal.IdentifiersResult r1 = r4.f48322b
            r3.m54820a(r0, r1)
            java.lang.String r0 = "appmetrica_device_id_hash"
            io.appmetrica.analytics.internal.IdentifiersResult r1 = r4.f48323c
            r3.m54820a(r0, r1)
            java.util.HashMap r0 = r3.f47685b
            java.lang.String r1 = "appmetrica_google_adv_id"
            io.appmetrica.analytics.internal.IdentifiersResult r2 = r4.f48328h
            r0.put(r1, r2)
            java.util.HashMap r0 = r3.f47685b
            java.lang.String r1 = "appmetrica_huawei_oaid"
            io.appmetrica.analytics.internal.IdentifiersResult r2 = r4.f48329i
            r0.put(r1, r2)
            java.util.HashMap r0 = r3.f47685b
            java.lang.String r1 = "appmetrica_yandex_adv_id"
            io.appmetrica.analytics.internal.IdentifiersResult r2 = r4.f48330j
            r0.put(r1, r2)
            io.appmetrica.analytics.impl.y6 r0 = r3.f47695l
            io.appmetrica.analytics.internal.IdentifiersResult r1 = r4.f48331k
            r0.m55578a(r1)
            io.appmetrica.analytics.impl.N9 r0 = r3.f47696m
            io.appmetrica.analytics.impl.P9 r1 = r4.f48334n
            monitor-enter(r0)
            r0.f46582b = r1     // Catch: java.lang.Throwable -> Lad
            monitor-exit(r0)
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r4.f48325e
            boolean r1 = m54818a(r0)
            if (r1 != 0) goto L66
            java.util.HashMap r1 = r3.f47685b
            java.lang.String r2 = "appmetrica_get_ad_url"
            r1.put(r2, r0)
        L66:
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r4.f48324d
            boolean r1 = m54818a(r0)
            if (r1 != 0) goto L75
            java.util.HashMap r1 = r3.f47685b
            java.lang.String r2 = "appmetrica_report_ad_url"
            r1.put(r2, r0)
        L75:
            long r0 = r4.f48332l
            r3.f47689f = r0
            io.appmetrica.analytics.impl.c4 r0 = r3.f47694k
            java.util.HashMap r1 = r3.f47688e
            io.appmetrica.analytics.internal.IdentifiersResult r2 = r4.f48327g
            java.lang.String r2 = r2.f48947id
            java.util.HashMap r2 = io.appmetrica.analytics.impl.AbstractC16055Xa.m54433a(r2)
            r0.getClass()
            boolean r0 = io.appmetrica.analytics.impl.AbstractC16391kn.m55075a(r1)
            if (r0 == 0) goto L93
            boolean r0 = io.appmetrica.analytics.impl.AbstractC16391kn.m55075a(r2)
            goto L97
        L93:
            boolean r0 = r1.equals(r2)
        L97:
            if (r0 == 0) goto La5
            java.util.HashMap r0 = r3.f47685b
            java.lang.String r1 = "appmetrica_clids"
            io.appmetrica.analytics.internal.IdentifiersResult r2 = r4.f48326f
            r0.put(r1, r2)
            r0 = 0
            r3.f47690g = r0
        La5:
            long r0 = r4.f48333m
            r3.f47691h = r0
            r3.m54826c()
            return
        Lad:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16264fl.m54819a(io.appmetrica.analytics.impl.p4):void");
    }

    /* renamed from: a */
    public static boolean m54818a(IdentifiersResult identifiersResult) {
        return identifiersResult == null || identifiersResult.f48947id == null;
    }

    /* renamed from: a */
    public final void m54820a(String str, IdentifiersResult identifiersResult) {
        if (identifiersResult == null || TextUtils.isEmpty(identifiersResult.f48947id)) {
            return;
        }
        this.f47685b.put(str, identifiersResult);
    }

    /* renamed from: a */
    public final synchronized boolean m54822a(Collection collection) {
        Boolean bool;
        String str;
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                IdentifiersResult identifiersResult = (IdentifiersResult) this.f47685b.get(str2);
                if (identifiersResult == null) {
                    identifiersResult = (IdentifiersResult) this.f47695l.f48888c.get(str2);
                }
                if (identifiersResult == null) {
                    C15863P9 c15863p9 = this.f47696m.f46582b;
                    if (!Intrinsics.areEqual(str2, "appmetrica_lib_ssl_enabled") || (bool = c15863p9.f46659a) == null) {
                        identifiersResult = null;
                    } else {
                        boolean zBooleanValue = bool.booleanValue();
                        IdentifierStatus identifierStatus = c15863p9.f46660b;
                        String str3 = c15863p9.f46661c;
                        if (zBooleanValue) {
                            str = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
                        } else if (!zBooleanValue) {
                            str = "false";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        identifiersResult = new IdentifiersResult(str, identifierStatus, str3);
                    }
                }
                if ("appmetrica_clids".equals(str2)) {
                    if (this.f47690g || m54818a(identifiersResult) || (identifiersResult.f48947id.isEmpty() && !AbstractC16391kn.m55075a((Map) this.f47688e))) {
                        return false;
                    }
                } else if ("appmetrica_lib_ssl_enabled".equals(str2)) {
                    if (identifiersResult == null) {
                        return false;
                    }
                } else if (identifiersResult == null || TextUtils.isEmpty(identifiersResult.f48947id)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
