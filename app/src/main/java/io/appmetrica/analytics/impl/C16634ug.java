package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.backport.Function;

/* renamed from: io.appmetrica.analytics.impl.ug */
/* loaded from: classes6.dex */
public final class C16634ug implements Consumer {

    /* renamed from: a */
    public final C16693x0 f48699a;

    /* renamed from: b */
    public final Function f48700b;

    /* renamed from: c */
    public final /* synthetic */ C16659vg f48701c;

    public C16634ug(C16659vg c16659vg, C16693x0 c16693x0, Function<String, C15954T5> function) {
        this.f48701c = c16659vg;
        this.f48699a = c16693x0;
        this.f48700b = function;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void consume(@NonNull String str) {
        C16659vg c16659vg = this.f48701c;
        C16693x0 c16693x0 = this.f48699a;
        String str2 = c16693x0.f48836a;
        String str3 = c16693x0.f48837b;
        int i11 = c16693x0.f48839d;
        Integer numValueOf = Integer.valueOf(i11);
        C16693x0 c16693x02 = this.f48699a;
        String str4 = c16693x02.f48840e;
        C16422m4 c16422m4 = new C16422m4(str2, str3, numValueOf, str4, c16693x02.f48838c);
        C15954T5 c15954t5 = (C15954T5) this.f48700b.apply(str);
        C15639G4 c15639g4 = new C15639G4(new C16339il(), new C15614F4(), null);
        c16659vg.f48784c.m55466a(c16422m4, c15639g4).mo53831a(c15954t5, c15639g4);
        c16659vg.f48784c.m55467a(i11, str3, str4);
    }
}
