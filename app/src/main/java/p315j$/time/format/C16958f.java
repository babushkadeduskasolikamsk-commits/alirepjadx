package p315j$.time.format;

import p315j$.time.temporal.TemporalField;

/* renamed from: j$.time.format.f */
/* loaded from: classes2.dex */
public final class C16958f implements InterfaceC16957e {

    /* renamed from: a */
    public final TemporalField f49531a;

    /* renamed from: b */
    public final long f49532b;

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    public final boolean mo56170h(C16976x c16976x, StringBuilder sb2) {
        return true;
    }

    public C16958f(TemporalField temporalField, long j11) {
        this.f49531a = temporalField;
        this.f49532b = j11;
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    public final int mo56171i(C16974v c16974v, CharSequence charSequence, int i11) {
        if (c16974v.m56195d(this.f49531a) != null) {
            return i11;
        }
        c16974v.m56197f(this.f49531a, this.f49532b, i11, i11);
        return i11;
    }
}
