package com.aliexpress.app.tasks;

import android.app.Application;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.app.init.tasks.C7733a0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: com.aliexpress.app.tasks.w */
/* loaded from: classes.dex */
public final class C7850w extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23975c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7850w(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23975c = application;
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        if (!C5291c.m21522e().m21498c()) {
            return Unit.INSTANCE;
        }
        C7733a0.f23814f.m29216b(this.f23975c);
        return Unit.INSTANCE;
    }
}
