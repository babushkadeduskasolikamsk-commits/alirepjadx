package com.aliexpress.aer.webview.domain.usecase;

import android.net.Uri;
import com.google.gson.Gson;
import com.taobao.orange.OConstant;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p745xh.C22991a;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.l */
/* loaded from: classes4.dex */
public final class C7555l {

    /* renamed from: b */
    public static final a f23425b = new a(null);

    /* renamed from: c */
    public static final List f23426c = CollectionsKt.listOf((Object[]) new String[]{"https", OConstant.HTTP});

    /* renamed from: d */
    public static final Set f23427d = SetsKt.setOf("bank[0-9]*");

    /* renamed from: a */
    public final Lazy f23428a = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.webview.domain.usecase.k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7555l.m28611e();
        }
    });

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: e */
    public static final Set m28611e() {
        Object objM74317constructorimpl;
        String strM72855n = C22991a.f68269m.m72855n("external_deeplink_schemes");
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objM44585n = new Gson().m44585n(strM72855n, String[].class);
            Intrinsics.checkNotNullExpressionValue(objM44585n, "fromJson(...)");
            objM74317constructorimpl = Result.m74317constructorimpl(ArraysKt.toSet((Object[]) objM44585n));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        Set set = (Set) objM74317constructorimpl;
        return set == null ? f23427d : set;
    }

    /* renamed from: b */
    public final Set m28612b() {
        return (Set) this.f23428a.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m28613c(android.net.Uri r6) {
        /*
            r5 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.Set r0 = r5.m28612b()
            boolean r1 = p252h.AbstractC14982b.m52392a(r0)
            r2 = 0
            if (r1 == 0) goto L17
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L17
            return r2
        L17:
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L61
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            kotlin.Result$Companion r3 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L33
            kotlin.text.Regex r3 = new kotlin.text.Regex     // Catch: java.lang.Throwable -> L33
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L33
            java.lang.Object r1 = kotlin.Result.m74317constructorimpl(r3)     // Catch: java.lang.Throwable -> L33
            goto L3e
        L33:
            r1 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.INSTANCE
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m74317constructorimpl(r1)
        L3e:
            java.lang.Throwable r3 = kotlin.Result.m74320exceptionOrNullimpl(r1)
            r4 = 1
            if (r3 != 0) goto L5d
            kotlin.text.Regex r1 = (kotlin.text.Regex) r1
            boolean r3 = r5.m28614d(r6)
            if (r3 == 0) goto L5d
            java.lang.String r3 = r6.getScheme()
            if (r3 == 0) goto L58
            boolean r1 = r1.matches(r3)
            goto L59
        L58:
            r1 = 0
        L59:
            if (r1 == 0) goto L5d
            r1 = 1
            goto L5e
        L5d:
            r1 = 0
        L5e:
            if (r1 == 0) goto L1b
            r2 = 1
        L61:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.domain.usecase.C7555l.m28613c(android.net.Uri):boolean");
    }

    /* renamed from: d */
    public final boolean m28614d(Uri uri) {
        return !CollectionsKt.contains(f23426c, uri.getScheme());
    }
}
