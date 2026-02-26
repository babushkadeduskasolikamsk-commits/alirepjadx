package com.aliexpress.aer.core.mixer.experimental.view.functions;

import android.content.Context;
import ca0.InterfaceC3638b;
import kotlin.jvm.internal.Intrinsics;
import p818zj.C23423c;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.z */
/* loaded from: classes.dex */
public final class C5070z implements InterfaceC3638b {

    /* renamed from: a */
    public final Context f17832a;

    public C5070z(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f17832a = context;
    }

    @Override // ca0.InterfaceC3638b
    /* renamed from: a */
    public void mo15834a(String text, boolean z11) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (z11) {
            C23423c.f69808a.m74140d(this.f17832a, text, false);
        } else {
            C23423c.m74136k(C23423c.f69808a, this.f17832a, text, 0, false, 4, null);
        }
    }
}
