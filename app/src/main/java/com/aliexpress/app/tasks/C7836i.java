package com.aliexpress.app.tasks;

import android.content.Context;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.app.init.C7717i;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: com.aliexpress.app.tasks.i */
/* loaded from: classes.dex */
public final class C7836i extends TaskExecutor.AbstractC7672a {
    public C7836i() {
        super(new KClass[0]);
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        C7717i.m29170a(contextM30717b);
        return Unit.INSTANCE;
    }
}
