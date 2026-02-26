package com.aliexpress.app.tasks;

import android.app.Application;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.service.utils.AbstractC8192k;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import tn.C21907c;

/* renamed from: com.aliexpress.app.tasks.u */
/* loaded from: classes.dex */
public final class C7848u extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23973c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7848u(Application application) {
        super(Reflection.getOrCreateKotlinClass(C7844q.class));
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23973c = application;
    }

    /* renamed from: d */
    private final boolean m29419d() {
        return AbstractC8192k.m30874a(this.f23973c);
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        if (!m29419d()) {
            return Unit.INSTANCE;
        }
        C21907c.m69962b(this.f23973c);
        C21907c.m69961a(this.f23973c);
        return Unit.INSTANCE;
    }
}
