package fusion.p228ds.parser.node.old;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.LazyListNode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import uy.AbstractC22301e;
import uy.C22302f;
import uy.C22303g;

/* loaded from: classes3.dex */
public final class PagingRowNode extends LazyListNode {

    /* renamed from: A */
    public final InterfaceC8816f f43306A;

    /* renamed from: B */
    public final String f43307B;

    /* renamed from: j */
    public final AbstractC8853p.f f43308j;

    /* renamed from: k */
    public final AbstractC8853p.a f43309k;

    /* renamed from: l */
    public final AbstractC8853p.e f43310l;

    /* renamed from: m */
    public final InterfaceC8816f f43311m;

    /* renamed from: n */
    public final InterfaceC8816f f43312n;

    /* renamed from: o */
    public final InterfaceC8816f f43313o;

    /* renamed from: p */
    public final InterfaceC8816f f43314p;

    /* renamed from: q */
    public final InterfaceC8816f f43315q;

    /* renamed from: r */
    public final InterfaceC8816f f43316r;

    /* renamed from: s */
    public final InterfaceC8816f f43317s;

    /* renamed from: t */
    public final InterfaceC8816f f43318t;

    /* renamed from: u */
    public final InterfaceC8816f f43319u;

    /* renamed from: v */
    public final InterfaceC8816f f43320v;

    /* renamed from: w */
    public final C14629a f43321w;

    /* renamed from: x */
    public final InterfaceC8816f f43322x;

    /* renamed from: y */
    public final C22302f f43323y;

    /* renamed from: z */
    public final C22302f f43324z;

    public static final class PagingIndicatorAttributes {

        /* renamed from: a */
        public final Style f43325a;

        /* renamed from: b */
        public final Long f43326b;

        /* renamed from: c */
        public final Long f43327c;

        /* renamed from: d */
        public final C22303g f43328d;

        /* renamed from: e */
        public final AbstractC22301e.b f43329e;

        /* renamed from: f */
        public final Position f43330f;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lfusion/ds/parser/node/old/PagingRowNode$PagingIndicatorAttributes$Position;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "TOP_INSIDE", "TOP_OUTSIDE", "BOTTOM_INSIDE", "BOTTOM_OUTSIDE", "ds-fusion_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Position {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Position[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE;
            public static final Position TOP_INSIDE = new Position("TOP_INSIDE", 0);
            public static final Position TOP_OUTSIDE = new Position("TOP_OUTSIDE", 1);
            public static final Position BOTTOM_INSIDE = new Position("BOTTOM_INSIDE", 2);
            public static final Position BOTTOM_OUTSIDE = new Position("BOTTOM_OUTSIDE", 3);

            /* renamed from: fusion.ds.parser.node.old.PagingRowNode$PagingIndicatorAttributes$Position$a, reason: from kotlin metadata */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: a */
                public final Position m51495a(Object obj) {
                    Long lM60512g;
                    Integer numValueOf = (obj == null || (lM60512g = AbstractC18807q.m60512g(obj)) == null) ? null : Integer.valueOf((int) lM60512g.longValue());
                    return (numValueOf != null && numValueOf.intValue() == 0) ? Position.TOP_INSIDE : (numValueOf != null && numValueOf.intValue() == 1) ? Position.TOP_OUTSIDE : (numValueOf != null && numValueOf.intValue() == 2) ? Position.BOTTOM_INSIDE : (numValueOf != null && numValueOf.intValue() == 3) ? Position.BOTTOM_OUTSIDE : Position.BOTTOM_OUTSIDE;
                }

                public Companion() {
                }
            }

            private static final /* synthetic */ Position[] $values() {
                return new Position[]{TOP_INSIDE, TOP_OUTSIDE, BOTTOM_INSIDE, BOTTOM_OUTSIDE};
            }

            static {
                Position[] positionArr$values = $values();
                $VALUES = positionArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(positionArr$values);
                INSTANCE = new Companion(null);
            }

            private Position(String str, int i11) {
            }

            @NotNull
            public static EnumEntries<Position> getEntries() {
                return $ENTRIES;
            }

            public static Position valueOf(String str) {
                return (Position) Enum.valueOf(Position.class, str);
            }

