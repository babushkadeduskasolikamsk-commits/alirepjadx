package com.aliexpress.app.tasks;

import android.app.Application;
import com.aliexpress.aer.core.analytics.C4827r;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.service.utils.AbstractC8192k;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: com.aliexpress.app.tasks.b */
/* loaded from: classes.dex */
public final class C7827b extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23958c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7827b(Application application) {
        super(Reflection.getOrCreateKotlinClass(C7844q.class));
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23958c = application;
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        if (!m29413d()) {
            return Unit.INSTANCE;
        }
        C4827r.m20169a(this.f23958c);
        return Unit.INSTANCE;
    }

    /* renamed from: d */
    public final boolean m29413d() {
        return AbstractC8192k.m30874a(this.f23958c);
    }
}
