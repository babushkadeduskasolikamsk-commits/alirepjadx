package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.event.CounterReportApi;
import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Cc */
/* loaded from: classes6.dex */
public final class C15547Cc implements ModuleEventServiceHandlerReporter {

    /* renamed from: a */
    public final C16327i9 f45965a;

    /* renamed from: b */
    public final C15954T5 f45966b;

    public C15547Cc(@NotNull C16327i9 c16327i9, @NotNull C15954T5 c15954t5) {
        this.f45965a = c16327i9;
        this.f45966b = c15954t5;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter
    public final void report(@NotNull CounterReportApi counterReportApi) {
        C15954T5 c15954t5M54258d = C15954T5.m54258d(this.f45966b);
        c15954t5M54258d.f46870d = counterReportApi.getType();
        c15954t5M54258d.f46871e = counterReportApi.getCustomType();
        c15954t5M54258d.setName(counterReportApi.getName());
        c15954t5M54258d.setValue(counterReportApi.getValue());
        c15954t5M54258d.setValueBytes(counterReportApi.getValueBytes());
        c15954t5M54258d.f46873g = counterReportApi.getBytesTruncated();
        C16327i9 c16327i9 = this.f45965a;
        c16327i9.m54955a(c15954t5M54258d, C16064Xj.m54448a(c16327i9.f47893c.m54452b(c15954t5M54258d), c15954t5M54258d.f46875i));
    }
}
