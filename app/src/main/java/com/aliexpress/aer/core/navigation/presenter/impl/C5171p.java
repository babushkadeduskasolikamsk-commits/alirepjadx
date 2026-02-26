package com.aliexpress.aer.core.navigation.presenter.impl;

import androidx.view.AbstractC2165o0;
import androidx.view.C2169q0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.p */
/* loaded from: classes.dex */
public final class C5171p extends C2169q0.c {
    @Override // androidx.view.C2169q0.c, androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(C5169n.class)) {
            return new C5169n();
        }
        throw new IllegalStateException();
    }
}
