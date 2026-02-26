package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.ag */
/* loaded from: classes6.dex */
public final class C16133ag implements InterfaceC16113Zk, InterfaceC16753za {

    /* renamed from: a */
    public final Context f47322a;

    /* renamed from: b */
    public final C16173c5 f47323b;

    /* renamed from: c */
    public final C16198d5 f47324c;

    /* renamed from: d */
    public final C15803Ml f47325d;

    /* renamed from: e */
    public final InterfaceC15695Ia f47326e;

    public C16133ag(@NotNull Context context, @NotNull C16173c5 c16173c5, @NotNull C15639G4 c15639g4, @NotNull InterfaceC16373k5 interfaceC16373k5, @NotNull C16198d5 c16198d5, @NotNull C15898Qk c15898Qk) {
        this.f47322a = context;
        this.f47323b = c16173c5;
        this.f47324c = c16198d5;
        C15803Ml c15803MlM54158a = c15898Qk.m54158a(context, c16173c5, c15639g4.f46137a);
        this.f47325d = c15803MlM54158a;
        this.f47326e = interfaceC16373k5.mo54577a(context, c16173c5, c15639g4.f46138b, c15803MlM54158a);
        c15898Qk.m54159a(c16173c5, this);
    }

    @VisibleForTesting
    @NotNull
    /* renamed from: a */
    public final C16173c5 m54579a() {
        return this.f47323b;
    }

    @VisibleForTesting
    @NotNull
    /* renamed from: b */
    public final Context m54582b() {
        return this.f47322a;
    }

    /* renamed from: a */
    public final void m54581a(@NotNull InterfaceC16697x4 interfaceC16697x4) {
        this.f47324c.f47510a.add(interfaceC16697x4);
    }

    /* renamed from: b */
    public final void m54583b(@NotNull InterfaceC16697x4 interfaceC16697x4) {
        this.f47324c.f47510a.remove(interfaceC16697x4);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16113Zk
    /* renamed from: a */
    public final void mo53887a(@NotNull C16539ql c16539ql) {
        this.f47326e.mo53887a(c16539ql);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16113Zk
    /* renamed from: a */
    public final void mo53885a(@NotNull EnumC15945Sk enumC15945Sk, @Nullable C16539ql c16539ql) {
        ((C16348j5) this.f47326e).getClass();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16753za
    /* renamed from: a */
    public final void mo54112a(@NotNull C15639G4 c15639g4) {
        this.f47325d.m54061a(c15639g4.f46137a);
        this.f47326e.mo53884a(c15639g4.f46138b);
    }

    public C16133ag(@NotNull Context context, @NotNull C16173c5 c16173c5, @NotNull C15639G4 c15639g4, @NotNull InterfaceC16373k5 interfaceC16373k5) {
        this(context, c16173c5, c15639g4, interfaceC16373k5, new C16198d5(), C15898Qk.m54157a());
    }

    /* renamed from: a */
    public final void m54580a(@NotNull C15954T5 c15954t5, @NotNull C15639G4 c15639g4) {
        if (!AbstractC16577s9.f48546c.contains(EnumC15935Sa.m54226a(c15954t5.f46870d))) {
            this.f47326e.mo53884a(c15639g4.f46138b);
        }
        ((C16348j5) this.f47326e).mo53886a(c15954t5);
    }
}
