package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.C9266d4;
import com.google.android.gms.internal.measurement.C9421m7;
import com.google.android.gms.internal.measurement.C9444nd;
import com.google.android.gms.internal.measurement.C9601x3;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.d */
/* loaded from: classes.dex */
public final class C10409d extends AbstractC10393c {

    /* renamed from: g */
    public final C9266d4 f31545g;

    /* renamed from: h */
    public final /* synthetic */ C10425e f31546h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10409d(C10425e c10425e, String str, int i11, C9266d4 c9266d4) {
        super(str, i11);
        Objects.requireNonNull(c10425e);
        this.f31546h = c10425e;
        this.f31545g = c9266d4;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10393c
    /* renamed from: a */
    public final int mo36713a() {
        return this.f31545g.m34846D();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10393c
    /* renamed from: b */
    public final boolean mo36714b() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10393c
    /* renamed from: c */
    public final boolean mo36715c() {
        return false;
    }

    /* renamed from: k */
    public final boolean m36851k(Long l11, Long l12, C9421m7 c9421m7, boolean z11) {
        C9444nd.m35263a();
        C10433e7 c10433e7 = this.f31546h.f31753a;
        boolean zM37142H = c10433e7.m36904w().m37142H(this.f31515a, AbstractC10734x4.f32329E0);
        C9266d4 c9266d4 = this.f31545g;
        boolean zM34849G = c9266d4.m34849G();
        boolean zM34850H = c9266d4.m34850H();
        boolean zM34852J = c9266d4.m34852J();
        boolean z12 = zM34849G || zM34850H || zM34852J;
        Boolean boolM36838e = null;
        boolM36838e = null;
        boolM36838e = null;
        boolM36838e = null;
        boolM36838e = null;
        if (z11 && !z12) {
            c10433e7.mo36887a().m37588w().m37558c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f31516b), c9266d4.m34845C() ? Integer.valueOf(c9266d4.m34846D()) : null);
            return true;
        }
        C9601x3 c9601x3M34848F = c9266d4.m34848F();
        boolean zM36141H = c9601x3M34848F.m36141H();
        if (c9421m7.m35173H()) {
            if (c9601x3M34848F.m36138E()) {
                boolM36838e = AbstractC10393c.m36838e(AbstractC10393c.m36840g(c9421m7.m35174I(), c9601x3M34848F.m36139F()), zM36141H);
            } else {
                c10433e7.mo36887a().m37583r().m37557b("No number filter for long property. property", c10433e7.m36875D().m37263c(c9421m7.m35170E()));
            }
        } else if (c9421m7.m35177L()) {
            if (c9601x3M34848F.m36138E()) {
                boolM36838e = AbstractC10393c.m36838e(AbstractC10393c.m36841h(c9421m7.m35178M(), c9601x3M34848F.m36139F()), zM36141H);
            } else {
                c10433e7.mo36887a().m37583r().m37557b("No number filter for double property. property", c10433e7.m36875D().m37263c(c9421m7.m35170E()));
            }
        } else if (!c9421m7.m35171F()) {
            c10433e7.mo36887a().m37583r().m37557b("User property has no value, property", c10433e7.m36875D().m37263c(c9421m7.m35170E()));
        } else if (c9601x3M34848F.m36136C()) {
            boolM36838e = AbstractC10393c.m36838e(AbstractC10393c.m36839f(c9421m7.m35172G(), c9601x3M34848F.m36137D(), c10433e7.mo36887a()), zM36141H);
        } else if (!c9601x3M34848F.m36138E()) {
            c10433e7.mo36887a().m37583r().m37557b("No string or number filter defined. property", c10433e7.m36875D().m37263c(c9421m7.m35170E()));
        } else if (C10552le.m37216O(c9421m7.m35172G())) {
            boolM36838e = AbstractC10393c.m36838e(AbstractC10393c.m36842i(c9421m7.m35172G(), c9601x3M34848F.m36139F()), zM36141H);
        } else {
            c10433e7.mo36887a().m37583r().m37558c("Invalid user property value for Numeric number filter. property, value", c10433e7.m36875D().m37263c(c9421m7.m35170E()), c9421m7.m35172G());
        }
        c10433e7.mo36887a().m37588w().m37557b("Property filter result", boolM36838e == null ? "null" : boolM36838e);
        if (boolM36838e == null) {
            return false;
        }
        this.f31517c = Boolean.TRUE;
        if (zM34852J && !boolM36838e.booleanValue()) {
            return true;
        }
        if (!z11 || c9266d4.m34849G()) {
            this.f31518d = boolM36838e;
        }
        if (boolM36838e.booleanValue() && z12 && c9421m7.m35168C()) {
            long jM35169D = c9421m7.m35169D();
            if (l11 != null) {
                jM35169D = l11.longValue();
            }
            if (zM37142H && c9266d4.m34849G() && !c9266d4.m34850H() && l12 != null) {
                jM35169D = l12.longValue();
            }
            if (c9266d4.m34850H()) {
                this.f31520f = Long.valueOf(jM35169D);
            } else {
                this.f31519e = Long.valueOf(jM35169D);
            }
        }
        return true;
    }
}