            public static Position[] values() {
                return (Position[]) $VALUES.clone();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lfusion/ds/parser/node/old/PagingRowNode$PagingIndicatorAttributes$Style;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "DOTS", "LINE", "ROUNDED_LINE", "ds-fusion_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Style {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Style[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE;
            public static final Style DOTS = new Style("DOTS", 0);
            public static final Style LINE = new Style("LINE", 1);
            public static final Style ROUNDED_LINE = new Style("ROUNDED_LINE", 2);

            /* renamed from: fusion.ds.parser.node.old.PagingRowNode$PagingIndicatorAttributes$Style$a, reason: from kotlin metadata */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: a */
                public final Style m51496a(Object obj) {
                    Long lM60512g;
                    Integer numValueOf = (obj == null || (lM60512g = AbstractC18807q.m60512g(obj)) == null) ? null : Integer.valueOf((int) lM60512g.longValue());
                    return (numValueOf != null && numValueOf.intValue() == 0) ? Style.DOTS : (numValueOf != null && numValueOf.intValue() == 1) ? Style.LINE : (numValueOf != null && numValueOf.intValue() == 2) ? Style.ROUNDED_LINE : Style.DOTS;
                }

                public Companion() {
                }
            }

            private static final /* synthetic */ Style[] $values() {
                return new Style[]{DOTS, LINE, ROUNDED_LINE};
            }

            static {
                Style[] styleArr$values = $values();
                $VALUES = styleArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(styleArr$values);
                INSTANCE = new Companion(null);
            }

            private Style(String str, int i11) {
            }

            @NotNull
            public static EnumEntries<Style> getEntries() {
                return $ENTRIES;
            }

            public static Style valueOf(String str) {
                return (Style) Enum.valueOf(Style.class, str);
            }

