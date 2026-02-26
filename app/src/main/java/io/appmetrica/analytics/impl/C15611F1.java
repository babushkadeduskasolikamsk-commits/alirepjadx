package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;

/* renamed from: io.appmetrica.analytics.impl.F1 */
/* loaded from: classes6.dex */
public final class C15611F1 implements Consumer {

    /* renamed from: a */
    public final /* synthetic */ C15661H1 f46082a;

    public C15611F1(C15661H1 c15661h1) {
        this.f46082a = c15661h1;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        this.f46082a.m53840a((File) obj);
    }
}
