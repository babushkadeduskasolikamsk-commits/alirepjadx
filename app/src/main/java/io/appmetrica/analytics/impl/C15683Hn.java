package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.util.ArrayList;

/* renamed from: io.appmetrica.analytics.impl.Hn */
/* loaded from: classes6.dex */
public final class C15683Hn {

    /* renamed from: a */
    public final ArrayList f46224a = new ArrayList();

    /* renamed from: b */
    public C16408lf f46225b;

    /* renamed from: a */
    public final synchronized void m53875a(Consumer consumer) {
        try {
            C16408lf c16408lf = this.f46225b;
            if (c16408lf == null) {
                this.f46224a.add(consumer);
            } else {
                consumer.consume(c16408lf);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
