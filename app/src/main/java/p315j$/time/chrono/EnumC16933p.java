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
/* renamed from: j$.time.chrono.p */
/* loaded from: classes2.dex */
public final class EnumC16933p implements InterfaceC16928k {

    /* renamed from: AH */
    public static final EnumC16933p f49463AH;

    /* renamed from: a */
    public static final /* synthetic */ EnumC16933p[] f49464a;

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

    @Override // p315j$.time.chrono.InterfaceC16928k
    public final int getValue() {
        return 1;
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final /* synthetic */ int mo55986h(TemporalField temporalField) {
        return AbstractC16906a.m55958o(this, temporalField);
    }

    public static EnumC16933p valueOf(String str) {
        return (EnumC16933p) Enum.valueOf(EnumC16933p.class, str);
    }

    public static EnumC16933p[] values() {
        return (EnumC16933p[]) f49464a.clone();
    }

    static {
        EnumC16933p enumC16933p = new EnumC16933p("AH", 0);
        f49463AH = enumC16933p;
        f49464a = new EnumC16933p[]{enumC16933p};
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        if (temporalField == ChronoField.ERA) {
            return C17011s.m56239f(1L, 1L);
        }
        return AbstractC17008p.m56237d(this, temporalField);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        return interfaceC17004l.mo55996b(ChronoField.ERA, 1);
    }
}
