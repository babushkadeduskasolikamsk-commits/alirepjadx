package com.aliexpress.app.tasks;

import android.app.Application;
import com.aliexpress.app.TaskExecutor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import p041bp.C3438a;

/* renamed from: com.aliexpress.app.tasks.d */
/* loaded from: classes.dex */
public final class C7831d extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23961c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7831d(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23961c = application;
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        C3438a.f12033a.m15313a(this.f23961c);
        return Unit.INSTANCE;
    }
}
