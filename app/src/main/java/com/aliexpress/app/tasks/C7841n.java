package com.aliexpress.app.tasks;

import android.app.Application;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.app.navigation.C7808k;
import com.aliexpress.service.utils.AbstractC8192k;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: com.aliexpress.app.tasks.n */
/* loaded from: classes.dex */
public final class C7841n extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23967c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7841n(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23967c = application;
    }

    /* renamed from: d */
    private final boolean m29415d() {
        return AbstractC8192k.m30874a(this.f23967c);
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        if (!m29415d()) {
            return Unit.INSTANCE;
        }
        C7808k.m29389a(this.f23967c);
        return Unit.INSTANCE;
    }
}
