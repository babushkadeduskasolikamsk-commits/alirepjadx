package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* renamed from: io.appmetrica.analytics.impl.L4 */
/* loaded from: classes6.dex */
public final class C15762L4 implements InterfaceC16697x4 {

    /* renamed from: a */
    public final Context f46425a;

    /* renamed from: b */
    public final C15834O4 f46426b;

    /* renamed from: c */
    public final ResultReceiver f46427c;

    public C15762L4(@NonNull Context context, @NonNull C15834O4 c15834o4, @NonNull C15639G4 c15639g4) {
        this.f46425a = context;
        this.f46426b = c15834o4;
        this.f46427c = c15639g4.f46139c;
        c15834o4.m54113a(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16697x4
    /* renamed from: a */
    public final void mo53831a(@NonNull C15954T5 c15954t5, @NonNull C15639G4 c15639g4) {
        this.f46426b.mo53884a(c15639g4.f46138b);
        this.f46426b.m54115a(c15954t5, this);
    }

    @NonNull
    /* renamed from: b */
    public final C15834O4 m53965b() {
        return this.f46426b;
    }

    @NonNull
    /* renamed from: c */
    public final Context m53966c() {
        return this.f46425a;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: d */
    public final ResultReceiver m53967d() {
        return this.f46427c;
    }

    /* renamed from: a */
    public final void m53964a(@NonNull C16497p4 c16497p4) {
        ResultReceiverC15541C6.m53703a(this.f46427c, c16497p4);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16697x4
    /* renamed from: a */
    public final void mo53830a() {
        this.f46426b.m54117b(this);
    }
}
