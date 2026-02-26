package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Kg */
/* loaded from: classes6.dex */
public final class C15750Kg extends AbstractC15859P5 {

    /* renamed from: b */
    public final C16348j5 f46402b;

    /* renamed from: c */
    public final InterfaceC15726Jg f46403c;

    /* renamed from: d */
    public final C16172c4 f46404d;

    public C15750Kg(@NonNull C16348j5 c16348j5, @NonNull InterfaceC15726Jg interfaceC15726Jg) {
        this(c16348j5, interfaceC15726Jg, new C16172c4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.impl.AbstractC15859P5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.RequestConfigLoader
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C15798Mg load(@NonNull C15835O5 c15835o5) {
        C15798Mg c15798Mg = (C15798Mg) super.load(c15835o5);
        c15798Mg.f46531n = ((C15676Hg) c15835o5.componentArguments).f46209a;
        c15798Mg.f46536s = this.f46402b.f47973v.m55595a();
        c15798Mg.f46541x = this.f46402b.f47970s.m54003a();
        C15676Hg c15676Hg = (C15676Hg) c15835o5.componentArguments;
        c15798Mg.f46521d = c15676Hg.f46211c;
        c15798Mg.f46522e = c15676Hg.f46210b;
        c15798Mg.f46523f = c15676Hg.f46212d;
        c15798Mg.f46524g = c15676Hg.f46213e;
        c15798Mg.f46527j = c15676Hg.f46214f;
        c15798Mg.f46525h = c15676Hg.f46215g;
        c15798Mg.f46526i = c15676Hg.f46216h;
        Boolean boolValueOf = Boolean.valueOf(c15676Hg.f46217i);
        InterfaceC15726Jg interfaceC15726Jg = this.f46403c;
        c15798Mg.f46528k = boolValueOf;
        c15798Mg.f46529l = interfaceC15726Jg;
        C15676Hg c15676Hg2 = (C15676Hg) c15835o5.componentArguments;
        c15798Mg.f46540w = c15676Hg2.f46219k;
        C16539ql c16539ql = c15835o5.f46628a;
        C15539C4 c15539c4 = c16539ql.f48429n;
        c15798Mg.f46532o = c15539c4.f45952a;
        C15938Sd c15938Sd = c16539ql.f48434s;
        if (c15938Sd != null) {
            c15798Mg.f46537t = c15938Sd.f46851a;
            c15798Mg.f46538u = c15938Sd.f46852b;
        }
        c15798Mg.f46533p = c15539c4.f45953b;
        c15798Mg.f46535r = c16539ql.f48420e;
        c15798Mg.f46534q = c16539ql.f48426k;
        C16172c4 c16172c4 = this.f46404d;
        Map<String, String> map = c15676Hg2.f46218j;
        C16096Z3 c16096z3M54860d = C16278ga.f47728C.m54860d();
        c16172c4.getClass();
        c15798Mg.f46539v = C16172c4.m54651a(map, c16539ql, c16096z3M54860d);
        return c15798Mg;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader
    @NonNull
    public final BaseRequestConfig createBlankConfig() {
        return new C15798Mg(this.f46402b);
    }

    public C15750Kg(C16348j5 c16348j5, InterfaceC15726Jg interfaceC15726Jg, C16172c4 c16172c4) {
        super(c16348j5.getContext(), c16348j5.mo54116b().m54653b());
        this.f46402b = c16348j5;
        this.f46403c = interfaceC15726Jg;
        this.f46404d = c16172c4;
    }

    @NonNull
    /* renamed from: a */
    public final C15798Mg m53951a() {
        return new C15798Mg(this.f46402b);
    }
}
