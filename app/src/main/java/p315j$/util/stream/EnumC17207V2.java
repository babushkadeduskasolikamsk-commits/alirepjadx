package p315j$.util.stream;

import java.util.EnumMap;
import java.util.Map;
import p315j$.util.Map;
import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DISTINCT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: j$.util.stream.V2 */
/* loaded from: classes2.dex */
public final class EnumC17207V2 {
    public static final EnumC17207V2 DISTINCT;
    public static final EnumC17207V2 ORDERED;
    public static final EnumC17207V2 SHORT_CIRCUIT;
    public static final EnumC17207V2 SIZED;
    public static final EnumC17207V2 SORTED;

    /* renamed from: f */
    public static final int f50065f;

    /* renamed from: g */
    public static final int f50066g;

    /* renamed from: h */
    public static final int f50067h;

    /* renamed from: i */
    public static final int f50068i;

    /* renamed from: j */
    public static final int f50069j;

    /* renamed from: k */
    public static final int f50070k;

    /* renamed from: l */
    public static final int f50071l;

    /* renamed from: m */
    public static final int f50072m;

    /* renamed from: n */
    public static final int f50073n;

    /* renamed from: o */
    public static final int f50074o;

    /* renamed from: p */
    public static final int f50075p;

    /* renamed from: q */
    public static final int f50076q;

    /* renamed from: r */
    public static final int f50077r;

    /* renamed from: s */
    public static final int f50078s;

    /* renamed from: t */
    public static final int f50079t;

    /* renamed from: u */
    public static final int f50080u;

    /* renamed from: v */
    public static final /* synthetic */ EnumC17207V2[] f50081v;

    /* renamed from: a */
    public final Map f50082a;

    /* renamed from: b */
    public final int f50083b;

    /* renamed from: c */
    public final int f50084c;

    /* renamed from: d */
    public final int f50085d;

    /* renamed from: e */
    public final int f50086e;

    public static EnumC17207V2 valueOf(String str) {
        return (EnumC17207V2) Enum.valueOf(EnumC17207V2.class, str);
    }

    public static EnumC17207V2[] values() {
        return (EnumC17207V2[]) f50081v.clone();
    }

