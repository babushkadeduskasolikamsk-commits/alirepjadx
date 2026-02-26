package com.yandex.pay.core.p133di.viewmodel;

import android.os.Bundle;
import androidx.view.AbstractC2136a;
import androidx.view.AbstractC2165o0;
import androidx.view.C2155j0;
import androidx.view.InterfaceC2770e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.core.di.viewmodel.b */
/* loaded from: classes4.dex */
public final class C13482b extends AbstractC2136a {

    /* renamed from: e */
    public final C2155j0 f40164e;

    /* renamed from: f */
    public final Function1 f40165f;

    public /* synthetic */ C13482b(InterfaceC2770e interfaceC2770e, Bundle bundle, C2155j0 c2155j0, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2770e, (i11 & 2) != 0 ? null : bundle, (i11 & 4) != 0 ? null : c2155j0, function1);
    }

    @Override // androidx.view.AbstractC2136a
    /* renamed from: c */
    public AbstractC2165o0 mo10316c(String key, Class modelClass, C2155j0 handle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(handle, "handle");
        Function1 function1 = this.f40165f;
        C2155j0 c2155j0 = this.f40164e;
        if (c2155j0 != null) {
            handle = c2155j0;
        }
        Object objInvoke = function1.invoke(handle);
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type T of com.yandex.pay.core.di.viewmodel.ViewModelSavedStateFactory.create");
        return (AbstractC2165o0) objInvoke;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13482b(InterfaceC2770e owner, Bundle bundle, C2155j0 c2155j0, Function1 viewModelProvider) {
        super(owner, bundle);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.f40164e = c2155j0;
        this.f40165f = viewModelProvider;
    }
}
