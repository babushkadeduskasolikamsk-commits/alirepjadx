package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.Pb */
/* loaded from: classes6.dex */
public final class C15865Pb implements InterfaceC16722y4 {
    @Override // io.appmetrica.analytics.impl.InterfaceC16722y4
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C15762L4 mo53866a(@NonNull Context context, @NonNull C16498p5 c16498p5, @NonNull C16422m4 c16422m4, @NonNull C15639G4 c15639g4) {
        C15834O4 c15834o4;
        C15786M4 c15786m4 = new C15786M4(c16422m4.f48129b);
        C15858P4 c15858p4 = new C15858P4();
        synchronized (c16498p5) {
            c15834o4 = (C15834O4) c16498p5.m55220a(c15786m4, c15639g4, c15858p4, c16498p5.f48336b);
        }
        return new C15762L4(context, c15834o4, c15639g4);
    }
}
