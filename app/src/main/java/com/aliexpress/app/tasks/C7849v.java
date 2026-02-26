package com.aliexpress.app.tasks;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.alibaba.aliexpresshd.home.p059ui.RealMainActivity;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.app.main.NewMainActivity;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import p364kf.C17759a;

/* renamed from: com.aliexpress.app.tasks.v */
/* loaded from: classes.dex */
public final class C7849v extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Context f23974c;

    public C7849v() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        int i11;
        int i12 = 2;
        if (C17759a.m57808F0()) {
            i11 = 1;
        } else {
            i11 = 2;
            i12 = 1;
        }
        ComponentName componentName = new ComponentName(this.f23974c, (Class<?>) RealMainActivity.class);
        ComponentName componentName2 = new ComponentName(this.f23974c, (Class<?>) NewMainActivity.class);
        PackageManager packageManager = this.f23974c.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        packageManager.setComponentEnabledSetting(componentName, i12, 1);
        packageManager.setComponentEnabledSetting(componentName2, i11, 1);
        return Unit.INSTANCE;
    }

    public /* synthetic */ C7849v(Context context, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC8160a.m30717b() : context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7849v(Context context) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23974c = context;
    }
}
