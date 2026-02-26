package com.aliexpress.app.tasks;

import ag.C0211c;
import android.app.Application;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.service.utils.AbstractC8192k;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import p219fg.C14483b;

/* renamed from: com.aliexpress.app.tasks.c0 */
/* loaded from: classes.dex */
public final class C7830c0 extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23960c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7830c0(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23960c = application;
    }

    /* renamed from: d */
    private final boolean m29414d() {
        return AbstractC8192k.m30874a(this.f23960c);
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        if (!m29414d()) {
            return Unit.INSTANCE;
        }
        C0211c.f508a.m694a();
        C14483b c14483b = C14483b.f42840a;
        return Unit.INSTANCE;
    }
}
