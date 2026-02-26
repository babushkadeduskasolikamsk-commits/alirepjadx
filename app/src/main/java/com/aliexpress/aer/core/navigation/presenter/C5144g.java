package com.aliexpress.aer.core.navigation.presenter;

import android.os.Bundle;
import com.aliexpress.aer.core.navigation.NavigationActivity;
import com.aliexpress.aer.core.navigation.presenter.impl.C5163h;
import com.aliexpress.aer.core.navigation.presenter.impl.C5165j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.navigation.presenter.g */
/* loaded from: classes.dex */
public final class C5144g {

    /* renamed from: a */
    public static final C5144g f17914a = new C5144g();

    /* renamed from: b */
    public static Function1 f17915b = new Function1() { // from class: com.aliexpress.aer.core.navigation.presenter.e
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return C5144g.m21014d((Bundle) obj);
        }
    };

    /* renamed from: c */
    public static Function1 f17916c = new Function1() { // from class: com.aliexpress.aer.core.navigation.presenter.f
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return C5144g.m21013c((Bundle) obj);
        }
    };

    /* renamed from: d */
    public static Class f17917d = NavigationActivity.class;

    /* renamed from: c */
    public static final C5163h m21013c(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        return new C5163h();
    }

    /* renamed from: d */
    public static final C5165j m21014d(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        return new C5165j();
    }

    /* renamed from: h */
    public static final void m21015h(Function1 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        f17916c = builder;
    }

    /* renamed from: i */
    public static final void m21016i(Class activityClass) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        f17917d = activityClass;
    }

    /* renamed from: e */
    public final Function1 m21017e() {
        return f17916c;
    }

    /* renamed from: f */
    public final Function1 m21018f() {
        return f17915b;
    }

    /* renamed from: g */
    public final Class m21019g() {
        return f17917d;
    }
}
