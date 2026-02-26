package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;

/* renamed from: io.appmetrica.analytics.impl.vh */
/* loaded from: classes6.dex */
public final class RunnableC16660vh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ModuleEvent f48786a;

    /* renamed from: b */
    public final /* synthetic */ C15627Fh f48787b;

    public RunnableC16660vh(C15627Fh c15627Fh, ModuleEvent moduleEvent) {
        this.f48787b = c15627Fh;
        this.f48786a = moduleEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f48787b;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).reportEvent(this.f48786a);
    }
}
