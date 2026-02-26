package p315j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.time.format.D */
/* loaded from: classes2.dex */
public final class EnumC16950D {
    public static final EnumC16950D ALWAYS;
    public static final EnumC16950D EXCEEDS_PAD;
    public static final EnumC16950D NEVER;
    public static final EnumC16950D NORMAL;
    public static final EnumC16950D NOT_NEGATIVE;

    /* renamed from: a */
    public static final /* synthetic */ EnumC16950D[] f49498a;

    public static EnumC16950D valueOf(String str) {
        return (EnumC16950D) Enum.valueOf(EnumC16950D.class, str);
    }

    public static EnumC16950D[] values() {
        return (EnumC16950D[]) f49498a.clone();
    }

    static {
        EnumC16950D enumC16950D = new EnumC16950D("NORMAL", 0);
        NORMAL = enumC16950D;
        EnumC16950D enumC16950D2 = new EnumC16950D("ALWAYS", 1);
        ALWAYS = enumC16950D2;
        EnumC16950D enumC16950D3 = new EnumC16950D("NEVER", 2);
        NEVER = enumC16950D3;
        EnumC16950D enumC16950D4 = new EnumC16950D("NOT_NEGATIVE", 3);
        NOT_NEGATIVE = enumC16950D4;
        EnumC16950D enumC16950D5 = new EnumC16950D("EXCEEDS_PAD", 4);
        EXCEEDS_PAD = enumC16950D5;
        f49498a = new EnumC16950D[]{enumC16950D, enumC16950D2, enumC16950D3, enumC16950D4, enumC16950D5};
    }
}
