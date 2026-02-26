package fusion.p228ds.parser.node.laimonFresh;

import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.structure.atoms.attributes.laimonFresh.LFAtomTypes;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;
import uy.AbstractC22301e;

/* loaded from: classes4.dex */
public final class LFRadioButtonNode extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f43266g;

    /* renamed from: h */
    public final AbstractC8853p.a f43267h;

    /* renamed from: i */
    public final AbstractC8853p.e f43268i;

    /* renamed from: j */
    public final InterfaceC8816f f43269j;

    /* renamed from: k */
    public final InterfaceC8816f f43270k;

    /* renamed from: l */
    public final InterfaceC8816f f43271l;

    /* renamed from: m */
    public final InterfaceC8816f f43272m;

    /* renamed from: n */
    public final InterfaceC8816f f43273n;

    /* renamed from: o */
    public final InterfaceC8816f f43274o;

    /* renamed from: p */
    public final InterfaceC8816f f43275p;

    /* renamed from: q */
    public final InterfaceC8816f f43276q;

    /* renamed from: r */
    public final InterfaceC8816f f43277r;

    /* renamed from: s */
    public final InterfaceC8816f f43278s;

    /* renamed from: t */
    public final InterfaceC8816f f43279t;

    /* renamed from: u */
    public final String f43280u;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lfusion/ds/parser/node/laimonFresh/LFRadioButtonNode$IsChecked;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Yes", "No", "ds-fusion_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class IsChecked {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ IsChecked[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final IsChecked Yes = new IsChecked("Yes", 0);

        /* renamed from: No */
        public static final IsChecked f43281No = new IsChecked("No", 1);

        /* renamed from: fusion.ds.parser.node.laimonFresh.LFRadioButtonNode$IsChecked$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final IsChecked m51461a(Object obj) {
                Long lM60512g;
                Object objValueOf = (obj == null || (lM60512g = AbstractC18807q.m60512g(obj)) == null) ? null : Integer.valueOf((int) lM60512g.longValue());
                if (objValueOf == null) {
                    objValueOf = IsChecked.f43281No;
                }
                return Intrinsics.areEqual(objValueOf, (Object) 0) ? IsChecked.f43281No : Intrinsics.areEqual(objValueOf, (Object) 1) ? IsChecked.Yes : IsChecked.f43281No;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ IsChecked[] $values() {
            return new IsChecked[]{Yes, f43281No};
        }

        static {
            IsChecked[] isCheckedArr$values = $values();
            $VALUES = isCheckedArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(isCheckedArr$values);
            INSTANCE = new Companion(null);
        }

        private IsChecked(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<IsChecked> getEntries() {
            return $ENTRIES;
        }

        public static IsChecked valueOf(String str) {
            return (IsChecked) Enum.valueOf(IsChecked.class, str);
        }

        public static IsChecked[] values() {
            return (IsChecked[]) $VALUES.clone();
        }
    }

    /* renamed from: fusion.ds.parser.node.laimonFresh.LFRadioButtonNode$a */
    public static final class C14624a {

        /* renamed from: k */
        public static final a f43282k = new a(null);

        /* renamed from: a */
        public final long f43283a;

        /* renamed from: b */
        public final Long f43284b;

        /* renamed from: c */
        public final Long f43285c;

        /* renamed from: d */
        public final Long f43286d;

        /* renamed from: e */
        public final Long f43287e;

        /* renamed from: f */
        public final AbstractC22301e.b f43288f;

        /* renamed from: g */
        public final AbstractC22301e.b f43289g;

        /* renamed from: h */
        public final Long f43290h;

        /* renamed from: i */
        public final Long f43291i;

        /* renamed from: j */
        public final Long f43292j;

        /* renamed from: fusion.ds.parser.node.laimonFresh.LFRadioButtonNode$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: c */
            public static final Object m51471c(Map map, Object obj) {
                Object obj2 = map.get(LFAtomTypes.f43413d.m51554h().m51605y(obj));
                if (obj2 != null) {
                    return AbstractC18807q.m60518m(obj2);
                }
                return null;
            }

            /* renamed from: a */
            public final List m51472a(Object obj) {
                C14624a c14624aM51473b;
                List list = obj instanceof List ? (List) obj : null;
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    Map map = obj2 instanceof Map ? (Map) obj2 : null;
                    if (map != null && (c14624aM51473b = m51473b(map)) != null) {
                        arrayList.add(c14624aM51473b);
                    }
                }
                return arrayList;
            }

            /* renamed from: b */
            public final C14624a m51473b(Map map) {
                Long lM60512g = AbstractC18807q.m60512g(CollectionsKt.firstOrNull(map.keySet()));
                if (lM60512g == null) {
                    return null;
                }
                long jLongValue = lM60512g.longValue();
                Object objFirstOrNull = CollectionsKt.firstOrNull(map.values());
                Map map2 = objFirstOrNull instanceof Map ? (Map) objFirstOrNull : null;
                if (map2 == null) {
                    return null;
                }
                AtomTypes atomTypes = AtomTypes.f27163d;
                Object objM51471c = m51471c(map2, atomTypes.m32989u().m65721k());
                LFAtomTypes lFAtomTypes = LFAtomTypes.f43413d;
                Object objM51471c2 = m51471c(map2, lFAtomTypes.m51554h().m51594n());
                Object objM51471c3 = m51471c(map2, atomTypes.m32989u().m65723m());
                Object objM51471c4 = m51471c(map2, lFAtomTypes.m51554h().m51595o());
                Object objM51471c5 = m51471c(map2, atomTypes.m32989u().m65726p());
                Object objM51471c6 = m51471c(map2, lFAtomTypes.m51554h().m51596p());
                Object objM51471c7 = m51471c(map2, lFAtomTypes.m51554h().m51600t());
                Object objM51471c8 = m51471c(map2, lFAtomTypes.m51554h().m51602v());
                Object objM51471c9 = m51471c(map2, lFAtomTypes.m51554h().m51591k());
                ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
                return new C14624a(jLongValue, c8855a.m33477a(objM51471c), c8855a.m33477a(objM51471c2), c8855a.m33477a(objM51471c3), c8855a.m33477a(objM51471c4), c8855a.m33479c(objM51471c5), c8855a.m33479c(objM51471c6), c8855a.m33477a(objM51471c7), c8855a.m33477a(objM51471c8), c8855a.m33477a(objM51471c9));
            }

            public a() {
            }
        }

        public C14624a(long j11, Long l11, Long l12, Long l13, Long l14, AbstractC22301e.b bVar, AbstractC22301e.b bVar2, Long l15, Long l16, Long l17) {
            this.f43283a = j11;
            this.f43284b = l11;
            this.f43285c = l12;
            this.f43286d = l13;
            this.f43287e = l14;
            this.f43288f = bVar;
            this.f43289g = bVar2;
            this.f43290h = l15;
            this.f43291i = l16;
            this.f43292j = l17;
        }

        /* renamed from: a */
        public final Long m51462a() {
            return this.f43284b;
        }

        /* renamed from: b */
        public final Long m51463b() {
            return this.f43286d;
        }

        /* renamed from: c */
        public final Long m51464c() {
            return this.f43292j;
        }

        /* renamed from: d */
        public final Long m51465d() {
            return this.f43285c;
        }

        /* renamed from: e */
        public final Long m51466e() {
            return this.f43287e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C14624a)) {
                return false;
            }
            C14624a c14624a = (C14624a) obj;
            return this.f43283a == c14624a.f43283a && Intrinsics.areEqual(this.f43284b, c14624a.f43284b) && Intrinsics.areEqual(this.f43285c, c14624a.f43285c) && Intrinsics.areEqual(this.f43286d, c14624a.f43286d) && Intrinsics.areEqual(this.f43287e, c14624a.f43287e) && Intrinsics.areEqual(this.f43288f, c14624a.f43288f) && Intrinsics.areEqual(this.f43289g, c14624a.f43289g) && Intrinsics.areEqual(this.f43290h, c14624a.f43290h) && Intrinsics.areEqual(this.f43291i, c14624a.f43291i) && Intrinsics.areEqual(this.f43292j, c14624a.f43292j);
        }

        /* renamed from: f */
        public final AbstractC22301e.b m51467f() {
            return this.f43289g;
        }

        /* renamed from: g */
        public final Long m51468g() {
            return this.f43290h;
        }

        /* renamed from: h */
        public final long m51469h() {
            return this.f43283a;
        }

        public int hashCode() {
            int iM126a = AbstractC0051k.m126a(this.f43283a) * 31;
            Long l11 = this.f43284b;
            int iHashCode = (iM126a + (l11 == null ? 0 : l11.hashCode())) * 31;
            Long l12 = this.f43285c;
            int iHashCode2 = (iHashCode + (l12 == null ? 0 : l12.hashCode())) * 31;
            Long l13 = this.f43286d;
            int iHashCode3 = (iHashCode2 + (l13 == null ? 0 : l13.hashCode())) * 31;
            Long l14 = this.f43287e;
            int iHashCode4 = (iHashCode3 + (l14 == null ? 0 : l14.hashCode())) * 31;
            AbstractC22301e.b bVar = this.f43288f;
            int iHashCode5 = (iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31;
            AbstractC22301e.b bVar2 = this.f43289g;
            int iHashCode6 = (iHashCode5 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
            Long l15 = this.f43290h;
            int iHashCode7 = (iHashCode6 + (l15 == null ? 0 : l15.hashCode())) * 31;
            Long l16 = this.f43291i;
            int iHashCode8 = (iHashCode7 + (l16 == null ? 0 : l16.hashCode())) * 31;
            Long l17 = this.f43292j;
            return iHashCode8 + (l17 != null ? l17.hashCode() : 0);
        }

        /* renamed from: i */
        public final Long m51470i() {
            return this.f43291i;
        }

        public String toString() {
            return "StatePalette(stateMask=" + this.f43283a + ", backgroundColor=" + this.f43284b + ", iconBackgroundColor=" + this.f43285c + ", borderColor=" + this.f43286d + ", iconBorderColor=" + this.f43287e + ", borderWidth=" + this.f43288f + ", iconBorderWidth=" + this.f43289g + ", iconTint=" + this.f43290h + ", titleColor=" + this.f43291i + ", descriptionColor=" + this.f43292j + ")";
        }
    }

    public LFRadioButtonNode(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f title, InterfaceC8816f titleConfig, InterfaceC8816f description, InterfaceC8816f descriptionConfig, InterfaceC8816f iconCornerRadius, InterfaceC8816f isRightSideIcon, InterfaceC8816f iconSize, InterfaceC8816f iconInset, InterfaceC8816f iconAsset, InterfaceC8816f isChecked, InterfaceC8816f statePalettes) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleConfig, "titleConfig");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(descriptionConfig, "descriptionConfig");
        Intrinsics.checkNotNullParameter(iconCornerRadius, "iconCornerRadius");
        Intrinsics.checkNotNullParameter(isRightSideIcon, "isRightSideIcon");
        Intrinsics.checkNotNullParameter(iconSize, "iconSize");
        Intrinsics.checkNotNullParameter(iconInset, "iconInset");
        Intrinsics.checkNotNullParameter(iconAsset, "iconAsset");
        Intrinsics.checkNotNullParameter(isChecked, "isChecked");
        Intrinsics.checkNotNullParameter(statePalettes, "statePalettes");
        this.f43266g = viewAttributes;
        this.f43267h = layoutAttributes;
        this.f43268i = tapAttributes;
        this.f43269j = title;
        this.f43270k = titleConfig;
        this.f43271l = description;
        this.f43272m = descriptionConfig;
        this.f43273n = iconCornerRadius;
        this.f43274o = isRightSideIcon;
        this.f43275p = iconSize;
        this.f43276q = iconInset;
        this.f43277r = iconAsset;
        this.f43278s = isChecked;
        this.f43279t = statePalettes;
        this.f43280u = "LFRadioButton";
    }

    /* renamed from: B */
    public final InterfaceC8816f m51450B() {
        return this.f43271l;
    }

    /* renamed from: C */
    public final InterfaceC8816f m51451C() {
        return this.f43272m;
    }

    /* renamed from: D */
    public final InterfaceC8816f m51452D() {
        return this.f43277r;
    }

    /* renamed from: E */
    public final InterfaceC8816f m51453E() {
        return this.f43273n;
    }

    /* renamed from: F */
    public final InterfaceC8816f m51454F() {
        return this.f43276q;
    }

    /* renamed from: G */
    public final InterfaceC8816f m51455G() {
        return this.f43275p;
    }

    /* renamed from: H */
    public final InterfaceC8816f m51456H() {
        return this.f43279t;
    }

    /* renamed from: I */
    public final InterfaceC8816f m51457I() {
        return this.f43269j;
    }

    /* renamed from: J */
    public final InterfaceC8816f m51458J() {
        return this.f43270k;
    }

    /* renamed from: K */
    public final InterfaceC8816f m51459K() {
        return this.f43278s;
    }

    /* renamed from: L */
    public final InterfaceC8816f m51460L() {
        return this.f43274o;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43280u;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LFRadioButtonNode)) {
            return false;
        }
        LFRadioButtonNode lFRadioButtonNode = (LFRadioButtonNode) obj;
        return Intrinsics.areEqual(this.f43266g, lFRadioButtonNode.f43266g) && Intrinsics.areEqual(this.f43267h, lFRadioButtonNode.f43267h) && Intrinsics.areEqual(this.f43268i, lFRadioButtonNode.f43268i) && Intrinsics.areEqual(this.f43269j, lFRadioButtonNode.f43269j) && Intrinsics.areEqual(this.f43270k, lFRadioButtonNode.f43270k) && Intrinsics.areEqual(this.f43271l, lFRadioButtonNode.f43271l) && Intrinsics.areEqual(this.f43272m, lFRadioButtonNode.f43272m) && Intrinsics.areEqual(this.f43273n, lFRadioButtonNode.f43273n) && Intrinsics.areEqual(this.f43274o, lFRadioButtonNode.f43274o) && Intrinsics.areEqual(this.f43275p, lFRadioButtonNode.f43275p) && Intrinsics.areEqual(this.f43276q, lFRadioButtonNode.f43276q) && Intrinsics.areEqual(this.f43277r, lFRadioButtonNode.f43277r) && Intrinsics.areEqual(this.f43278s, lFRadioButtonNode.f43278s) && Intrinsics.areEqual(this.f43279t, lFRadioButtonNode.f43279t);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.f43266g.hashCode() * 31) + this.f43267h.hashCode()) * 31) + this.f43268i.hashCode()) * 31) + this.f43269j.hashCode()) * 31) + this.f43270k.hashCode()) * 31) + this.f43271l.hashCode()) * 31) + this.f43272m.hashCode()) * 31) + this.f43273n.hashCode()) * 31) + this.f43274o.hashCode()) * 31) + this.f43275p.hashCode()) * 31) + this.f43276q.hashCode()) * 31) + this.f43277r.hashCode()) * 31) + this.f43278s.hashCode()) * 31) + this.f43279t.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f43267h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f43268i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f43266g;
    }

    public String toString() {
        return "LFRadioButtonNode(viewAttributes=" + this.f43266g + ", layoutAttributes=" + this.f43267h + ", tapAttributes=" + this.f43268i + ", title=" + this.f43269j + ", titleConfig=" + this.f43270k + ", description=" + this.f43271l + ", descriptionConfig=" + this.f43272m + ", iconCornerRadius=" + this.f43273n + ", isRightSideIcon=" + this.f43274o + ", iconSize=" + this.f43275p + ", iconInset=" + this.f43276q + ", iconAsset=" + this.f43277r + ", isChecked=" + this.f43278s + ", statePalettes=" + this.f43279t + ")";
    }
}
