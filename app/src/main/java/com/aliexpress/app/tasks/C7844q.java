package com.aliexpress.app.tasks;

import android.content.Context;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.app.init.AerNetworkInit;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: com.aliexpress.app.tasks.q */
/* loaded from: classes.dex */
public final class C7844q extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Context f23970c;

    public C7844q() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        AerNetworkInit.m29141a(this.f23970c);
        return Unit.INSTANCE;
    }

    public /* synthetic */ C7844q(Context context, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC8160a.m30717b() : context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7844q(Context context) {
        super(Reflection.getOrCreateKotlinClass(C7836i.class));
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23970c = context;
    }
}
