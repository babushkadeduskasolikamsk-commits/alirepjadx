package com.aliexpress.app.tasks;

import android.app.Application;
import com.aliexpress.aer.core.navigation.tracer.NavigationTracer;
import com.aliexpress.app.TaskExecutor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: com.aliexpress.app.tasks.o */
/* loaded from: classes.dex */
public final class C7842o extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23968c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7842o(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23968c = application;
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        NavigationTracer.m21112j(this.f23968c);
        return Unit.INSTANCE;
    }
}
