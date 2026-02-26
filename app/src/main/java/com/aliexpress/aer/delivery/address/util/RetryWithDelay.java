package com.aliexpress.aer.delivery.address.util;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;

/* loaded from: classes4.dex */
public final class RetryWithDelay {

    /* renamed from: a */
    public final int f18799a;

    /* renamed from: b */
    public final long f18800b;

    /* renamed from: c */
    public final InterfaceC18448n0 f18801c;

    /* renamed from: d */
    public InterfaceC18512v1 f18802d;

    public RetryWithDelay(int i11, long j11, InterfaceC18448n0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f18799a = i11;
        this.f18800b = j11;
        this.f18801c = scope;
    }

    /* renamed from: c */
    public final void m22097c(Function1 block, Function1 onSuccess, Function1 function1) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        InterfaceC18512v1 interfaceC18512v1 = this.f18802d;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f18802d = AbstractC18431j.m59116d(this.f18801c, null, null, new RetryWithDelay$schedule$1(this, function1, block, onSuccess, null), 3, null);
    }
}
