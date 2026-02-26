package com.aliexpress.app.tasks;

import android.content.Context;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.service.app.AbstractC8160a;
import com.p130vk.api.sdk.C13292VK;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import s30.C21415i;

/* renamed from: com.aliexpress.app.tasks.b0 */
/* loaded from: classes.dex */
public final class C7828b0 extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Context f23959c;

    public C7828b0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        try {
            C13292VK.m47454r(this.f23959c);
        } catch (Exception e11) {
            C21415i.m68740b().m68743e(e11);
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ C7828b0(Context context, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC8160a.m30717b() : context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7828b0(Context context) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23959c = context;
    }
}
