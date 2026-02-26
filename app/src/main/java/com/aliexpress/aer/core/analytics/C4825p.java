package com.aliexpress.aer.core.analytics;

import android.content.Context;
import com.alibaba.aliexpress.masonry.track.AbstractC4087f;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.login.user.data.C7039f;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.p117my.tracker.MyTracker;
import com.p129ut.device.UTDevice;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p516qe.C20464a;
import p645ue.AbstractC22211b;

/* renamed from: com.aliexpress.aer.core.analytics.p */
/* loaded from: classes.dex */
public final class C4825p {

    /* renamed from: a */
    public static final C4825p f17293a = new C4825p();

    /* renamed from: e */
    public static /* synthetic */ String m20146e(C4825p c4825p, String str, String str2, String str3, Map map, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "";
        }
        if ((i11 & 4) != 0) {
            str3 = "";
        }
        return c4825p.m20152d(str, str2, str3, map);
    }

    /* renamed from: g */
    public static /* synthetic */ String m20147g(C4825p c4825p, String str, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "19999";
        }
        return c4825p.m20153f(str, map);
    }

    /* renamed from: r */
    public static /* synthetic */ String m20148r(C4825p c4825p, Map map, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "0";
        }
        if ((i11 & 4) != 0) {
            str2 = "0";
        }
        return c4825p.m20163q(map, str, str2);
    }

    /* renamed from: a */
    public final String m20149a() {
        return C20464a.f60187a.m65449a();
    }

    /* renamed from: b */
    public final String m20150b() {
        return TrackUtil.advertId;
    }

    /* renamed from: c */
    public final String m20151c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UTDevice.getUtdid(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0 A[EDGE_INSN: B:55:0x00a0->B:43:0x00a0 BREAK  A[LOOP:0: B:34:0x0087->B:59:0x0087], SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m20152d(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.util.Map r14) {
        /*
            r10 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "suffix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "eventNameAttributes"
            java.lang.Object r1 = r14.get(r0)
            boolean r2 = r1 instanceof java.lang.String
            r3 = 0
            if (r2 == 0) goto L22
            java.lang.String r1 = (java.lang.String) r1
            goto L23
        L22:
            r1 = r3
        L23:
            java.lang.String r2 = "withoutSuffix"
            java.lang.String r4 = "withoutPrefix"
            r5 = 1
            if (r1 == 0) goto L39
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            r14 = r14 ^ r5
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r5 = r5 ^ r0
            r9 = r5
            r5 = r14
            r14 = r9
            goto La4
        L39:
            java.lang.Object r14 = r14.get(r0)
            boolean r0 = r14 instanceof java.util.List
            if (r0 == 0) goto L44
            java.util.List r14 = (java.util.List) r14
            goto L45
        L44:
            r14 = r3
        L45:
            if (r14 == 0) goto La3
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            boolean r0 = r14 instanceof java.util.Collection
            r1 = 2
            r6 = 0
            if (r0 == 0) goto L5a
            r7 = r14
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L5a
        L58:
            r4 = 1
            goto L77
        L5a:
            java.util.Iterator r7 = r14.iterator()
        L5e:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L58
            java.lang.Object r8 = r7.next()
            if (r8 == 0) goto L5e
            java.lang.String r8 = r8.toString()
            if (r8 == 0) goto L5e
            boolean r8 = kotlin.text.StringsKt.contains$default(r8, r4, r6, r1, r3)
            if (r8 != r5) goto L5e
            r4 = 0
        L77:
            if (r0 == 0) goto L83
            r0 = r14
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L83
            goto La0
        L83:
            java.util.Iterator r14 = r14.iterator()
        L87:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r0 = r14.next()
            if (r0 == 0) goto L87
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L87
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r2, r6, r1, r3)
            if (r0 != r5) goto L87
            r5 = 0
        La0:
            r14 = r5
            r5 = r4
            goto La4
        La3:
            r14 = 1
        La4:
            java.lang.String r0 = "_"
            if (r5 == 0) goto Lc0
            boolean r1 = kotlin.text.StringsKt.isBlank(r12)
            if (r1 != 0) goto Lc0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r12)
            r1.append(r0)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
        Lc0:
            if (r14 == 0) goto Lda
            boolean r12 = kotlin.text.StringsKt.isBlank(r13)
            if (r12 != 0) goto Lda
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r11)
            r12.append(r0)
            r12.append(r13)
            java.lang.String r11 = r12.toString()
        Lda:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.C4825p.m20152d(java.lang.String, java.lang.String, java.lang.String, java.util.Map):java.lang.String");
    }

    /* renamed from: f */
    public final String m20153f(String type, Map params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        String strM70843b = AbstractC22211b.m70843b(params, "eventType");
        return strM70843b == null ? type : strM70843b;
    }

    /* renamed from: h */
    public final String m20154h() {
        return TrackUtil.externalUrl;
    }

    /* renamed from: i */
    public final String m20155i() {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(String.valueOf(C7039f.f22165a.m26850i().memberSeq));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        return (String) objM74317constructorimpl;
    }

    /* renamed from: j */
    public final String m20156j(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String instanceId = MyTracker.getInstanceId(context);
        Intrinsics.checkNotNullExpressionValue(instanceId, "getInstanceId(...)");
        return instanceId;
    }

    /* renamed from: k */
    public final String m20157k(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return AbstractC22211b.m70843b(params, "spmC");
    }

    /* renamed from: l */
    public final String m20158l() {
        String str = (String) AbstractC4087f.m17174b(TrackUtil.sPageIdStack);
        return str == null ? "Unknown" : str;
    }

    /* renamed from: m */
    public final String m20159m(Map params) {
        String strRemovePrefix;
        Intrinsics.checkNotNullParameter(params, "params");
        String strM70843b = AbstractC22211b.m70843b(params, DictionaryKeys.V2_PAGENAME);
        if (strM70843b != null && (strRemovePrefix = StringsKt.removePrefix(strM70843b, (CharSequence) "Page_")) != null) {
            return strRemovePrefix;
        }
        String str = (String) C4778i.f17180a.m19973a().get(DictionaryKeys.V2_PAGENAME);
        if (str != null) {
            return str;
        }
        String str2 = TrackUtil.curPage;
        return str2 == null ? "Extend" : str2;
    }

    /* renamed from: n */
    public final String m20160n(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return "Page_" + m20159m(params);
    }

    /* renamed from: o */
    public final String m20161o(String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        return TrackUtil.sReferIdMap.get(pageId);
    }

    /* renamed from: p */
    public final String m20162p() {
        return TrackUtil.shortExternalUrl;
    }

    /* renamed from: q */
    public final String m20163q(Map params, String fallbackSpmC, String fallbackSpmD) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fallbackSpmC, "fallbackSpmC");
        Intrinsics.checkNotNullParameter(fallbackSpmD, "fallbackSpmD");
        String strM20164s = m20164s(params);
        String strM20165t = m20165t(params);
        String strM70843b = AbstractC22211b.m70843b(params, "spmC");
        if (strM70843b != null) {
            fallbackSpmC = strM70843b;
        }
        String strM70843b2 = AbstractC22211b.m70843b(params, "spmD");
        if (strM70843b2 != null) {
            fallbackSpmD = strM70843b2;
        }
        return strM20164s + "." + strM20165t + "." + fallbackSpmC + "." + fallbackSpmD;
    }

    /* renamed from: s */
    public final String m20164s(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strM70843b = AbstractC22211b.m70843b(params, "spmA");
        return strM70843b == null ? "a2g2l" : strM70843b;
    }

    /* renamed from: t */
    public final String m20165t(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object objM70843b = AbstractC22211b.m70843b(params, "spmB");
        if (objM70843b == null && (objM70843b = params.get(DictionaryKeys.V2_PAGENAME)) == null && (objM70843b = (String) C4778i.f17180a.m19973a().get("spmB")) == null) {
            String str = TrackUtil.curPage;
            if (str != null) {
                Object lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                objM70843b = lowerCase;
            } else {
                objM70843b = null;
            }
            if (objM70843b == null) {
                objM70843b = "Extend";
            }
        }
        String str2 = objM70843b instanceof String ? (String) objM70843b : null;
        if (str2 != null) {
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (lowerCase2 != null) {
                return lowerCase2;
            }
        }
        String lowerCase3 = "Extend".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        return lowerCase3;
    }
}
