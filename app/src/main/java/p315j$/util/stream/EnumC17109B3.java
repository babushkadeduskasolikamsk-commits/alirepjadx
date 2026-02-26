package p315j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.B3 */
/* loaded from: classes2.dex */
public final class EnumC17109B3 {
    public static final EnumC17109B3 MAYBE_MORE;
    public static final EnumC17109B3 NO_MORE;
    public static final EnumC17109B3 UNLIMITED;

    /* renamed from: a */
    public static final /* synthetic */ EnumC17109B3[] f49903a;

    static {
        EnumC17109B3 enumC17109B3 = new EnumC17109B3("NO_MORE", 0);
        NO_MORE = enumC17109B3;
        EnumC17109B3 enumC17109B32 = new EnumC17109B3("MAYBE_MORE", 1);
        MAYBE_MORE = enumC17109B32;
        EnumC17109B3 enumC17109B33 = new EnumC17109B3("UNLIMITED", 2);
        UNLIMITED = enumC17109B33;
        f49903a = new EnumC17109B3[]{enumC17109B3, enumC17109B32, enumC17109B33};
    }

    public static EnumC17109B3 valueOf(String str) {
        return (EnumC17109B3) Enum.valueOf(EnumC17109B3.class, str);
    }

    public static EnumC17109B3[] values() {
        return (EnumC17109B3[]) f49903a.clone();
    }
}
