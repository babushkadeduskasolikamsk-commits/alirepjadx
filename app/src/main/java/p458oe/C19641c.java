package p458oe;

import com.adjust.sdk.AdjustEvent;
import com.aliexpress.aer.core.analytics.aer.event.adjust.AdjustThirdPartyEvent;
import com.aliexpress.aer.install.source.service.InstallSource;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: oe.c */
/* loaded from: classes.dex */
public final class C19641c {

    /* renamed from: a */
    public static final C19641c f57601a = new C19641c();

    /* renamed from: oe.c$a */
    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f57602a;

        static {
            int[] iArr = new int[InstallSource.values().length];
            try {
                iArr[InstallSource.HUAWEI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f57602a = iArr;
        }
    }

    /* renamed from: a */
    public final AdjustEvent m62726a(Map parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Object obj = parameters.get("adjust_event_tokens");
        AdjustEvent adjustEvent = new AdjustEvent(m62728c(obj instanceof Map ? (Map) obj : null));
        Object obj2 = parameters.get("revenue");
        Double doubleOrNull = obj2 instanceof String ? StringsKt.toDoubleOrNull((String) obj2) : obj2 instanceof Double ? (Double) obj2 : null;
        Object obj3 = parameters.get("currency");
        String str = obj3 instanceof String ? (String) obj3 : null;
        if (doubleOrNull != null && str != null) {
            adjustEvent.setRevenue(doubleOrNull.doubleValue(), str);
        }
        Object obj4 = parameters.get("order_id");
        String str2 = obj4 instanceof String ? (String) obj4 : null;
        if (str2 != null) {
            adjustEvent.setOrderId(str2);
        }
        AbstractC19642d.m62731a(adjustEvent, f57601a.m62727b(parameters));
        return adjustEvent;
    }

    /* renamed from: b */
    public final Map m62727b(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = map.get("adjust_params");
        Map map2 = obj instanceof Map ? (Map) obj : null;
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                linkedHashMap.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m62728c(java.util.Map r4) {
        /*
            r3 = this;
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L21
            oe.b r1 = p458oe.C19640b.f57596a     // Catch: java.lang.Throwable -> L21
            com.aliexpress.aer.install.source.service.InstallSource r1 = r1.m62723a()     // Catch: java.lang.Throwable -> L21
            if (r1 != 0) goto Ld
            r1 = -1
            goto L15
        Ld:
            int[] r2 = p458oe.C19641c.a.f57602a     // Catch: java.lang.Throwable -> L21
            int r1 = r1.ordinal()     // Catch: java.lang.Throwable -> L21
            r1 = r2[r1]     // Catch: java.lang.Throwable -> L21
        L15:
            r2 = 1
            if (r1 != r2) goto L25
            if (r4 == 0) goto L23
            java.lang.String r1 = "huawei"
            java.lang.Object r4 = r4.get(r1)     // Catch: java.lang.Throwable -> L21
            goto L2d
        L21:
            r4 = move-exception
            goto L32
        L23:
            r4 = r0
            goto L2d
        L25:
            if (r4 == 0) goto L23
            java.lang.String r1 = "android"
            java.lang.Object r4 = r4.get(r1)     // Catch: java.lang.Throwable -> L21
        L2d:
            java.lang.Object r4 = kotlin.Result.m74317constructorimpl(r4)     // Catch: java.lang.Throwable -> L21
            goto L3c
        L32:
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m74317constructorimpl(r4)
        L3c:
            boolean r1 = kotlin.Result.m74323isFailureimpl(r4)
            if (r1 == 0) goto L43
            goto L44
        L43:
            r0 = r4
        L44:
            if (r0 == 0) goto L4d
            java.lang.String r4 = r0.toString()
            if (r4 == 0) goto L4d
            goto L4f
        L4d:
            java.lang.String r4 = "missing"
        L4f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p458oe.C19641c.m62728c(java.util.Map):java.lang.String");
    }

    /* renamed from: d */
    public final C19639a m62729d() {
        return new C19639a(AdjustThirdPartyEvent.OPEN_APP);
    }

    /* renamed from: e */
    public final C19639a m62730e(String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        C19639a c19639a = new C19639a(AdjustThirdPartyEvent.REGISTRATION);
        AbstractC19642d.m62731a(c19639a, MapsKt.mapOf(TuplesKt.m57998to("phone_number", phoneNumber)));
        return c19639a;
    }
}
