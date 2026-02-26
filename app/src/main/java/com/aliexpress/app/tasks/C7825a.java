package com.aliexpress.app.tasks;

import android.app.Application;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.app.adjust.AdjustTracker;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: com.aliexpress.app.tasks.a */
/* loaded from: classes.dex */
public final class C7825a extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23956c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7825a(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23956c = application;
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        AdjustTracker.m29131i(this.f23956c);
        return Unit.INSTANCE;
    }
}
