package com.aliexpress.aer.core.network.shared.interceptors.old.retry;

import android.util.Log;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19766u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p270hh.InterfaceC15130e;
import p364kf.C17759a;
import s30.C21415i;

/* loaded from: classes.dex */
public final class RetryInterceptor implements InterfaceC19766u {

    /* renamed from: b */
    public static final C5224a f18112b = new C5224a(null);

    /* renamed from: a */
    public final InterfaceC15130e f18113a;

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/interceptors/old/retry/RetryInterceptor$UnexpectedNetworkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class UnexpectedNetworkException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnexpectedNetworkException(@NotNull String message, @Nullable Throwable th2) {
            super(message, th2);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.old.retry.RetryInterceptor$a */
    public static final class C5224a {
        public /* synthetic */ C5224a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5224a() {
        }
    }

    public RetryInterceptor(InterfaceC15130e eventsConsumer) {
        Intrinsics.checkNotNullParameter(eventsConsumer, "eventsConsumer");
        this.f18113a = eventsConsumer;
    }

    /* renamed from: b */
    private final boolean m21318b(C19770y c19770y) {
        String strM63658d = c19770y.m63658d("skipRetry");
        if (strM63658d != null) {
            return Intrinsics.areEqual(StringsKt.toBooleanStrictOrNull(strM63658d), Boolean.TRUE);
        }
        return false;
    }

    /* renamed from: e */
    private final boolean m21319e(C19687a0 c19687a0) {
        int iM62863g = c19687a0.m62863g();
        return 200 <= iM62863g && iM62863g < 400;
    }

    /* renamed from: f */
    private final void m21320f(String str, Throwable th2) {
        Log.e("RetryInterceptor", str, th2);
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new UnexpectedNetworkException(str, th2), null, 2, null);
    }

    /* renamed from: a */
    public final long m21321a(C5225a c5225a, int i11) {
        return i11 < 0 ? c5225a.m21331f() : RangesKt.coerceAtMost(c5225a.m21331f() * ((int) Math.pow(c5225a.m21328c(), i11 - 1)), c5225a.m21330e());
    }

    /* renamed from: c */
    public final boolean m21322c(C19687a0 c19687a0, C5225a c5225a) {
        return c5225a.m21329d().contains(Integer.valueOf(c19687a0.m62863g()));
    }

    /* renamed from: d */
    public final boolean m21323d(C19687a0 c19687a0, C5225a c5225a) {
        return !m21322c(c19687a0, c5225a);
    }

    /* renamed from: g */
    public final void m21324g(InterfaceC19693e interfaceC19693e, Object obj) {
        if (interfaceC19693e.mo62954t() || !Result.m74323isFailureimpl(obj)) {
            return;
        }
        m21320f("Exception during call to " + interfaceC19693e.mo62953b().m63666l(), Result.m74320exceptionOrNullimpl(obj));
    }

    /* renamed from: h */
    public final boolean m21325h(Object obj, C5225a c5225a, int i11) {
        C19687a0 c19687a0 = (C19687a0) (Result.m74323isFailureimpl(obj) ? null : obj);
        return (i11 < c5225a.m21327b()) && (((c19687a0 != null && !m21319e(c19687a0)) && (c19687a0 != null && m21323d(c19687a0, c5225a))) || (Result.m74323isFailureimpl(obj) && C17759a.m57834b0()));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    @Override // okhttp3.InterfaceC19766u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.C19687a0 intercept(okhttp3.InterfaceC19766u.a r10) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.network.shared.interceptors.old.retry.RetryInterceptor.intercept(okhttp3.u$a):okhttp3.a0");
    }

    public /* synthetic */ RetryInterceptor(InterfaceC15130e interfaceC15130e, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? InterfaceC15130e.f44777a.m52851a() : interfaceC15130e);
    }
}
