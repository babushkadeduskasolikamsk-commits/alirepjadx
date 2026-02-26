package com.aliexpress.app.tasks;

import android.content.Context;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p307ip.C16849b;
import p307ip.C16853f;

/* renamed from: com.aliexpress.app.tasks.h */
/* loaded from: classes.dex */
public final class C7835h extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Context f23964c;

    public C7835h() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        C16853f c16853f = C16853f.f49251a;
        c16853f.m55798p(new C16849b());
        c16853f.m55794j(this.f23964c);
        return Unit.INSTANCE;
    }

    public /* synthetic */ C7835h(Context context, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC8160a.m30717b() : context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7835h(Context context) {
        super(Reflection.getOrCreateKotlinClass(C7850w.class), Reflection.getOrCreateKotlinClass(C7846s.class), Reflection.getOrCreateKotlinClass(C7843p.class), Reflection.getOrCreateKotlinClass(C7852y.class));
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23964c = context;
    }
}
