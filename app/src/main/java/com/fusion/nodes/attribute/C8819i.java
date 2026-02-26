package com.fusion.nodes.attribute;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.nodes.attribute.i */
/* loaded from: classes.dex */
public final class C8819i {

    /* renamed from: a */
    public Function0 f27346a;

    /* renamed from: a */
    public final void m33176a(Function0 viewUpdater) {
        Intrinsics.checkNotNullParameter(viewUpdater, "viewUpdater");
        if (this.f27346a != null) {
            throw new IllegalArgumentException("Updater has already been configured");
        }
        this.f27346a = viewUpdater;
    }

    /* renamed from: b */
    public final void m33177b() {
        Function0 function0 = this.f27346a;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
