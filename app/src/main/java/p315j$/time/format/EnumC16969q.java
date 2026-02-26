package p315j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.time.format.q */
/* loaded from: classes2.dex */
public final class EnumC16969q implements InterfaceC16957e {
    public static final EnumC16969q INSENSITIVE;
    public static final EnumC16969q LENIENT;
    public static final EnumC16969q SENSITIVE;
    public static final EnumC16969q STRICT;

    /* renamed from: a */
    public static final /* synthetic */ EnumC16969q[] f49563a;

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    public final boolean mo56170h(C16976x c16976x, StringBuilder sb2) {
        return true;
    }

    public static EnumC16969q valueOf(String str) {
        return (EnumC16969q) Enum.valueOf(EnumC16969q.class, str);
    }

    public static EnumC16969q[] values() {
        return (EnumC16969q[]) f49563a.clone();
    }

    static {
        EnumC16969q enumC16969q = new EnumC16969q("SENSITIVE", 0);
        SENSITIVE = enumC16969q;
        EnumC16969q enumC16969q2 = new EnumC16969q("INSENSITIVE", 1);
        INSENSITIVE = enumC16969q2;
        EnumC16969q enumC16969q3 = new EnumC16969q("STRICT", 2);
        STRICT = enumC16969q3;
        EnumC16969q enumC16969q4 = new EnumC16969q("LENIENT", 3);
        LENIENT = enumC16969q4;
        f49563a = new EnumC16969q[]{enumC16969q, enumC16969q2, enumC16969q3, enumC16969q4};
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    public final int mo56171i(C16974v c16974v, CharSequence charSequence, int i11) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            c16974v.f49580b = true;
            return i11;
        }
        if (iOrdinal == 1) {
            c16974v.f49580b = false;
            return i11;
        }
        if (iOrdinal == 2) {
            c16974v.f49581c = true;
            return i11;
        }
        if (iOrdinal != 3) {
            return i11;
        }
        c16974v.f49581c = false;
        return i11;
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "ParseCaseSensitive(true)";
        }
        if (iOrdinal == 1) {
            return "ParseCaseSensitive(false)";
        }
        if (iOrdinal == 2) {
            return "ParseStrict(true)";
        }
        if (iOrdinal == 3) {
            return "ParseStrict(false)";
        }
        throw new IllegalStateException("Unreachable");
    }
}
