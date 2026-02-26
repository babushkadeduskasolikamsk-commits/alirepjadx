package com.aliexpress.app.tasks;

import com.aliexpress.app.TaskExecutor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Reflection;
import kr.AbstractC18761a;
import p364kf.C17759a;

/* renamed from: com.aliexpress.app.tasks.c */
/* loaded from: classes.dex */
public final class C7829c extends TaskExecutor.AbstractC7672a {
    public C7829c() {
        super(Reflection.getOrCreateKotlinClass(C7850w.class), Reflection.getOrCreateKotlinClass(C7843p.class));
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        if (!C17759a.m57872x0()) {
            return Unit.INSTANCE;
        }
        AbstractC18761a.m60375b();
        return Unit.INSTANCE;
    }
}
