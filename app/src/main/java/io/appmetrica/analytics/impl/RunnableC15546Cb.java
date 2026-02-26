package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: io.appmetrica.analytics.impl.Cb */
/* loaded from: classes6.dex */
public final class RunnableC15546Cb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C15596Eb f45963a;

    /* renamed from: b */
    public final /* synthetic */ boolean f45964b;

    public RunnableC15546Cb(C15596Eb c15596Eb, boolean z11) {
        this.f45963a = c15596Eb;
        this.f45964b = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15596Eb c15596Eb = this.f45963a;
        boolean z11 = c15596Eb.f46060d;
        boolean z12 = this.f45964b;
        if (z11 != z12) {
            c15596Eb.f46060d = z12;
            Function1 function1 = z12 ? C15496Ab.f45876a : C15521Bb.f45917a;
            Iterator it = c15596Eb.f46057a.iterator();
            while (it.hasNext()) {
                function1.invoke((LocationControllerObserver) it.next());
            }
        }
    }
}
