package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.LinkedHashMap;

/* renamed from: io.appmetrica.analytics.impl.Bn */
/* loaded from: classes6.dex */
public final class C15533Bn {

    /* renamed from: a */
    public final Context f45938a;

    /* renamed from: b */
    public final LinkedHashMap f45939b = new LinkedHashMap();

    /* renamed from: c */
    public final C16691wn f45940c;

    /* renamed from: d */
    public final C16691wn f45941d;

    public C15533Bn(Context context) {
        this.f45938a = context;
        C16006V9 c16006v9 = new C16006V9(context, "appmetrica_vital.dat");
        this.f45940c = new C16691wn(C16278ga.m54855h().m54878w(), c16006v9);
        this.f45941d = new C16691wn(new C16657ve(C16099Z6.m54513a(context).m54520d()), c16006v9);
    }

    /* renamed from: a */
    public final C16691wn m53695a() {
        return this.f45940c;
    }

    /* renamed from: b */
    public final C16691wn m53696b() {
        return this.f45941d;
    }
}
