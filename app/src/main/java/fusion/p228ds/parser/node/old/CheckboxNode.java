package fusion.p228ds.parser.node.old;

import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.structure.atoms.DSAtomTypes;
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
public final class CheckboxNode extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f43293g;

    /* renamed from: h */
    public final AbstractC8853p.a f43294h;

    /* renamed from: i */
    public final AbstractC8853p.e f43295i;

    /* renamed from: j */
    public final InterfaceC8816f f43296j;

    /* renamed from: k */
    public final InterfaceC8816f f43297k;

    /* renamed from: l */
    public final String f43298l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lfusion/ds/parser/node/old/CheckboxNode$IsChecked;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Yes", "No", "Partly", "ds-fusion_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class IsChecked {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ IsChecked[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final IsChecked Yes = new IsChecked("Yes", 0);

        /* renamed from: No */
        public static final IsChecked f43299No = new IsChecked("No", 1);
        public static final IsChecked Partly = new IsChecked("Partly", 2);

        /* renamed from: fusion.ds.parser.node.old.CheckboxNode$IsChecked$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final IsChecked m51476a(Object obj) {
                Object objM60518m;
                String string;
                Object intOrNull = (obj == null || (objM60518m = AbstractC18807q.m60518m(obj)) == null || (string = objM60518m.toString()) == null) ? null : StringsKt.toIntOrNull(string);
                if (intOrNull == null) {
                    intOrNull = IsChecked.f43299No;
                }
                return Intrinsics.areEqual(intOrNull, (Object) 0) ? IsChecked.f43299No : Intrinsics.areEqual(intOrNull, (Object) 1) ? IsChecked.Yes : Intrinsics.areEqual(intOrNull, (Object) 2) ? IsChecked.Partly : IsChecked.f43299No;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ IsChecked[] $values() {
            return new IsChecked[]{Yes, f43299No, Partly};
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

    /* renamed from: fusion.ds.parser.node.old.CheckboxNode$a */
    public static final class C14626a {

        /* renamed from: f */
        public static final a f43300f = new a(null);

        /* renamed from: a */
        public final long f43301a;

        /* renamed from: b */
        public final Long f43302b;

        /* renamed from: c */
        public final Long f43303c;

        /* renamed from: d */
        public final String f43304d;

        /* renamed from: e */
        public final Long f43305e;

        /* renamed from: fusion.ds.parser.node.old.CheckboxNode$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: c */
            public static final Object m51482c(Map map, Object obj) {
                Object obj2 = map.get(DSAtomTypes.f43403d.m51542d().m496l(obj));
                if (obj2 != null) {
                    return AbstractC18807q.m60518m(obj2);
                }
                return null;
            }

            /* renamed from: a */
            public final List m51483a(Object obj) {
                C14626a c14626aM51484b;
                List list = obj instanceof List ? (List) obj : null;
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    Map map = obj2 instanceof Map ? (Map) obj2 : null;
                    if (map != null && (c14626aM51484b = m51484b(map)) != null) {
                        arrayList.add(c14626aM51484b);
                    }
                }
                return arrayList;
            }

            /* renamed from: b */
            public final C14626a m51484b(Map map) {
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
                Object objM51482c = m51482c(map2, atomTypes.m32989u().m65721k());
                Object objM51482c2 = m51482c(map2, atomTypes.m32989u().m65723m());
                Object objM51482c3 = m51482c(map2, "icon_asset");
                String str = objM51482c3 instanceof String ? (String) objM51482c3 : null;
                Object objM51482c4 = m51482c(map2, "icon_tint");
                ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
                return new C14626a(jLongValue, c8855a.m33477a(objM51482c), c8855a.m33477a(objM51482c2), str, c8855a.m33477a(objM51482c4));
            }

            public a() {
            }
        }

        public C14626a(long j11, Long l11, Long l12, String str, Long l13) {
            this.f43301a = j11;
            this.f43302b = l11;
            this.f43303c = l12;
            this.f43304d = str;
            this.f43305e = l13;
        }

        /* renamed from: a */
        public final Long m51477a() {
            return this.f43302b;
        }

        /* renamed from: b */
        public final Long m51478b() {
            return this.f43303c;
        }

        /* renamed from: c */
        public final String m51479c() {
            return this.f43304d;
        }

        /* renamed from: d */
        public final Long m51480d() {
            return this.f43305e;
        }

        /* renamed from: e */
        public final long m51481e() {
            return this.f43301a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C14626a)) {
                return false;
            }
            C14626a c14626a = (C14626a) obj;
            return this.f43301a == c14626a.f43301a && Intrinsics.areEqual(this.f43302b, c14626a.f43302b) && Intrinsics.areEqual(this.f43303c, c14626a.f43303c) && Intrinsics.areEqual(this.f43304d, c14626a.f43304d) && Intrinsics.areEqual(this.f43305e, c14626a.f43305e);
        }

        public int hashCode() {
            int iM126a = AbstractC0051k.m126a(this.f43301a) * 31;
            Long l11 = this.f43302b;
            int iHashCode = (iM126a + (l11 == null ? 0 : l11.hashCode())) * 31;
            Long l12 = this.f43303c;
            int iHashCode2 = (iHashCode + (l12 == null ? 0 : l12.hashCode())) * 31;
            String str = this.f43304d;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Long l13 = this.f43305e;
            return iHashCode3 + (l13 != null ? l13.hashCode() : 0);
        }

        public String toString() {
            return "StatePalette(stateMask=" + this.f43301a + ", backgroundColor=" + this.f43302b + ", borderColor=" + this.f43303c + ", iconAsset=" + this.f43304d + ", iconTint=" + this.f43305e + ")";
        }
    }

    public CheckboxNode(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f isChecked, InterfaceC8816f statePalettes) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(isChecked, "isChecked");
        Intrinsics.checkNotNullParameter(statePalettes, "statePalettes");
        this.f43293g = viewAttributes;
        this.f43294h = layoutAttributes;
        this.f43295i = tapAttributes;
        this.f43296j = isChecked;
        this.f43297k = statePalettes;
        this.f43298l = "Checkbox";
    }

    /* renamed from: B */
    public final InterfaceC8816f m51474B() {
        return this.f43297k;
    }

    /* renamed from: C */
    public final InterfaceC8816f m51475C() {
        return this.f43296j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43298l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckboxNode)) {
            return false;
        }
        CheckboxNode checkboxNode = (CheckboxNode) obj;
        return Intrinsics.areEqual(this.f43293g, checkboxNode.f43293g) && Intrinsics.areEqual(this.f43294h, checkboxNode.f43294h) && Intrinsics.areEqual(this.f43295i, checkboxNode.f43295i) && Intrinsics.areEqual(this.f43296j, checkboxNode.f43296j) && Intrinsics.areEqual(this.f43297k, checkboxNode.f43297k);
    }

    public int hashCode() {
        return (((((((this.f43293g.hashCode() * 31) + this.f43294h.hashCode()) * 31) + this.f43295i.hashCode()) * 31) + this.f43296j.hashCode()) * 31) + this.f43297k.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f43294h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f43295i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f43293g;
    }

    public String toString() {
        return "CheckboxNode(viewAttributes=" + this.f43293g + ", layoutAttributes=" + this.f43294h + ", tapAttributes=" + this.f43295i + ", isChecked=" + this.f43296j + ", statePalettes=" + this.f43297k + ")";
    }
}
