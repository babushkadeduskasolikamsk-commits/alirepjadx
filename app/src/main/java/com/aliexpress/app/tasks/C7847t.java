package com.aliexpress.app.tasks;

import com.aliexpress.app.TaskExecutor;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.reflect.KClass;
import ru.aliexpress.mobile.performance.AbstractC21011s;

/* renamed from: com.aliexpress.app.tasks.t */
/* loaded from: classes.dex */
public final class C7847t extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final double f23972c;

    public C7847t(double d11) {
        super(new KClass[0]);
        this.f23972c = d11;
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        AbstractC21011s.m67327a().mo67293b("preparing_app_init", "application", CollectionsKt.emptyList(), this.f23972c);
        return Unit.INSTANCE;
    }
}
