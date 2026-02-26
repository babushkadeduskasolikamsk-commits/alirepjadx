package fusion.p228ds.parser.node.old;

import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.p228ds.structure.atoms.DSAtomTypes;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p005a1.AbstractC0051k;
import w90.AbstractC22714a;

/* loaded from: classes4.dex */
public final class SwitchNode extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f43345g;

    /* renamed from: h */
    public final AbstractC8853p.a f43346h;

    /* renamed from: i */
    public final AbstractC8853p.e f43347i;

    /* renamed from: j */
    public final InterfaceC8816f f43348j;

    /* renamed from: k */
    public final InterfaceC8816f f43349k;

    /* renamed from: l */
    public final InterfaceC8816f f43350l;

    /* renamed from: m */
    public final InterfaceC8816f f43351m;

    /* renamed from: n */
    public final String f43352n;

    public static final class StatePalette {

        /* renamed from: e */
        public static final Companion f43353e = new Companion(null);

        /* renamed from: a */
        public final long f43354a;

        /* renamed from: b */
        public final Long f43355b;

        /* renamed from: c */
        public final Long f43356c;

        /* renamed from: d */
        public final Long f43357d;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: d */
            public static final Object m51518d(Map map, Object obj) {
                Object obj2 = map.get(DSAtomTypes.f43403d.m51548j().m539n(obj));
                if (obj2 != null) {
                    return AbstractC18807q.m60518m(obj2);
                }
                return null;
            }

            /* renamed from: b */
            public final List m51519b(Object obj) {
                return AbstractC22714a.m72325b(AbstractC22714a.m72324a(new SwitchNode$StatePalette$Companion$parse$1(this)), obj);
            }

            /* renamed from: c */
            public final StatePalette m51520c(long j11, Map map) {
                AtomTypes atomTypes = AtomTypes.f27163d;
                Object objM51518d = m51518d(map, atomTypes.m32989u().m65721k());
                Object objM51518d2 = m51518d(map, atomTypes.m32989u().m65723m());
                Object objM51518d3 = m51518d(map, DSAtomTypes.f43403d.m51548j().m537l());
                ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
                return new StatePalette(j11, c8855a.m33477a(objM51518d), c8855a.m33477a(objM51518d2), c8855a.m33477a(objM51518d3));
            }

            public Companion() {
            }
        }

        public StatePalette(long j11, Long l11, Long l12, Long l13) {
            this.f43354a = j11;
            this.f43355b = l11;
            this.f43356c = l12;
            this.f43357d = l13;
        }

        /* renamed from: a */
        public final Long m51513a() {
            return this.f43355b;
        }

        /* renamed from: b */
        public final Long m51514b() {
            return this.f43356c;
        }

        /* renamed from: c */
        public final long m51515c() {
            return this.f43354a;
        }

        /* renamed from: d */
        public final Long m51516d() {
            return this.f43357d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StatePalette)) {
                return false;
            }
            StatePalette statePalette = (StatePalette) obj;
            return this.f43354a == statePalette.f43354a && Intrinsics.areEqual(this.f43355b, statePalette.f43355b) && Intrinsics.areEqual(this.f43356c, statePalette.f43356c) && Intrinsics.areEqual(this.f43357d, statePalette.f43357d);
        }

        public int hashCode() {
            int iM126a = AbstractC0051k.m126a(this.f43354a) * 31;
            Long l11 = this.f43355b;
            int iHashCode = (iM126a + (l11 == null ? 0 : l11.hashCode())) * 31;
            Long l12 = this.f43356c;
            int iHashCode2 = (iHashCode + (l12 == null ? 0 : l12.hashCode())) * 31;
            Long l13 = this.f43357d;
            return iHashCode2 + (l13 != null ? l13.hashCode() : 0);
        }

        public String toString() {
            return "StatePalette(stateMask=" + this.f43354a + ", backgroundColor=" + this.f43355b + ", borderColor=" + this.f43356c + ", thumbColor=" + this.f43357d + ")";
        }
    }

    public SwitchNode(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f isSwitched, InterfaceC8816f thumbAsset, InterfaceC8816f thumbColor, InterfaceC8816f statePalettes) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(isSwitched, "isSwitched");
        Intrinsics.checkNotNullParameter(thumbAsset, "thumbAsset");
        Intrinsics.checkNotNullParameter(thumbColor, "thumbColor");
        Intrinsics.checkNotNullParameter(statePalettes, "statePalettes");
        this.f43345g = viewAttributes;
        this.f43346h = layoutAttributes;
        this.f43347i = tapAttributes;
        this.f43348j = isSwitched;
        this.f43349k = thumbAsset;
        this.f43350l = thumbColor;
        this.f43351m = statePalettes;
        this.f43352n = "Switch";
    }

    /* renamed from: B */
    public final InterfaceC8816f m51509B() {
        return this.f43351m;
    }

    /* renamed from: C */
    public final InterfaceC8816f m51510C() {
        return this.f43349k;
    }

    /* renamed from: D */
    public final InterfaceC8816f m51511D() {
        return this.f43350l;
    }

    /* renamed from: E */
    public final InterfaceC8816f m51512E() {
        return this.f43348j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43352n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SwitchNode)) {
            return false;
        }
        SwitchNode switchNode = (SwitchNode) obj;
        return Intrinsics.areEqual(this.f43345g, switchNode.f43345g) && Intrinsics.areEqual(this.f43346h, switchNode.f43346h) && Intrinsics.areEqual(this.f43347i, switchNode.f43347i) && Intrinsics.areEqual(this.f43348j, switchNode.f43348j) && Intrinsics.areEqual(this.f43349k, switchNode.f43349k) && Intrinsics.areEqual(this.f43350l, switchNode.f43350l) && Intrinsics.areEqual(this.f43351m, switchNode.f43351m);
    }

    public int hashCode() {
        return (((((((((((this.f43345g.hashCode() * 31) + this.f43346h.hashCode()) * 31) + this.f43347i.hashCode()) * 31) + this.f43348j.hashCode()) * 31) + this.f43349k.hashCode()) * 31) + this.f43350l.hashCode()) * 31) + this.f43351m.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f43346h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f43347i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f43345g;
    }

    public String toString() {
        return "SwitchNode(viewAttributes=" + this.f43345g + ", layoutAttributes=" + this.f43346h + ", tapAttributes=" + this.f43347i + ", isSwitched=" + this.f43348j + ", thumbAsset=" + this.f43349k + ", thumbColor=" + this.f43350l + ", statePalettes=" + this.f43351m + ")";
    }
}
