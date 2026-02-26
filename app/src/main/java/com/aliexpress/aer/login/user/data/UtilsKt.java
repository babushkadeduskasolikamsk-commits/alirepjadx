package com.aliexpress.aer.login.user.data;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18384i;
import kotlinx.coroutines.sync.InterfaceC18492a;

/* loaded from: classes.dex */
public abstract class UtilsKt {
    /* renamed from: a */
    public static final void m26838a(InterfaceC18492a mutex, Function0 work) {
        Intrinsics.checkNotNullParameter(mutex, "mutex");
        Intrinsics.checkNotNullParameter(work, "work");
        AbstractC18384i.m58950b(null, new UtilsKt$executeSync$1(mutex, work, null), 1, null);
    }
}
