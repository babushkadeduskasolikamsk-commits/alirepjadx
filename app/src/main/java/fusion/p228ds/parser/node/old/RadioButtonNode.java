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
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;
import uy.AbstractC22301e;

/* loaded from: classes4.dex */
public final class RadioButtonNode extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f43333g;

    /* renamed from: h */
    public final AbstractC8853p.a f43334h;

    /* renamed from: i */
    public final AbstractC8853p.e f43335i;

    /* renamed from: j */
    public final InterfaceC8816f f43336j;

    /* renamed from: k */
    public final InterfaceC8816f f43337k;

    /* renamed from: l */
    public final String f43338l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lfusion/ds/parser/node/old/RadioButtonNode$IsChecked;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Yes", "No", "ds-fusion_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class IsChecked {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ IsChecked[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final IsChecked Yes = new IsChecked("Yes", 0);

        /* renamed from: No */
        public static final IsChecked f43339No = new IsChecked("No", 1);

        /* renamed from: fusion.ds.parser.node.old.RadioButtonNode$IsChecked$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final IsChecked m51501a(Object obj) {
                Long lM60512g;
                Object objValueOf = (obj == null || (lM60512g = AbstractC18807q.m60512g(obj)) == null) ? null : Integer.valueOf((int) lM60512g.longValue());
                if (objValueOf == null) {
                    objValueOf = IsChecked.f43339No;
                }
                return Intrinsics.areEqual(objValueOf, (Object) 0) ? IsChecked.f43339No : Intrinsics.areEqual(objValueOf, (Object) 1) ? IsChecked.Yes : IsChecked.f43339No;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ IsChecked[] $values() {
            return new IsChecked[]{Yes, f43339No};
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

    /* renamed from: fusion.ds.parser.node.old.RadioButtonNode$a */
    public static final class C14631a {

        /* renamed from: e */
        public static final a f43340e = new a(null);

        /* renamed from: a */
        public final long f43341a;

        /* renamed from: b */
        public final Long f43342b;

        /* renamed from: c */
        public final Long f43343c;

        /* renamed from: d */
        public final AbstractC22301e.b f43344d;

        /* renamed from: fusion.ds.parser.node.old.RadioButtonNode$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: c */
            public static final Object m51506c(Map map, Object obj) {
                Object obj2 = map.get(DSAtomTypes.f43403d.m51546h().m531l(obj));
                if (obj2 != null) {
                    return AbstractC18807q.m60518m(obj2);
                }
                return null;
            }

            /* renamed from: a */
            public final List m51507a(Object obj) {
                C14631a c14631aM51508b;
                List list = obj instanceof List ? (List) obj : null;
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    Map map = obj2 instanceof Map ? (Map) obj2 : null;
                    if (map != null && (c14631aM51508b = m51508b(map)) != null) {
                        arrayList.add(c14631aM51508b);
                    }
                }
                return arrayList;
            }

            /* renamed from: b */
            public final C14631a m51508b(Map map) {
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
                Object objM51506c = m51506c(map2, atomTypes.m32989u().m65721k());
                Object objM51506c2 = m51506c(map2, atomTypes.m32989u().m65723m());
                Object objM51506c3 = m51506c(map2, atomTypes.m32989u().m65726p());
                ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
                return new C14631a(jLongValue, c8855a.m33477a(objM51506c), c8855a.m33477a(objM51506c2), c8855a.m33479c(objM51506c3));
            }

            public a() {
            }
        }

        public C14631a(long j11, Long l11, Long l12, AbstractC22301e.b bVar) {
            this.f43341a = j11;
            this.f43342b = l11;
            this.f43343c = l12;
            this.f43344d = bVar;
        }

        /* renamed from: a */
        public final Long m51502a() {
            return this.f43342b;
        }

        /* renamed from: b */
        public final Long m51503b() {
            return this.f43343c;
        }

        /* renamed from: c */
        public final AbstractC22301e.b m51504c() {
            return this.f43344d;
        }

        /* renamed from: d */
        public final long m51505d() {
            return this.f43341a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C14631a)) {
                return false;
            }
            C14631a c14631a = (C14631a) obj;
            return this.f43341a == c14631a.f43341a && Intrinsics.areEqual(this.f43342b, c14631a.f43342b) && Intrinsics.areEqual(this.f43343c, c14631a.f43343c) && Intrinsics.areEqual(this.f43344d, c14631a.f43344d);
        }

        public int hashCode() {
            int iM126a = AbstractC0051k.m126a(this.f43341a) * 31;
            Long l11 = this.f43342b;
            int iHashCode = (iM126a + (l11 == null ? 0 : l11.hashCode())) * 31;
            Long l12 = this.f43343c;
            int iHashCode2 = (iHashCode + (l12 == null ? 0 : l12.hashCode())) * 31;
            AbstractC22301e.b bVar = this.f43344d;
            return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
        }

        public String toString() {
            return "StatePalette(stateMask=" + this.f43341a + ", backgroundColor=" + this.f43342b + ", borderColor=" + this.f43343c + ", borderWidth=" + this.f43344d + ")";
        }
    }

    public RadioButtonNode(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f isChecked, InterfaceC8816f statePalettes) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(isChecked, "isChecked");
        Intrinsics.checkNotNullParameter(statePalettes, "statePalettes");
        this.f43333g = viewAttributes;
        this.f43334h = layoutAttributes;
        this.f43335i = tapAttributes;
        this.f43336j = isChecked;
        this.f43337k = statePalettes;
        this.f43338l = "RadioButton";
    }

    /* renamed from: B */
    public final InterfaceC8816f m51499B() {
        return this.f43337k;
    }

    /* renamed from: C */
    public final InterfaceC8816f m51500C() {
        return this.f43336j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43338l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RadioButtonNode)) {
            return false;
        }
        RadioButtonNode radioButtonNode = (RadioButtonNode) obj;
        return Intrinsics.areEqual(this.f43333g, radioButtonNode.f43333g) && Intrinsics.areEqual(this.f43334h, radioButtonNode.f43334h) && Intrinsics.areEqual(this.f43335i, radioButtonNode.f43335i) && Intrinsics.areEqual(this.f43336j, radioButtonNode.f43336j) && Intrinsics.areEqual(this.f43337k, radioButtonNode.f43337k);
    }

    public int hashCode() {
        return (((((((this.f43333g.hashCode() * 31) + this.f43334h.hashCode()) * 31) + this.f43335i.hashCode()) * 31) + this.f43336j.hashCode()) * 31) + this.f43337k.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f43334h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f43335i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f43333g;
    }

    public String toString() {
        return "RadioButtonNode(viewAttributes=" + this.f43333g + ", layoutAttributes=" + this.f43334h + ", tapAttributes=" + this.f43335i + ", isChecked=" + this.f43336j + ", statePalettes=" + this.f43337k + ")";
    }
}