    static {
        EnumC17202U2 enumC17202U2 = EnumC17202U2.SPLITERATOR;
        C17086g c17086gM56427w = m56427w(enumC17202U2);
        EnumC17202U2 enumC17202U22 = EnumC17202U2.STREAM;
        c17086gM56427w.m56327a(enumC17202U22);
        EnumC17202U2 enumC17202U23 = EnumC17202U2.f50053OP;
        ((EnumMap) ((Map) c17086gM56427w.f49869b)).put((EnumMap) enumC17202U23, (EnumC17202U2) 3);
        EnumC17207V2 enumC17207V2 = new EnumC17207V2("DISTINCT", 0, 0, c17086gM56427w);
        DISTINCT = enumC17207V2;
        C17086g c17086gM56427w2 = m56427w(enumC17202U2);
        c17086gM56427w2.m56327a(enumC17202U22);
        ((EnumMap) ((Map) c17086gM56427w2.f49869b)).put((EnumMap) enumC17202U23, (EnumC17202U2) 3);
        EnumC17207V2 enumC17207V22 = new EnumC17207V2("SORTED", 1, 1, c17086gM56427w2);
        SORTED = enumC17207V22;
        C17086g c17086gM56427w3 = m56427w(enumC17202U2);
        c17086gM56427w3.m56327a(enumC17202U22);
        ((EnumMap) ((Map) c17086gM56427w3.f49869b)).put((EnumMap) enumC17202U23, (EnumC17202U2) 3);
        EnumC17202U2 enumC17202U24 = EnumC17202U2.TERMINAL_OP;
        ((EnumMap) ((Map) c17086gM56427w3.f49869b)).put((EnumMap) enumC17202U24, (EnumC17202U2) 2);
        EnumC17202U2 enumC17202U25 = EnumC17202U2.UPSTREAM_TERMINAL_OP;
        ((EnumMap) ((Map) c17086gM56427w3.f49869b)).put((EnumMap) enumC17202U25, (EnumC17202U2) 2);
        EnumC17207V2 enumC17207V23 = new EnumC17207V2("ORDERED", 2, 2, c17086gM56427w3);
        ORDERED = enumC17207V23;
        C17086g c17086gM56427w4 = m56427w(enumC17202U2);
        c17086gM56427w4.m56327a(enumC17202U22);
        ((EnumMap) ((Map) c17086gM56427w4.f49869b)).put((EnumMap) enumC17202U23, (EnumC17202U2) 2);
        EnumC17207V2 enumC17207V24 = new EnumC17207V2("SIZED", 3, 3, c17086gM56427w4);
        SIZED = enumC17207V24;
        C17086g c17086gM56427w5 = m56427w(enumC17202U23);
        c17086gM56427w5.m56327a(enumC17202U24);
        int i11 = 0;
        EnumC17207V2 enumC17207V25 = new EnumC17207V2("SHORT_CIRCUIT", 4, 12, c17086gM56427w5);
        SHORT_CIRCUIT = enumC17207V25;
        f50081v = new EnumC17207V2[]{enumC17207V2, enumC17207V22, enumC17207V23, enumC17207V24, enumC17207V25};
        f50065f = m56425i(enumC17202U2);
        f50066g = m56425i(enumC17202U22);
        f50067h = m56425i(enumC17202U23);
        m56425i(enumC17202U24);
        m56425i(enumC17202U25);
        for (EnumC17207V2 enumC17207V26 : values()) {
            i11 |= enumC17207V26.f50086e;
        }
        f50068i = i11;
        int i12 = f50066g;
        f50069j = i12;
        int i13 = i12 << 1;
        f50070k = i13;
        f50071l = i12 | i13;
        EnumC17207V2 enumC17207V27 = DISTINCT;
        f50072m = enumC17207V27.f50084c;
        f50073n = enumC17207V27.f50085d;
        EnumC17207V2 enumC17207V28 = SORTED;
        f50074o = enumC17207V28.f50084c;
        f50075p = enumC17207V28.f50085d;
        EnumC17207V2 enumC17207V29 = ORDERED;
        f50076q = enumC17207V29.f50084c;
        f50077r = enumC17207V29.f50085d;
        EnumC17207V2 enumC17207V210 = SIZED;
        f50078s = enumC17207V210.f50084c;
        f50079t = enumC17207V210.f50085d;
        f50080u = SHORT_CIRCUIT.f50084c;
    }

    /* renamed from: w */
    public static C17086g m56427w(EnumC17202U2 enumC17202U2) {
        C17086g c17086g = new C17086g(new EnumMap(EnumC17202U2.class), 8);
        c17086g.m56327a(enumC17202U2);
        return c17086g;
    }

    public EnumC17207V2(String str, int i11, int i12, C17086g c17086g) {
        for (EnumC17202U2 enumC17202U2 : EnumC17202U2.values()) {
            Map.EL.putIfAbsent((java.util.Map) c17086g.f49869b, enumC17202U2, 0);
        }
        this.f50082a = (java.util.Map) c17086g.f49869b;
        int i13 = i12 * 2;
        this.f50083b = i13;
        this.f50084c = 1 << i13;
        this.f50085d = 2 << i13;
        this.f50086e = 3 << i13;
    }

    /* renamed from: m */
    public final boolean m56428m(int i11) {
        return (i11 & this.f50086e) == this.f50084c;
    }

    /* renamed from: i */
    public static int m56425i(EnumC17202U2 enumC17202U2) {
        int iIntValue = 0;
        for (EnumC17207V2 enumC17207V2 : values()) {
            iIntValue |= ((Integer) enumC17207V2.f50082a.get(enumC17202U2)).intValue() << enumC17207V2.f50083b;
        }
        return iIntValue;
    }

    /* renamed from: h */
    public static int m56424h(int i11, int i12) {
        int i13;
        if (i11 == 0) {
            i13 = f50068i;
        } else {
            i13 = ~(((f50069j & i11) << 1) | i11 | ((f50070k & i11) >> 1));
        }
        return i11 | (i12 & i13);
    }

    /* renamed from: j */
    public static int m56426j(Spliterator spliterator) {
        int iCharacteristics = spliterator.characteristics();
        int i11 = iCharacteristics & 4;
        int i12 = f50065f;
        return (i11 == 0 || spliterator.getComparator() == null) ? iCharacteristics & i12 : iCharacteristics & i12 & (-5);
    }
}
