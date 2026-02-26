package com.aliexpress.app.tasks;

import android.content.Context;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.app.init.C7729s;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: com.aliexpress.app.tasks.a0 */
/* loaded from: classes.dex */
public final class C7826a0 extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Context f23957c;

    public C7826a0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        new C7729s(this.f23957c).start();
        return Unit.INSTANCE;
    }

    public /* synthetic */ C7826a0(Context context, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC8160a.m30717b() : context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7826a0(Context context) {
        super(Reflection.getOrCreateKotlinClass(C7839l.class));
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23957c = context;
    }
}
