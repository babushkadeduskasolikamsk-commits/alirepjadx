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
import kotlin.text.StringsKt;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;

/* loaded from: classes4.dex */
public final class LFCheckboxNode extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f43245g;

    /* renamed from: h */
    public final AbstractC8853p.a f43246h;

    /* renamed from: i */
    public final AbstractC8853p.e f43247i;

    /* renamed from: j */
    public final InterfaceC8816f f43248j;

    /* renamed from: k */
    public final InterfaceC8816f f43249k;

    /* renamed from: l */
    public final InterfaceC8816f f43250l;

    /* renamed from: m */
    public final InterfaceC8816f f43251m;

    /* renamed from: n */
    public final InterfaceC8816f f43252n;

    /* renamed from: o */
    public final InterfaceC8816f f43253o;

    /* renamed from: p */
    public final InterfaceC8816f f43254p;

    /* renamed from: q */
    public final String f43255q;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lfusion/ds/parser/node/laimonFresh/LFCheckboxNode$IsChecked;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Yes", "No", "Partly", "ds-fusion_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class IsChecked {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ IsChecked[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final IsChecked Yes = new IsChecked("Yes", 0);

        /* renamed from: No */
        public static final IsChecked f43256No = new IsChecked("No", 1);
        public static final IsChecked Partly = new IsChecked("Partly", 2);

        /* renamed from: fusion.ds.parser.node.laimonFresh.LFCheckboxNode$IsChecked$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final IsChecked m51438a(Object obj) {
                Object objM60518m;
                String string;
                Object intOrNull = (obj == null || (objM60518m = AbstractC18807q.m60518m(obj)) == null || (string = objM60518m.toString()) == null) ? null : StringsKt.toIntOrNull(string);
                if (intOrNull == null) {
                    intOrNull = IsChecked.f43256No;
                }
                return Intrinsics.areEqual(intOrNull, (Object) 0) ? IsChecked.f43256No : Intrinsics.areEqual(intOrNull, (Object) 1) ? IsChecked.Yes : Intrinsics.areEqual(intOrNull, (Object) 2) ? IsChecked.Partly : IsChecked.f43256No;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ IsChecked[] $values() {
            return new IsChecked[]{Yes, f43256No, Partly};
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

    /* renamed from: fusion.ds.parser.node.laimonFresh.LFCheckboxNode$a */
    public static final class C14622a {

        /* renamed from: i */
        public static final a f43257i = new a(null);

        /* renamed from: a */
        public final long f43258a;

        /* renamed from: b */
        public final Long f43259b;

        /* renamed from: c */
        public final Long f43260c;

        /* renamed from: d */
        public final Long f43261d;

        /* renamed from: e */
        public final String f43262e;

        /* renamed from: f */
        public final Long f43263f;

        /* renamed from: g */
        public final Long f43264g;

        /* renamed from: h */
        public final Long f43265h;

        /* renamed from: fusion.ds.parser.node.laimonFresh.LFCheckboxNode$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: c */
            public static final Object m51447c(Map map, Object obj) {
                Object obj2 = map.get(LFAtomTypes.f43413d.m51551e().m51579u(obj));
                if (obj2 != null) {
                    return AbstractC18807q.m60518m(obj2);
                }
                return null;
            }

            /* renamed from: a */
            public final List m51448a(Object obj) {
                C14622a c14622aM51449b;
                List list = obj instanceof List ? (List) obj : null;
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    Map map = obj2 instanceof Map ? (Map) obj2 : null;
                    if (map != null && (c14622aM51449b = m51449b(map)) != null) {
                        arrayList.add(c14622aM51449b);
                    }
                }
                return arrayList;
            }

            /* renamed from: b */
            public final C14622a m51449b(Map map) {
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
                LFAtomTypes lFAtomTypes = LFAtomTypes.f43413d;
                Object objM51447c = m51447c(map2, lFAtomTypes.m51551e().m51571m());
                Object objM51447c2 = m51447c(map2, lFAtomTypes.m51551e().m51572n());
                Object objM51447c3 = m51447c(map2, "icon_tint");
                Object objM51447c4 = m51447c(map2, "icon_asset");
                String str = objM51447c4 instanceof String ? (String) objM51447c4 : null;
                Object objM51447c5 = m51447c(map2, lFAtomTypes.m51551e().m51575q());
                Object objM51447c6 = m51447c(map2, lFAtomTypes.m51551e().m51569k());
                Object objM51447c7 = m51447c(map2, AtomTypes.f27163d.m32989u().m65721k());
                ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
                return new C14622a(jLongValue, c8855a.m33477a(objM51447c), c8855a.m33477a(objM51447c2), c8855a.m33477a(objM51447c3), str, c8855a.m33477a(objM51447c5), c8855a.m33477a(objM51447c6), c8855a.m33477a(objM51447c7));
            }

            public a() {
            }
        }

        public C14622a(long j11, Long l11, Long l12, Long l13, String str, Long l14, Long l15, Long l16) {
            this.f43258a = j11;
            this.f43259b = l11;
            this.f43260c = l12;
            this.f43261d = l13;
            this.f43262e = str;
            this.f43263f = l14;
            this.f43264g = l15;
            this.f43265h = l16;
        }

        /* renamed from: a */
        public final Long m51439a() {
            return this.f43265h;
        }

        /* renamed from: b */
        public final Long m51440b() {
            return this.f43264g;
        }

        /* renamed from: c */
        public final String m51441c() {
            return this.f43262e;
        }

        /* renamed from: d */
        public final Long m51442d() {
            return this.f43259b;
        }

        /* renamed from: e */
        public final Long m51443e() {
            return this.f43260c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C14622a)) {
                return false;
            }
            C14622a c14622a = (C14622a) obj;
            return this.f43258a == c14622a.f43258a && Intrinsics.areEqual(this.f43259b, c14622a.f43259b) && Intrinsics.areEqual(this.f43260c, c14622a.f43260c) && Intrinsics.areEqual(this.f43261d, c14622a.f43261d) && Intrinsics.areEqual(this.f43262e, c14622a.f43262e) && Intrinsics.areEqual(this.f43263f, c14622a.f43263f) && Intrinsics.areEqual(this.f43264g, c14622a.f43264g) && Intrinsics.areEqual(this.f43265h, c14622a.f43265h);
        }

        /* renamed from: f */
        public final Long m51444f() {
            return this.f43261d;
        }

        /* renamed from: g */
        public final long m51445g() {
            return this.f43258a;
        }

        /* renamed from: h */
        public final Long m51446h() {
            return this.f43263f;
        }

        public int hashCode() {
            int iM126a = AbstractC0051k.m126a(this.f43258a) * 31;
            Long l11 = this.f43259b;
            int iHashCode = (iM126a + (l11 == null ? 0 : l11.hashCode())) * 31;
            Long l12 = this.f43260c;
            int iHashCode2 = (iHashCode + (l12 == null ? 0 : l12.hashCode())) * 31;
            Long l13 = this.f43261d;
            int iHashCode3 = (iHashCode2 + (l13 == null ? 0 : l13.hashCode())) * 31;
            String str = this.f43262e;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            Long l14 = this.f43263f;
            int iHashCode5 = (iHashCode4 + (l14 == null ? 0 : l14.hashCode())) * 31;
            Long l15 = this.f43264g;
            int iHashCode6 = (iHashCode5 + (l15 == null ? 0 : l15.hashCode())) * 31;
            Long l16 = this.f43265h;
            return iHashCode6 + (l16 != null ? l16.hashCode() : 0);
        }

        public String toString() {
            return "StatePalette(stateMask=" + this.f43258a + ", iconBackgroundColor=" + this.f43259b + ", iconBorderColor=" + this.f43260c + ", iconTint=" + this.f43261d + ", iconAsset=" + this.f43262e + ", titleColor=" + this.f43263f + ", descriptionColor=" + this.f43264g + ", backgroundColor=" + this.f43265h + ")";
        }
    }

    public LFCheckboxNode(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f title, InterfaceC8816f titleConfig, InterfaceC8816f description, InterfaceC8816f descriptionConfig, InterfaceC8816f statePalettes, InterfaceC8816f isChecked, InterfaceC8816f isRightSideIcon) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleConfig, "titleConfig");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(descriptionConfig, "descriptionConfig");
        Intrinsics.checkNotNullParameter(statePalettes, "statePalettes");
        Intrinsics.checkNotNullParameter(isChecked, "isChecked");
        Intrinsics.checkNotNullParameter(isRightSideIcon, "isRightSideIcon");
        this.f43245g = viewAttributes;
        this.f43246h = layoutAttributes;
        this.f43247i = tapAttributes;
        this.f43248j = title;
        this.f43249k = titleConfig;
        this.f43250l = description;
        this.f43251m = descriptionConfig;
        this.f43252n = statePalettes;
        this.f43253o = isChecked;
        this.f43254p = isRightSideIcon;
        this.f43255q = "LFCheckbox";
    }

    /* renamed from: B */
    public final InterfaceC8816f m51431B() {
        return this.f43250l;
    }

    /* renamed from: C */
    public final InterfaceC8816f m51432C() {
        return this.f43251m;
    }

    /* renamed from: D */
    public final InterfaceC8816f m51433D() {
        return this.f43252n;
    }

    /* renamed from: E */
    public final InterfaceC8816f m51434E() {
        return this.f43248j;
    }

    /* renamed from: F */
    public final InterfaceC8816f m51435F() {
        return this.f43249k;
    }

    /* renamed from: G */
    public final InterfaceC8816f m51436G() {
        return this.f43253o;
    }

    /* renamed from: H */
    public final InterfaceC8816f m51437H() {
        return this.f43254p;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43255q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LFCheckboxNode)) {
            return false;
        }
        LFCheckboxNode lFCheckboxNode = (LFCheckboxNode) obj;
        return Intrinsics.areEqual(this.f43245g, lFCheckboxNode.f43245g) && Intrinsics.areEqual(this.f43246h, lFCheckboxNode.f43246h) && Intrinsics.areEqual(this.f43247i, lFCheckboxNode.f43247i) && Intrinsics.areEqual(this.f43248j, lFCheckboxNode.f43248j) && Intrinsics.areEqual(this.f43249k, lFCheckboxNode.f43249k) && Intrinsics.areEqual(this.f43250l, lFCheckboxNode.f43250l) && Intrinsics.areEqual(this.f43251m, lFCheckboxNode.f43251m) && Intrinsics.areEqual(this.f43252n, lFCheckboxNode.f43252n) && Intrinsics.areEqual(this.f43253o, lFCheckboxNode.f43253o) && Intrinsics.areEqual(this.f43254p, lFCheckboxNode.f43254p);
    }

    public int hashCode() {
        return (((((((((((((((((this.f43245g.hashCode() * 31) + this.f43246h.hashCode()) * 31) + this.f43247i.hashCode()) * 31) + this.f43248j.hashCode()) * 31) + this.f43249k.hashCode()) * 31) + this.f43250l.hashCode()) * 31) + this.f43251m.hashCode()) * 31) + this.f43252n.hashCode()) * 31) + this.f43253o.hashCode()) * 31) + this.f43254p.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f43246h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f43247i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f43245g;
    }

    public String toString() {
        return "LFCheckboxNode(viewAttributes=" + this.f43245g + ", layoutAttributes=" + this.f43246h + ", tapAttributes=" + this.f43247i + ", title=" + this.f43248j + ", titleConfig=" + this.f43249k + ", description=" + this.f43250l + ", descriptionConfig=" + this.f43251m + ", statePalettes=" + this.f43252n + ", isChecked=" + this.f43253o + ", isRightSideIcon=" + this.f43254p + ")";
    }
}
