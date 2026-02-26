package com.yandex.pay.core.mvi.components;

import androidx.view.AbstractC2180w;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;

/* loaded from: classes4.dex */
public abstract class StoreExtensionsKt {
    /* renamed from: a */
    public static final void m47999a(InterfaceC13495f interfaceC13495f, InterfaceC2178v lifecycleOwner, Lifecycle.State lifecycleState, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(interfaceC13495f, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(lifecycleOwner), null, null, new StoreExtensionsKt$observe$1$1(lifecycleOwner, lifecycleState, function1, function12, interfaceC13495f, null), 3, null);
    }

    /* renamed from: b */
    public static /* synthetic */ void m48000b(InterfaceC13495f interfaceC13495f, InterfaceC2178v interfaceC2178v, Lifecycle.State state, Function1 function1, Function1 function12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        if ((i11 & 8) != 0) {
            function12 = null;
        }
        m47999a(interfaceC13495f, interfaceC2178v, state, function1, function12);
    }

    /* renamed from: c */
    public static final Object m48001c(C13492c c13492c, Function1 function1, Continuation continuation) {
        c13492c.m48005a();
        throw null;
    }
}
