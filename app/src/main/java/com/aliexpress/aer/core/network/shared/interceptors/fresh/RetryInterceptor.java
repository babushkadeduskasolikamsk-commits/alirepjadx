package com.aliexpress.aer.core.network.shared.interceptors.fresh;

import android.util.Log;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;
import com.aliexpress.aer.core.network.shared.util.NetworkRequestError;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19766u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p270hh.C15126a;
import p270hh.C15127b;
import p270hh.C15128c;
import p270hh.InterfaceC15129d;
import p270hh.InterfaceC15130e;
import p364kf.C17759a;
import s30.C21415i;

/* loaded from: classes.dex */
public final class RetryInterceptor extends AerInterceptor {

    /* renamed from: a */
    public static final RetryInterceptor f18083a = new RetryInterceptor();

    /* renamed from: b */
    public static InterfaceC15130e f18084b = InterfaceC15130e.f44777a.m52851a();

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/interceptors/fresh/RetryInterceptor$UnexpectedNetworkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class UnexpectedNetworkException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnexpectedNetworkException(@NotNull String message, @Nullable Throwable th2) {
            super(message, th2);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: h */
    public static final String m21254h(C19687a0 c19687a0) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(c19687a0.m62853G(LongCompanionObject.MAX_VALUE).m62895k());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        String str = (String) objM74317constructorimpl;
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public final long m21255a(RetryPolicy retryPolicy, int i11) {
        return i11 < 0 ? retryPolicy.getMinDelay() : RangesKt.coerceAtMost(retryPolicy.getMinDelay() * ((int) Math.pow(retryPolicy.getDelayRaiseFactor(), i11 - 1)), retryPolicy.getMaxDelay());
    }

    /* renamed from: b */
    public final boolean m21256b(C19770y c19770y) {
        String strM63658d = c19770y.m63658d("skipRetry");
        if (strM63658d != null) {
            return Intrinsics.areEqual(StringsKt.toBooleanStrictOrNull(strM63658d), Boolean.TRUE);
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m21257c(C19687a0 c19687a0, RetryPolicy retryPolicy) {
        return retryPolicy.getIgnoredHttpCodes().contains(Integer.valueOf(c19687a0.m62863g()));
    }

    /* renamed from: d */
    public final boolean m21258d(C19687a0 c19687a0, RetryPolicy retryPolicy) {
        return !m21257c(c19687a0, retryPolicy);
    }

    /* renamed from: e */
    public final boolean m21259e(C19687a0 c19687a0) {
        int iM62863g = c19687a0.m62863g();
        return 200 <= iM62863g && iM62863g < 400;
    }

    /* renamed from: f */
    public final void m21260f(String str, Throwable th2) {
        Log.e("RetryInterceptor", str, th2);
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new UnexpectedNetworkException(str, th2), null, 2, null);
    }

    /* renamed from: g */
    public final void m21261g(InterfaceC19693e interfaceC19693e, Object obj) {
        int iM62863g;
        if (interfaceC19693e.mo62954t()) {
            return;
        }
        if (Result.m74323isFailureimpl(obj)) {
            obj = null;
        }
        C19687a0 c19687a0 = (C19687a0) obj;
        if (c19687a0 != null && 400 <= (iM62863g = c19687a0.m62863g()) && iM62863g < 501) {
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, new NetworkRequestError(interfaceC19693e.mo62953b(), MapsKt.toMap(c19687a0.m62868n()), c19687a0.m62863g(), NetworkRequestError.Case.CODE_400_TO_500, m21254h(c19687a0)), null, 2, null);
        }
    }

    /* renamed from: i */
    public final void m21262i(InterfaceC19693e interfaceC19693e, Object obj) {
        if (interfaceC19693e.mo62954t() || !Result.m74323isFailureimpl(obj)) {
            return;
        }
        m21260f("Exception during call to " + interfaceC19693e.mo62953b().m63666l(), Result.m74320exceptionOrNullimpl(obj));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.C19687a0 intercept(okhttp3.InterfaceC19766u.a r5) throws java.lang.InterruptedException {
        /*
            r4 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            okhttp3.y r0 = r5.mo57731b()
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L14
            okhttp3.a0 r1 = r5.mo57730a(r0)     // Catch: java.lang.Throwable -> L14
            java.lang.Object r1 = kotlin.Result.m74317constructorimpl(r1)     // Catch: java.lang.Throwable -> L14
            goto L1f
        L14:
            r1 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m74317constructorimpl(r1)
        L1f:
            okhttp3.e r2 = r5.call()
            r4.m21262i(r2, r1)
            okhttp3.e r2 = r5.call()
            r4.m21261g(r2, r1)
            java.lang.Class<com.aliexpress.aer.core.network.model.request.parts.RetryPolicy> r2 = com.aliexpress.aer.core.network.model.request.parts.RetryPolicy.class
            java.lang.Object r2 = r0.m63665k(r2)
            com.aliexpress.aer.core.network.model.request.parts.RetryPolicy r2 = (com.aliexpress.aer.core.network.model.request.parts.RetryPolicy) r2
            if (r2 != 0) goto L3d
            com.aliexpress.aer.core.network.model.request.parts.RetryPolicy$Companion r2 = com.aliexpress.aer.core.network.model.request.parts.RetryPolicy.INSTANCE
            com.aliexpress.aer.core.network.model.request.parts.RetryPolicy r2 = r2.getDefault()
        L3d:
            boolean r3 = kotlin.Result.m74324isSuccessimpl(r1)
            if (r3 == 0) goto L51
            kotlin.ResultKt.throwOnFailure(r1)
            r3 = r1
            okhttp3.a0 r3 = (okhttp3.C19687a0) r3
            boolean r3 = r4.m21257c(r3, r2)
            if (r3 == 0) goto L51
            r3 = 1
            goto L52
        L51:
            r3 = 0
        L52:
            boolean r0 = r4.m21256b(r0)
            if (r0 != 0) goto L6b
            int r0 = r2.getCount()
            if (r0 <= 0) goto L6b
            if (r3 == 0) goto L61
            goto L6b
        L61:
            java.lang.Object r5 = r4.m21264k(r1, r2, r5)
            kotlin.ResultKt.throwOnFailure(r5)
            okhttp3.a0 r5 = (okhttp3.C19687a0) r5
            return r5
        L6b:
            hh.e r5 = com.aliexpress.aer.core.network.shared.interceptors.fresh.RetryInterceptor.f18084b
            hh.d$b r0 = p270hh.InterfaceC15129d.b.f44776a
            r5.mo52850a(r0)
            kotlin.ResultKt.throwOnFailure(r1)
            okhttp3.a0 r1 = (okhttp3.C19687a0) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.network.shared.interceptors.fresh.RetryInterceptor.intercept(okhttp3.u$a):okhttp3.a0");
    }

    /* renamed from: j */
    public final void m21263j(int i11, Object obj, RetryPolicy retryPolicy) {
        C19687a0 c19687a0 = (C19687a0) (Result.m74323isFailureimpl(obj) ? null : obj);
        if (c19687a0 != null && m21259e(c19687a0)) {
            f18084b.mo52850a(C15128c.f44773a);
            return;
        }
        if (i11 == retryPolicy.getCount()) {
            f18084b.mo52850a(C15126a.f44771a);
            return;
        }
        if (Result.m74323isFailureimpl(obj)) {
            obj = null;
        }
        C19687a0 c19687a02 = (C19687a0) obj;
        if (c19687a02 == null || !m21257c(c19687a02, retryPolicy)) {
            return;
        }
        f18084b.mo52850a(C15127b.f44772a);
    }

    /* renamed from: k */
    public final Object m21264k(Object obj, RetryPolicy retryPolicy, InterfaceC19766u.a aVar) throws InterruptedException {
        int i11 = 0;
        while (m21265l(obj, retryPolicy, i11)) {
            i11++;
            long jM21255a = m21255a(retryPolicy, i11);
            f18084b.mo52850a(new InterfaceC15129d.a(i11, jM21255a));
            Thread.sleep(jM21255a);
            if (Result.m74323isFailureimpl(obj)) {
                obj = null;
            }
            C19687a0 c19687a0 = (C19687a0) obj;
            if (c19687a0 != null) {
                c19687a0.close();
            }
            try {
                obj = Result.m74317constructorimpl(aVar.mo57730a(aVar.mo57731b()));
            } catch (Throwable th2) {
                Result.Companion companion = Result.INSTANCE;
                obj = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            m21262i(aVar.call(), obj);
        }
        m21263j(i11, obj, retryPolicy);
        return obj;
    }

    /* renamed from: l */
    public final boolean m21265l(Object obj, RetryPolicy retryPolicy, int i11) {
        C19687a0 c19687a0 = (C19687a0) (Result.m74323isFailureimpl(obj) ? null : obj);
        return (i11 < retryPolicy.getCount()) && (((c19687a0 != null && !m21259e(c19687a0)) && (c19687a0 != null && m21258d(c19687a0, retryPolicy))) || (Result.m74323isFailureimpl(obj) && C17759a.m57834b0()));
    }
}