            public static Style[] values() {
                return (Style[]) $VALUES.clone();
            }
        }

        public PagingIndicatorAttributes(Style style, Long l11, Long l12, C22303g c22303g, AbstractC22301e.b bVar, Position position) {
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(position, "position");
            this.f43325a = style;
            this.f43326b = l11;
            this.f43327c = l12;
            this.f43328d = c22303g;
            this.f43329e = bVar;
            this.f43330f = position;
        }

        /* renamed from: a */
        public final Long m51489a() {
            return this.f43326b;
        }

        /* renamed from: b */
        public final Long m51490b() {
            return this.f43327c;
        }

        /* renamed from: c */
        public final C22303g m51491c() {
            return this.f43328d;
        }

        /* renamed from: d */
        public final Position m51492d() {
            return this.f43330f;
        }

        /* renamed from: e */
        public final AbstractC22301e.b m51493e() {
            return this.f43329e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PagingIndicatorAttributes)) {
                return false;
            }
            PagingIndicatorAttributes pagingIndicatorAttributes = (PagingIndicatorAttributes) obj;
            return this.f43325a == pagingIndicatorAttributes.f43325a && Intrinsics.areEqual(this.f43326b, pagingIndicatorAttributes.f43326b) && Intrinsics.areEqual(this.f43327c, pagingIndicatorAttributes.f43327c) && Intrinsics.areEqual(this.f43328d, pagingIndicatorAttributes.f43328d) && Intrinsics.areEqual(this.f43329e, pagingIndicatorAttributes.f43329e) && this.f43330f == pagingIndicatorAttributes.f43330f;
        }

        /* renamed from: f */
        public final Style m51494f() {
            return this.f43325a;
        }

        public int hashCode() {
            int iHashCode = this.f43325a.hashCode() * 31;
            Long l11 = this.f43326b;
            int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
            Long l12 = this.f43327c;
            int iHashCode3 = (iHashCode2 + (l12 == null ? 0 : l12.hashCode())) * 31;
            C22303g c22303g = this.f43328d;
            int iHashCode4 = (iHashCode3 + (c22303g == null ? 0 : c22303g.hashCode())) * 31;
            AbstractC22301e.b bVar = this.f43329e;
            return ((iHashCode4 + (bVar != null ? bVar.hashCode() : 0)) * 31) + this.f43330f.hashCode();
        }

        public String toString() {
            return "PagingIndicatorAttributes(style=" + this.f43325a + ", activeTintColor=" + this.f43326b + ", inactiveTintColor=" + this.f43327c + ", padding=" + this.f43328d + ", size=" + this.f43329e + ", position=" + this.f43330f + ")";
        }
    }

    /* renamed from: fusion.ds.parser.node.old.PagingRowNode$a */
    public static final class C14629a {

        /* renamed from: a */
        public final InterfaceC8816f f43331a;

        /* renamed from: b */
        public final InterfaceC8816f f43332b;

        public C14629a(InterfaceC8816f width, InterfaceC8816f height) {
            Intrinsics.checkNotNullParameter(width, "width");
            Intrinsics.checkNotNullParameter(height, "height");
            this.f43331a = width;
            this.f43332b = height;
        }

        /* renamed from: a */
        public final InterfaceC8816f m51497a() {
            return this.f43332b;
        }

        /* renamed from: b */
        public final InterfaceC8816f m51498b() {
            return this.f43331a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C14629a)) {
                return false;
            }
            C14629a c14629a = (C14629a) obj;
            return Intrinsics.areEqual(this.f43331a, c14629a.f43331a) && Intrinsics.areEqual(this.f43332b, c14629a.f43332b);
        }

        public int hashCode() {
            return (this.f43331a.hashCode() * 31) + this.f43332b.hashCode();
        }

        public String toString() {
            return "ItemViewAttributes(width=" + this.f43331a + ", height=" + this.f43332b + ")";
        }
    }

    public PagingRowNode(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f items, InterfaceC8816f spacing, InterfaceC8816f initScrollPosition, InterfaceC8816f isScrollEnabled, InterfaceC8816f isScrollIndicatorVisible, InterfaceC8816f isItemMarginEnabled, InterfaceC8816f scrollToVisibleSubscribeKey, InterfaceC8816f lazyListBackground, InterfaceC8816f selectedIndicatorColor, InterfaceC8816f indicatorColor, C14629a itemViewAttributes, InterfaceC8816f pagingIndicatorAttributes, C22302f c22302f, C22302f c22302f2, InterfaceC8816f customIndicatorImages) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(spacing, "spacing");
        Intrinsics.checkNotNullParameter(initScrollPosition, "initScrollPosition");
        Intrinsics.checkNotNullParameter(isScrollEnabled, "isScrollEnabled");
        Intrinsics.checkNotNullParameter(isScrollIndicatorVisible, "isScrollIndicatorVisible");
        Intrinsics.checkNotNullParameter(isItemMarginEnabled, "isItemMarginEnabled");
        Intrinsics.checkNotNullParameter(scrollToVisibleSubscribeKey, "scrollToVisibleSubscribeKey");
        Intrinsics.checkNotNullParameter(lazyListBackground, "lazyListBackground");
        Intrinsics.checkNotNullParameter(selectedIndicatorColor, "selectedIndicatorColor");
        Intrinsics.checkNotNullParameter(indicatorColor, "indicatorColor");
        Intrinsics.checkNotNullParameter(itemViewAttributes, "itemViewAttributes");
        Intrinsics.checkNotNullParameter(pagingIndicatorAttributes, "pagingIndicatorAttributes");
        Intrinsics.checkNotNullParameter(customIndicatorImages, "customIndicatorImages");
        this.f43308j = viewAttributes;
        this.f43309k = layoutAttributes;
        this.f43310l = tapAttributes;
        this.f43311m = items;
        this.f43312n = spacing;
        this.f43313o = initScrollPosition;
        this.f43314p = isScrollEnabled;
        this.f43315q = isScrollIndicatorVisible;
        this.f43316r = isItemMarginEnabled;
        this.f43317s = scrollToVisibleSubscribeKey;
        this.f43318t = lazyListBackground;
        this.f43319u = selectedIndicatorColor;
        this.f43320v = indicatorColor;
        this.f43321w = itemViewAttributes;
        this.f43322x = pagingIndicatorAttributes;
        this.f43323y = c22302f;
        this.f43324z = c22302f2;
        this.f43306A = customIndicatorImages;
        this.f43307B = "PagingRow";
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: G */
    public InterfaceC8816f mo33215G() {
        return this.f43313o;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: H */
    public InterfaceC8816f mo33216H() {
        return this.f43311m;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: I */
    public C22302f mo33217I() {
        return this.f43323y;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: J */
    public C22302f mo33218J() {
        return this.f43324z;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: K */
    public InterfaceC8816f mo33219K() {
        return this.f43317s;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: L */
    public InterfaceC8816f mo33220L() {
        return this.f43312n;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: N */
    public InterfaceC8816f mo33222N() {
        return this.f43316r;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: O */
    public InterfaceC8816f mo33223O() {
        return this.f43314p;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: P */
    public InterfaceC8816f mo33224P() {
        return this.f43315q;
    }

    /* renamed from: R */
    public final InterfaceC8816f m51485R() {
        return this.f43306A;
    }

    /* renamed from: S */
    public final C14629a m51486S() {
        return this.f43321w;
    }

    /* renamed from: T */
    public final InterfaceC8816f m51487T() {
        return this.f43318t;
    }

    /* renamed from: U */
    public final InterfaceC8816f m51488U() {
        return this.f43322x;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f43307B;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PagingRowNode)) {
            return false;
        }
        PagingRowNode pagingRowNode = (PagingRowNode) obj;
        return Intrinsics.areEqual(this.f43308j, pagingRowNode.f43308j) && Intrinsics.areEqual(this.f43309k, pagingRowNode.f43309k) && Intrinsics.areEqual(this.f43310l, pagingRowNode.f43310l) && Intrinsics.areEqual(this.f43311m, pagingRowNode.f43311m) && Intrinsics.areEqual(this.f43312n, pagingRowNode.f43312n) && Intrinsics.areEqual(this.f43313o, pagingRowNode.f43313o) && Intrinsics.areEqual(this.f43314p, pagingRowNode.f43314p) && Intrinsics.areEqual(this.f43315q, pagingRowNode.f43315q) && Intrinsics.areEqual(this.f43316r, pagingRowNode.f43316r) && Intrinsics.areEqual(this.f43317s, pagingRowNode.f43317s) && Intrinsics.areEqual(this.f43318t, pagingRowNode.f43318t) && Intrinsics.areEqual(this.f43319u, pagingRowNode.f43319u) && Intrinsics.areEqual(this.f43320v, pagingRowNode.f43320v) && Intrinsics.areEqual(this.f43321w, pagingRowNode.f43321w) && Intrinsics.areEqual(this.f43322x, pagingRowNode.f43322x) && Intrinsics.areEqual(this.f43323y, pagingRowNode.f43323y) && Intrinsics.areEqual(this.f43324z, pagingRowNode.f43324z) && Intrinsics.areEqual(this.f43306A, pagingRowNode.f43306A);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((this.f43308j.hashCode() * 31) + this.f43309k.hashCode()) * 31) + this.f43310l.hashCode()) * 31) + this.f43311m.hashCode()) * 31) + this.f43312n.hashCode()) * 31) + this.f43313o.hashCode()) * 31) + this.f43314p.hashCode()) * 31) + this.f43315q.hashCode()) * 31) + this.f43316r.hashCode()) * 31) + this.f43317s.hashCode()) * 31) + this.f43318t.hashCode()) * 31) + this.f43319u.hashCode()) * 31) + this.f43320v.hashCode()) * 31) + this.f43321w.hashCode()) * 31) + this.f43322x.hashCode()) * 31;
        C22302f c22302f = this.f43323y;
        int iHashCode2 = (iHashCode + (c22302f == null ? 0 : c22302f.hashCode())) * 31;
        C22302f c22302f2 = this.f43324z;
        return ((iHashCode2 + (c22302f2 != null ? c22302f2.hashCode() : 0)) * 31) + this.f43306A.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f43309k;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f43310l;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f43308j;
    }

    public String toString() {
        return "PagingRowNode(viewAttributes=" + this.f43308j + ", layoutAttributes=" + this.f43309k + ", tapAttributes=" + this.f43310l + ", items=" + this.f43311m + ", spacing=" + this.f43312n + ", initScrollPosition=" + this.f43313o + ", isScrollEnabled=" + this.f43314p + ", isScrollIndicatorVisible=" + this.f43315q + ", isItemMarginEnabled=" + this.f43316r + ", scrollToVisibleSubscribeKey=" + this.f43317s + ", lazyListBackground=" + this.f43318t + ", selectedIndicatorColor=" + this.f43319u + ", indicatorColor=" + this.f43320v + ", itemViewAttributes=" + this.f43321w + ", pagingIndicatorAttributes=" + this.f43322x + ", onFirstVisibleItemChanged=" + this.f43323y + ", onLastVisibleItemChanged=" + this.f43324z + ", customIndicatorImages=" + this.f43306A + ")";
    }
}
