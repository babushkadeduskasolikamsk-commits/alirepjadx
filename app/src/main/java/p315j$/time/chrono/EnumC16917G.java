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
/* renamed from: j$.time.chrono.G */
/* loaded from: classes2.dex */
public final class EnumC16917G implements InterfaceC16928k {

    /* renamed from: BE */
    public static final EnumC16917G f49427BE;
    public static final EnumC16917G BEFORE_BE;

    /* renamed from: a */
    public static final /* synthetic */ EnumC16917G[] f49428a;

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

    public static EnumC16917G valueOf(String str) {
        return (EnumC16917G) Enum.valueOf(EnumC16917G.class, str);
    }

    public static EnumC16917G[] values() {
        return (EnumC16917G[]) f49428a.clone();
    }

    static {
        EnumC16917G enumC16917G = new EnumC16917G("BEFORE_BE", 0);
        BEFORE_BE = enumC16917G;
        EnumC16917G enumC16917G2 = new EnumC16917G("BE", 1);
        f49427BE = enumC16917G2;
        f49428a = new EnumC16917G[]{enumC16917G, enumC16917G2};
    }

    @Override // p315j$.time.chrono.InterfaceC16928k
    public final int getValue() {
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
