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
/* renamed from: j$.time.chrono.A */
/* loaded from: classes2.dex */
public final class EnumC16911A implements InterfaceC16928k {
    public static final EnumC16911A BEFORE_ROC;
    public static final EnumC16911A ROC;

    /* renamed from: a */
    public static final /* synthetic */ EnumC16911A[] f49420a;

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

    public static EnumC16911A valueOf(String str) {
        return (EnumC16911A) Enum.valueOf(EnumC16911A.class, str);
    }

    public static EnumC16911A[] values() {
        return (EnumC16911A[]) f49420a.clone();
    }

    static {
        EnumC16911A enumC16911A = new EnumC16911A("BEFORE_ROC", 0);
        BEFORE_ROC = enumC16911A;
        EnumC16911A enumC16911A2 = new EnumC16911A("ROC", 1);
        ROC = enumC16911A2;
        f49420a = new EnumC16911A[]{enumC16911A, enumC16911A2};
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
