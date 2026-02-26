package p315j$.time.chrono;

import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class IsoEra implements InterfaceC16928k {
    public static final IsoEra BCE;

    /* renamed from: CE */
    public static final IsoEra f49429CE;

    /* renamed from: a */
    public static final /* synthetic */ IsoEra[] f49430a;

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final /* synthetic */ long mo55983B(TemporalField temporalField) {
        return AbstractC16906a.m55960q(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final /* synthetic */ Object mo55984D(TemporalQuery temporalQuery) {
        return AbstractC16906a.m55968y(this, temporalQuery);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final /* synthetic */ boolean mo55985d(TemporalField temporalField) {
        return AbstractC16906a.m55963t(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final /* synthetic */ int mo55986h(TemporalField temporalField) {
        return AbstractC16906a.m55958o(this, temporalField);
    }

    public static IsoEra valueOf(String str) {
        return (IsoEra) Enum.valueOf(IsoEra.class, str);
    }

    public static IsoEra[] values() {
        return (IsoEra[]) f49430a.clone();
    }

    static {
        IsoEra isoEra = new IsoEra("BCE", 0);
        BCE = isoEra;
        IsoEra isoEra2 = new IsoEra("CE", 1);
        f49429CE = isoEra2;
        f49430a = new IsoEra[]{isoEra, isoEra2};
    }

    @Override // p315j$.time.chrono.InterfaceC16928k
    public int getValue() {
        return ordinal();
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        return AbstractC17008p.m56237d(this, temporalField);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        return interfaceC17004l.mo55996b(ChronoField.ERA, getValue());
    }
}
