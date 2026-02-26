package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: io.appmetrica.analytics.impl.pc */
/* loaded from: classes6.dex */
public final class C16505pc implements InterfaceC15518B8, InterfaceC15838O8 {

    /* renamed from: a */
    public final C16509pg f48355a;

    /* renamed from: b */
    public final AtomicLong f48356b;

    public C16505pc(@NonNull C15764L6 c15764l6, @NonNull C16509pg c16509pg) {
        this.f48355a = c16509pg;
        this.f48356b = new AtomicLong(c15764l6.m53973a());
        c15764l6.m53980a(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15518B8
    /* renamed from: a */
    public final boolean mo53661a() {
        return this.f48356b.get() >= ((long) ((C15798Mg) this.f48355a.m55468a()).f46527j);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15838O8
    /* renamed from: b */
    public final void mo53728b(@NonNull List<Integer> list) {
        this.f48356b.addAndGet(-list.size());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15838O8
    /* renamed from: a */
    public final void mo53727a(@NonNull List<Integer> list) {
        this.f48356b.addAndGet(list.size());
    }
}
