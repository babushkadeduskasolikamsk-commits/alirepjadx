package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.Set;
import kotlin.collections.SetsKt;

/* renamed from: io.appmetrica.analytics.impl.ll */
/* loaded from: classes6.dex */
public abstract class AbstractC16414ll {

    /* renamed from: a */
    public static final Set f48113a = SetsKt.setOf((Object[]) new String[]{"appmetrica_clids", StartupParamsCallback.APPMETRICA_DEVICE_ID_HASH, StartupParamsCallback.APPMETRICA_DEVICE_ID, "appmetrica_get_ad_url", "appmetrica_report_ad_url", StartupParamsCallback.APPMETRICA_UUID});

    /* renamed from: b */
    public static final SystemTimeProvider f48114b = new SystemTimeProvider();

    /* renamed from: c */
    public static final C16172c4 f48115c = new C16172c4();

    /* renamed from: a */
    public static final boolean m55094a(String str) {
        return !(str == null || str.length() == 0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0017 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m55093a(io.appmetrica.analytics.impl.C16539ql r6, java.util.Collection r7, java.util.Map r8, kotlin.jvm.functions.Function0 r9) {
        /*
            r0 = 1
            if (r7 == 0) goto Lae
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto Lb
            goto Lae
        Lb:
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L13
            goto Lae
        L13:
            java.util.Iterator r7 = r7.iterator()
        L17:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto Lae
            java.lang.Object r1 = r7.next()
            java.lang.String r1 = (java.lang.String) r1
            int r2 = r1.hashCode()
            switch(r2) {
                case -1367801046: goto L85;
                case 155670667: goto L75;
                case 299713912: goto L65;
                case 530949152: goto L4c;
                case 703740463: goto L3c;
                case 1117383061: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L8d
        L2b:
            java.lang.String r2 = "appmetrica_device_id"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L34
            goto L8d
        L34:
            java.lang.String r1 = r6.f48416a
            boolean r1 = m55094a(r1)
            goto Laa
        L3c:
            java.lang.String r2 = "appmetrica_report_ad_url"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L45
            goto L8d
        L45:
            java.lang.String r1 = r6.f48425j
            boolean r1 = m55094a(r1)
            goto Laa
        L4c:
            java.lang.String r2 = "appmetrica_clids"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L55
            goto L8d
        L55:
            io.appmetrica.analytics.impl.c4 r1 = io.appmetrica.analytics.impl.AbstractC16414ll.f48115c
            java.lang.Object r2 = r9.invoke()
            io.appmetrica.analytics.impl.Z3 r2 = (io.appmetrica.analytics.impl.C16096Z3) r2
            r1.getClass()
            boolean r1 = io.appmetrica.analytics.impl.C16172c4.m54651a(r8, r6, r2)
            goto Laa
        L65:
            java.lang.String r2 = "appmetrica_device_id_hash"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L6e
            goto L8d
        L6e:
            java.lang.String r1 = r6.f48417b
            boolean r1 = m55094a(r1)
            goto Laa
        L75:
            java.lang.String r2 = "appmetrica_get_ad_url"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7e
            goto L8d
        L7e:
            java.lang.String r1 = r6.f48424i
            boolean r1 = m55094a(r1)
            goto Laa
        L85:
            java.lang.String r2 = "appmetrica_uuid"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto La4
        L8d:
            boolean r1 = r6.f48438w
            if (r1 != 0) goto Lac
            long r1 = r6.f48430o
            io.appmetrica.analytics.impl.Nl r3 = r6.f48413A
            int r3 = r3.f46608a
            long r3 = (long) r3
            long r1 = r1 + r3
            io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider r3 = io.appmetrica.analytics.impl.AbstractC16414ll.f48114b
            long r3 = r3.currentTimeSeconds()
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 <= 0) goto L17
            goto Lac
        La4:
            java.lang.String r1 = r6.f48419d
            boolean r1 = m55094a(r1)
        Laa:
            if (r1 != 0) goto L17
        Lac:
            r6 = 0
            return r6
        Lae:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.AbstractC16414ll.m55093a(io.appmetrica.analytics.impl.ql, java.util.Collection, java.util.Map, kotlin.jvm.functions.Function0):boolean");
    }
}
