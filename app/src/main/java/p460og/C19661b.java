package p460og;

import android.content.Context;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import pg.C20183b;
import pg.C20184c;
import pg.InterfaceC20182a;

/* renamed from: og.b */
/* loaded from: classes.dex */
public final class C19661b {

    /* renamed from: a */
    public static final C19661b f57648a = new C19661b();

    /* renamed from: b */
    public static final Lazy f57649b = LazyKt.lazy(new Function0() { // from class: og.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C19661b.m62783c();
        }
    });

    /* renamed from: c */
    public static final C20184c m62783c() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        return new C20184c(new C20183b(contextM30717b));
    }

    /* renamed from: b */
    public final InterfaceC20182a m62784b() {
        return (InterfaceC20182a) f57649b.getValue();
    }

    /* renamed from: d */
    public final InterfaceC20182a m62785d() {
        return m62784b();
    }
}
