package com.fusion.nodes.standard;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.FontStyle;
import com.fusion.parser.atom.standard.ViewNodeFactory;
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
import p796yx.AbstractC23267c;
import uy.AbstractC22301e;
import uy.C22302f;

/* loaded from: classes.dex */
public final class TextNode extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f27420g;

    /* renamed from: h */
    public final AbstractC8853p.a f27421h;

    /* renamed from: i */
    public final AbstractC8853p.e f27422i;

    /* renamed from: j */
    public final InterfaceC8816f f27423j;

    /* renamed from: k */
    public final InterfaceC8816f f27424k;

    /* renamed from: l */
    public final InterfaceC8816f f27425l;

    /* renamed from: m */
    public final InterfaceC8816f f27426m;

    /* renamed from: n */
    public final InterfaceC8816f f27427n;

    /* renamed from: o */
    public final InterfaceC8816f f27428o;

    /* renamed from: p */
    public final LineHeightStyle f27429p;

    /* renamed from: q */
    public final InterfaceC8816f f27430q;

    /* renamed from: r */
    public final C22302f f27431r;

    /* renamed from: s */
    public final InterfaceC8816f f27432s;

    /* renamed from: t */
    public final C22302f f27433t;

    /* renamed from: u */
    public final String f27434u;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/fusion/nodes/standard/TextNode$Align;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Start", "End", "Justify", "Center", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Align {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Align[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final Align Start = new Align("Start", 0);
        public static final Align End = new Align("End", 1);
        public static final Align Justify = new Align("Justify", 2);
        public static final Align Center = new Align("Center", 3);

        /* renamed from: com.fusion.nodes.standard.TextNode$Align$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final Align m33259a(Object obj) {
                if (!(obj instanceof Integer) && (obj instanceof Long)) {
                    obj = Integer.valueOf((int) ((Number) obj).longValue());
                }
                return Intrinsics.areEqual(obj, (Object) 0) ? Align.Start : Intrinsics.areEqual(obj, (Object) 1) ? Align.End : Intrinsics.areEqual(obj, (Object) 2) ? Align.Justify : Intrinsics.areEqual(obj, (Object) 3) ? Align.Center : Align.Start;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ Align[] $values() {
            return new Align[]{Start, End, Justify, Center};
        }

        static {
            Align[] alignArr$values = $values();
            $VALUES = alignArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(alignArr$values);
            INSTANCE = new Companion(null);
        }

        private Align(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Align> getEntries() {
            return $ENTRIES;
        }

        public static Align valueOf(String str) {
            return (Align) Enum.valueOf(Align.class, str);
        }

        public static Align[] values() {
            return (Align[]) $VALUES.clone();
        }
    }

    public static final class LineHeightStyle {

        /* renamed from: a */
        public final InterfaceC8816f f27435a;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/fusion/nodes/standard/TextNode$LineHeightStyle$Trim;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "None", "Default", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Trim {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Trim[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE;
            public static final Trim None = new Trim("None", 0);
            public static final Trim Default = new Trim("Default", 1);

            /* renamed from: com.fusion.nodes.standard.TextNode$LineHeightStyle$Trim$a, reason: from kotlin metadata */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: a */
                public final Trim m33261a(Object obj) {
                    return Intrinsics.areEqual(obj, (Object) 0) ? Trim.None : Intrinsics.areEqual(obj, (Object) 1) ? Trim.Default : Trim.Default;
                }

                public Companion() {
                }
            }

            private static final /* synthetic */ Trim[] $values() {
                return new Trim[]{None, Default};
            }

            static {
                Trim[] trimArr$values = $values();
                $VALUES = trimArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(trimArr$values);
                INSTANCE = new Companion(null);
            }

            private Trim(String str, int i11) {
            }

            @NotNull
            public static EnumEntries<Trim> getEntries() {
                return $ENTRIES;
            }

            public static Trim valueOf(String str) {
                return (Trim) Enum.valueOf(Trim.class, str);
            }

            public static Trim[] values() {
                return (Trim[]) $VALUES.clone();
            }
        }

        public LineHeightStyle(InterfaceC8816f trim) {
            Intrinsics.checkNotNullParameter(trim, "trim");
            this.f27435a = trim;
        }

        /* renamed from: a */
        public final InterfaceC8816f m33260a() {
            return this.f27435a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LineHeightStyle) && Intrinsics.areEqual(this.f27435a, ((LineHeightStyle) obj).f27435a);
        }

        public int hashCode() {
            return this.f27435a.hashCode();
        }

        public String toString() {
            return "LineHeightStyle(trim=" + this.f27435a + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/fusion/nodes/standard/TextNode$Overflow;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Ellipsis", "Clip", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Overflow {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Overflow[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final Overflow Ellipsis = new Overflow("Ellipsis", 0);
        public static final Overflow Clip = new Overflow("Clip", 1);

        /* renamed from: com.fusion.nodes.standard.TextNode$Overflow$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final Overflow m33262a(Object obj) {
                return Intrinsics.areEqual(obj, (Object) 0) ? Overflow.Ellipsis : Intrinsics.areEqual(obj, (Object) 1) ? Overflow.Clip : Overflow.Ellipsis;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ Overflow[] $values() {
            return new Overflow[]{Ellipsis, Clip};
        }

        static {
            Overflow[] overflowArr$values = $values();
            $VALUES = overflowArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(overflowArr$values);
            INSTANCE = new Companion(null);
        }

        private Overflow(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Overflow> getEntries() {
            return $ENTRIES;
        }

        public static Overflow valueOf(String str) {
            return (Overflow) Enum.valueOf(Overflow.class, str);
        }

        public static Overflow[] values() {
            return (Overflow[]) $VALUES.clone();
        }
    }

    /* renamed from: com.fusion.nodes.standard.TextNode$a */
    public static final class C8834a {

        /* renamed from: f */
        public static final a f27436f = new a(null);

        /* renamed from: g */
        public static final C8834a f27437g;

        /* renamed from: a */
        public final Long f27438a;

        /* renamed from: b */
        public final AbstractC22301e.b f27439b;

        /* renamed from: c */
        public final FontStyle f27440c;

        /* renamed from: d */
        public final Boolean f27441d;

        /* renamed from: e */
        public final Boolean f27442e;

        /* renamed from: com.fusion.nodes.standard.TextNode$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final C8834a m33269a() {
                return C8834a.f27437g;
            }

            /* renamed from: b */
            public final C8834a m33270b(Object obj) {
                if (!(obj instanceof Map)) {
                    return m33269a();
                }
                Map map = (Map) obj;
                Object obj2 = map.get("color");
                Object obj3 = map.get("fontSize");
                Object obj4 = map.get("fontStyle");
                Object obj5 = map.get("isUnderline");
                Object obj6 = map.get("isStrikeThrough");
                ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
                Long lM33477a = c8855a.m33477a(obj2);
                AbstractC22301e.b bVarM33479c = c8855a.m33479c(obj3);
                FontStyle.Companion c8822a = FontStyle.INSTANCE;
                Long lM60512g = AbstractC18807q.m60512g(obj4);
                return new C8834a(lM33477a, bVarM33479c, c8822a.m33196a(lM60512g != null ? Integer.valueOf((int) lM60512g.longValue()) : null), Boolean.valueOf(AbstractC18807q.m60508c(obj5)), Boolean.valueOf(AbstractC18807q.m60508c(obj6)));
            }

            public a() {
            }
        }

        static {
            Long lValueOf = Long.valueOf(AbstractC23267c.m73639d("#000000", 0L, 2, null));
            AbstractC22301e.b.C23849b c23849b = new AbstractC22301e.b.C23849b(16.0d);
            FontStyle fontStyle = FontStyle.Regular;
            Boolean bool = Boolean.FALSE;
            f27437g = new C8834a(lValueOf, c23849b, fontStyle, bool, bool);
        }

        public C8834a(Long l11, AbstractC22301e.b bVar, FontStyle fontStyle, Boolean bool, Boolean bool2) {
            Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
            this.f27438a = l11;
            this.f27439b = bVar;
            this.f27440c = fontStyle;
            this.f27441d = bool;
            this.f27442e = bool2;
        }

        /* renamed from: b */
        public final Long m33264b() {
            return this.f27438a;
        }

        /* renamed from: c */
        public final AbstractC22301e.b m33265c() {
            return this.f27439b;
        }

        /* renamed from: d */
        public final FontStyle m33266d() {
            return this.f27440c;
        }

        /* renamed from: e */
        public final Boolean m33267e() {
            return this.f27442e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C8834a)) {
                return false;
            }
            C8834a c8834a = (C8834a) obj;
            return Intrinsics.areEqual(this.f27438a, c8834a.f27438a) && Intrinsics.areEqual(this.f27439b, c8834a.f27439b) && this.f27440c == c8834a.f27440c && Intrinsics.areEqual(this.f27441d, c8834a.f27441d) && Intrinsics.areEqual(this.f27442e, c8834a.f27442e);
        }

        /* renamed from: f */
        public final Boolean m33268f() {
            return this.f27441d;
        }

        public int hashCode() {
            Long l11 = this.f27438a;
            int iHashCode = (l11 == null ? 0 : l11.hashCode()) * 31;
            AbstractC22301e.b bVar = this.f27439b;
            int iHashCode2 = (((iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31) + this.f27440c.hashCode()) * 31;
            Boolean bool = this.f27441d;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.f27442e;
            return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
        }

        public String toString() {
            return "Config(color=" + this.f27438a + ", fontSize=" + this.f27439b + ", fontStyle=" + this.f27440c + ", isUnderline=" + this.f27441d + ", isStrikeThrough=" + this.f27442e + ")";
        }
    }

    /* renamed from: com.fusion.nodes.standard.TextNode$b */
    public static final class C8835b {

        /* renamed from: c */
        public static final a f27443c = new a(null);

        /* renamed from: a */
        public final String f27444a;

        /* renamed from: b */
        public final C8834a f27445b;

        /* renamed from: com.fusion.nodes.standard.TextNode$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final C8835b m33273a(Object obj) {
                String strM60513h;
                List list = obj instanceof List ? (List) obj : null;
                if (list == null || (strM60513h = AbstractC18807q.m60513h(CollectionsKt.getOrNull(list, 0))) == null) {
                    return null;
                }
                Object orNull = CollectionsKt.getOrNull(list, 1);
                return new C8835b(strM60513h, orNull != null ? C8834a.f27436f.m33270b(orNull) : null);
            }

            public a() {
            }
        }

        public C8835b(String text, C8834a c8834a) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.f27444a = text;
            this.f27445b = c8834a;
        }

        /* renamed from: a */
        public final C8834a m33271a() {
            return this.f27445b;
        }

        /* renamed from: b */
        public final String m33272b() {
            return this.f27444a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C8835b)) {
                return false;
            }
            C8835b c8835b = (C8835b) obj;
            return Intrinsics.areEqual(this.f27444a, c8835b.f27444a) && Intrinsics.areEqual(this.f27445b, c8835b.f27445b);
        }

        public int hashCode() {
            int iHashCode = this.f27444a.hashCode() * 31;
            C8834a c8834a = this.f27445b;
            return iHashCode + (c8834a == null ? 0 : c8834a.hashCode());
        }

        public String toString() {
            return "Segment(text=" + this.f27444a + ", config=" + this.f27445b + ")";
        }
    }

    public TextNode(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f text, InterfaceC8816f config, InterfaceC8816f align, InterfaceC8816f overflow, InterfaceC8816f maxLines, InterfaceC8816f lineHeight, LineHeightStyle lineHeightStyle, InterfaceC8816f letterSpacing, C22302f c22302f, InterfaceC8816f multiplierForChineseBracesSize, C22302f c22302f2) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(overflow, "overflow");
        Intrinsics.checkNotNullParameter(maxLines, "maxLines");
        Intrinsics.checkNotNullParameter(lineHeight, "lineHeight");
        Intrinsics.checkNotNullParameter(lineHeightStyle, "lineHeightStyle");
        Intrinsics.checkNotNullParameter(letterSpacing, "letterSpacing");
        Intrinsics.checkNotNullParameter(multiplierForChineseBracesSize, "multiplierForChineseBracesSize");
        this.f27420g = viewAttributes;
        this.f27421h = layoutAttributes;
        this.f27422i = tapAttributes;
        this.f27423j = text;
        this.f27424k = config;
        this.f27425l = align;
        this.f27426m = overflow;
        this.f27427n = maxLines;
        this.f27428o = lineHeight;
        this.f27429p = lineHeightStyle;
        this.f27430q = letterSpacing;
        this.f27431r = c22302f;
        this.f27432s = multiplierForChineseBracesSize;
        this.f27433t = c22302f2;
        this.f27434u = "Text";
    }

    /* renamed from: B */
    public final InterfaceC8816f m33248B() {
        return this.f27425l;
    }

    /* renamed from: C */
    public final InterfaceC8816f m33249C() {
        return this.f27424k;
    }

    /* renamed from: D */
    public final InterfaceC8816f m33250D() {
        return this.f27430q;
    }

    /* renamed from: E */
    public final InterfaceC8816f m33251E() {
        return this.f27428o;
    }

    /* renamed from: F */
    public final LineHeightStyle m33252F() {
        return this.f27429p;
    }

    /* renamed from: G */
    public final InterfaceC8816f m33253G() {
        return this.f27427n;
    }

    /* renamed from: H */
    public final InterfaceC8816f m33254H() {
        return this.f27432s;
    }

    /* renamed from: I */
    public final C22302f m33255I() {
        return this.f27433t;
    }

    /* renamed from: J */
    public final C22302f m33256J() {
        return this.f27431r;
    }

    /* renamed from: K */
    public final InterfaceC8816f m33257K() {
        return this.f27426m;
    }

    /* renamed from: L */
    public final InterfaceC8816f m33258L() {
        return this.f27423j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f27434u;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextNode)) {
            return false;
        }
        TextNode textNode = (TextNode) obj;
        return Intrinsics.areEqual(this.f27420g, textNode.f27420g) && Intrinsics.areEqual(this.f27421h, textNode.f27421h) && Intrinsics.areEqual(this.f27422i, textNode.f27422i) && Intrinsics.areEqual(this.f27423j, textNode.f27423j) && Intrinsics.areEqual(this.f27424k, textNode.f27424k) && Intrinsics.areEqual(this.f27425l, textNode.f27425l) && Intrinsics.areEqual(this.f27426m, textNode.f27426m) && Intrinsics.areEqual(this.f27427n, textNode.f27427n) && Intrinsics.areEqual(this.f27428o, textNode.f27428o) && Intrinsics.areEqual(this.f27429p, textNode.f27429p) && Intrinsics.areEqual(this.f27430q, textNode.f27430q) && Intrinsics.areEqual(this.f27431r, textNode.f27431r) && Intrinsics.areEqual(this.f27432s, textNode.f27432s) && Intrinsics.areEqual(this.f27433t, textNode.f27433t);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((this.f27420g.hashCode() * 31) + this.f27421h.hashCode()) * 31) + this.f27422i.hashCode()) * 31) + this.f27423j.hashCode()) * 31) + this.f27424k.hashCode()) * 31) + this.f27425l.hashCode()) * 31) + this.f27426m.hashCode()) * 31) + this.f27427n.hashCode()) * 31) + this.f27428o.hashCode()) * 31) + this.f27429p.hashCode()) * 31) + this.f27430q.hashCode()) * 31;
        C22302f c22302f = this.f27431r;
        int iHashCode2 = (((iHashCode + (c22302f == null ? 0 : c22302f.hashCode())) * 31) + this.f27432s.hashCode()) * 31;
        C22302f c22302f2 = this.f27433t;
        return iHashCode2 + (c22302f2 != null ? c22302f2.hashCode() : 0);
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f27421h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f27422i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f27420g;
    }

    public String toString() {
        return "TextNode(viewAttributes=" + this.f27420g + ", layoutAttributes=" + this.f27421h + ", tapAttributes=" + this.f27422i + ", text=" + this.f27423j + ", config=" + this.f27424k + ", align=" + this.f27425l + ", overflow=" + this.f27426m + ", maxLines=" + this.f27427n + ", lineHeight=" + this.f27428o + ", lineHeightStyle=" + this.f27429p + ", letterSpacing=" + this.f27430q + ", onTextOverflowStateChanged=" + this.f27431r + ", multiplierForChineseBracesSize=" + this.f27432s + ", onTextLayoutChanged=" + this.f27433t + ")";
    }
}
