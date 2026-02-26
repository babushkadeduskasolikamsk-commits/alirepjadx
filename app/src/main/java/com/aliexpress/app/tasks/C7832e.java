package com.aliexpress.app.tasks;

import android.app.Application;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.app.init.C7715g;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: com.aliexpress.app.tasks.e */
/* loaded from: classes.dex */
public final class C7832e extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23962c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7832e(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23962c = application;
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        C7715g.f23789a.m29169a(this.f23962c);
        return Unit.INSTANCE;
    }
}
