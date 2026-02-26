package p315j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.g */
/* loaded from: classes2.dex */
public final class EnumC17260g {
    public static final EnumC17260g CONCURRENT;
    public static final EnumC17260g IDENTITY_FINISH;
    public static final EnumC17260g UNORDERED;

    /* renamed from: a */
    public static final /* synthetic */ EnumC17260g[] f50163a;

    public static EnumC17260g valueOf(String str) {
        return (EnumC17260g) Enum.valueOf(EnumC17260g.class, str);
    }

    public static EnumC17260g[] values() {
        return (EnumC17260g[]) f50163a.clone();
    }

    static {
        EnumC17260g enumC17260g = new EnumC17260g("CONCURRENT", 0);
        CONCURRENT = enumC17260g;
        EnumC17260g enumC17260g2 = new EnumC17260g("UNORDERED", 1);
        UNORDERED = enumC17260g2;
        EnumC17260g enumC17260g3 = new EnumC17260g("IDENTITY_FINISH", 2);
        IDENTITY_FINISH = enumC17260g3;
        f50163a = new EnumC17260g[]{enumC17260g, enumC17260g2, enumC17260g3};
    }
}
