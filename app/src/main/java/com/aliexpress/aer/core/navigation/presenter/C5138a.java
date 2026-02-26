package com.aliexpress.aer.core.navigation.presenter;

import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.navigation.presenter.a */
/* loaded from: classes4.dex */
public final class C5138a {

    /* renamed from: a */
    public final Class f17907a;

    /* renamed from: b */
    public final Bundle f17908b;

    public C5138a(Class activityClass, Bundle activityData) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        Intrinsics.checkNotNullParameter(activityData, "activityData");
        this.f17907a = activityClass;
        this.f17908b = activityData;
    }

    /* renamed from: a */
    public final Class m20987a() {
        return this.f17907a;
    }

    /* renamed from: b */
    public final Bundle m20988b() {
        return this.f17908b;
    }

    public /* synthetic */ C5138a(Class cls, Bundle bundle, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? C5144g.f17914a.m21019g() : cls, (i11 & 2) != 0 ? new Bundle() : bundle);
    }
}
