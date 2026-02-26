package com.aliexpress.app.tasks;

import android.app.Application;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4064f;
import com.aliexpress.app.TaskExecutor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p364kf.C17759a;

/* renamed from: com.aliexpress.app.tasks.g */
/* loaded from: classes.dex */
public final class C7834g extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23963c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7834g(Application application) {
        super(Reflection.getOrCreateKotlinClass(C7835h.class));
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23963c = application;
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        if (!C17759a.m57872x0()) {
            return Unit.INSTANCE;
        }
        AbstractC4064f.m17071n(this.f23963c);
        return Unit.INSTANCE;
    }
}
