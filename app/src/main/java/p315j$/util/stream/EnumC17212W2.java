package p315j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.W2 */
/* loaded from: classes2.dex */
public final class EnumC17212W2 {
    public static final EnumC17212W2 DOUBLE_VALUE;
    public static final EnumC17212W2 INT_VALUE;
    public static final EnumC17212W2 LONG_VALUE;
    public static final EnumC17212W2 REFERENCE;

    /* renamed from: a */
    public static final /* synthetic */ EnumC17212W2[] f50093a;

    public static EnumC17212W2 valueOf(String str) {
        return (EnumC17212W2) Enum.valueOf(EnumC17212W2.class, str);
    }

    public static EnumC17212W2[] values() {
        return (EnumC17212W2[]) f50093a.clone();
    }

    static {
        EnumC17212W2 enumC17212W2 = new EnumC17212W2("REFERENCE", 0);
        REFERENCE = enumC17212W2;
        EnumC17212W2 enumC17212W22 = new EnumC17212W2("INT_VALUE", 1);
        INT_VALUE = enumC17212W22;
        EnumC17212W2 enumC17212W23 = new EnumC17212W2("LONG_VALUE", 2);
        LONG_VALUE = enumC17212W23;
        EnumC17212W2 enumC17212W24 = new EnumC17212W2("DOUBLE_VALUE", 3);
        DOUBLE_VALUE = enumC17212W24;
        f50093a = new EnumC17212W2[]{enumC17212W2, enumC17212W22, enumC17212W23, enumC17212W24};
    }
}
