package com.fusion.engine.utils;

import android.view.View;
import com.fusion.engine.render.AbstractC8653a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.utils.n */
/* loaded from: classes4.dex */
public final class C8670n implements InterfaceC8669m {

    /* renamed from: a */
    public final View f26828a;

    public C8670n(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f26828a = view;
    }

    @Override // com.fusion.engine.utils.InterfaceC8669m
    /* renamed from: a */
    public String mo32817a() {
        return AbstractC8653a.m32788b(this.f26828a).m33358f();
    }

    @Override // com.fusion.engine.utils.InterfaceC8669m
    /* renamed from: b */
    public String mo32818b() {
        return AbstractC8671o.m32819a(this.f26828a);
    }
}
