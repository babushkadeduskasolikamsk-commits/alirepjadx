package ru.aliexpress.mobile.performance;

import android.content.Context;
import com.aliexpress.aer.core.network.shared.environment.data.Environment;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19769x;
import p016ah.C0234b;
import p364kf.C17759a;

/* renamed from: ru.aliexpress.mobile.performance.z */
/* loaded from: classes3.dex */
public final class C21021z implements InterfaceC20989d0 {

    /* renamed from: b */
    public static final a f62349b = new a(null);

    /* renamed from: a */
    public final Lazy f62350a = LazyKt.lazy(new Function0() { // from class: ru.aliexpress.mobile.performance.y
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C21021z.m67332c();
        }
    });

    /* renamed from: ru.aliexpress.mobile.performance.z$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: ru.aliexpress.mobile.performance.z$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62351a;

        static {
            int[] iArr = new int[Environment.values().length];
            try {
                iArr[Environment.PROD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Environment.DEV.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Environment.STG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f62351a = iArr;
        }
    }

    /* renamed from: c */
    public static final C19769x m67332c() {
        return new C19769x.a().m63630d();
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC20989d0
    /* renamed from: a */
    public String mo67297a() {
        int i11 = b.f62351a[C0234b.f584a.m769b().ordinal()];
        if (i11 == 1) {
            return null;
        }
        if (i11 == 2 || i11 == 3) {
            return "https://mobile-performance-develop.dev.aliexpress.ru";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC20989d0
    public Context getContext() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        return contextM30717b;
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC20989d0
    public C19769x getOkHttpClient() {
        return (C19769x) this.f62350a.getValue();
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC20989d0
    public boolean isEnabled() {
        return C17759a.m57874z();
    }
}
