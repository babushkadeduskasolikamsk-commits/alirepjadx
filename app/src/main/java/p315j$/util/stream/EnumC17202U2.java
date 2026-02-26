package p315j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.U2 */
/* loaded from: classes2.dex */
public final class EnumC17202U2 {

    /* renamed from: OP */
    public static final EnumC17202U2 f50053OP;
    public static final EnumC17202U2 SPLITERATOR;
    public static final EnumC17202U2 STREAM;
    public static final EnumC17202U2 TERMINAL_OP;
    public static final EnumC17202U2 UPSTREAM_TERMINAL_OP;

    /* renamed from: a */
    public static final /* synthetic */ EnumC17202U2[] f50054a;

    public static EnumC17202U2 valueOf(String str) {
        return (EnumC17202U2) Enum.valueOf(EnumC17202U2.class, str);
    }

    public static EnumC17202U2[] values() {
        return (EnumC17202U2[]) f50054a.clone();
    }

    static {
        EnumC17202U2 enumC17202U2 = new EnumC17202U2("SPLITERATOR", 0);
        SPLITERATOR = enumC17202U2;
        EnumC17202U2 enumC17202U22 = new EnumC17202U2("STREAM", 1);
        STREAM = enumC17202U22;
        EnumC17202U2 enumC17202U23 = new EnumC17202U2("OP", 2);
        f50053OP = enumC17202U23;
        EnumC17202U2 enumC17202U24 = new EnumC17202U2("TERMINAL_OP", 3);
        TERMINAL_OP = enumC17202U24;
        EnumC17202U2 enumC17202U25 = new EnumC17202U2("UPSTREAM_TERMINAL_OP", 4);
        UPSTREAM_TERMINAL_OP = enumC17202U25;
        f50054a = new EnumC17202U2[]{enumC17202U2, enumC17202U22, enumC17202U23, enumC17202U24, enumC17202U25};
    }
}
