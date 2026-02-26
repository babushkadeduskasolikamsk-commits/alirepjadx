package com.aliexpress.app.tasks;

import android.app.Application;
import com.aliexpress.app.TaskExecutor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import p398lp.C18974c;

/* renamed from: com.aliexpress.app.tasks.l */
/* loaded from: classes.dex */
public final class C7839l extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23965c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7839l(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23965c = application;
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        C18974c.m60872c(this.f23965c);
        return Unit.INSTANCE;
    }
}
