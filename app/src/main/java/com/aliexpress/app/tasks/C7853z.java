package com.aliexpress.app.tasks;

import com.aliexpress.app.TaskExecutor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Reflection;
import p164dr.AbstractC14076b;
import p364kf.C17759a;

/* renamed from: com.aliexpress.app.tasks.z */
/* loaded from: classes.dex */
public final class C7853z extends TaskExecutor.AbstractC7672a {
    public C7853z() {
        super(Reflection.getOrCreateKotlinClass(C7850w.class));
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        if (!C17759a.m57872x0()) {
            return Unit.INSTANCE;
        }
        AbstractC14076b.m49740a();
        return Unit.INSTANCE;
    }
}
