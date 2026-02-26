package fusion.biz.yandexMap.runtime.attribute;

import com.fusion.nodes.C8810a;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.parser.atom.builder.FusionAttributesScope;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import fusion.biz.structure.BizAtomTypes;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p592rx.C21316g;
import s90.C21483a;
import uy.AbstractC22301e;

/* loaded from: classes4.dex */
public final class LogoAttribute {

    /* renamed from: c */
    public static final Companion f43082c = new Companion(null);

    /* renamed from: a */
    public final InterfaceC8816f f43083a;

    /* renamed from: b */
    public final InterfaceC8816f f43084b;

    public static final class Alignment {

        /* renamed from: c */
        public static final C14578a f43085c = new C14578a(null);

        /* renamed from: a */
        public final Horizontal f43086a;

        /* renamed from: b */
        public final Vertical f43087b;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Lfusion/biz/yandexMap/runtime/attribute/LogoAttribute$Alignment$Horizontal;", "", "<init>", "(Ljava/lang/String;I)V", "", "toFusion", "()Ljava/lang/String;", "Companion", "a", "Left", "Center", "Right", "yandex-map-runtime_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Horizontal {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Horizontal[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE;
            public static final Horizontal Left = new Horizontal("Left", 0);
            public static final Horizontal Center = new Horizontal("Center", 1);
            public static final Horizontal Right = new Horizontal("Right", 2);

            /* renamed from: fusion.biz.yandexMap.runtime.attribute.LogoAttribute$Alignment$Horizontal$a, reason: from kotlin metadata */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: a */
                public final Horizontal m51224a(Object obj) {
                    return Intrinsics.areEqual(obj, "yandexMap_logo_alignment_horizontal_left") ? Horizontal.Left : Intrinsics.areEqual(obj, "yandexMap_logo_alignment_horizontal_center") ? Horizontal.Center : Intrinsics.areEqual(obj, "yandexMap_logo_alignment_horizontal_right") ? Horizontal.Right : Horizontal.Right;
                }

                public Companion() {
                }
            }

            /* renamed from: fusion.biz.yandexMap.runtime.attribute.LogoAttribute$Alignment$Horizontal$b */
            public /* synthetic */ class C14575b {

                /* renamed from: a */
                public static final /* synthetic */ int[] f43088a;

                static {
                    int[] iArr = new int[Horizontal.values().length];
                    try {
                        iArr[Horizontal.Left.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Horizontal.Center.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Horizontal.Right.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f43088a = iArr;
                }
            }

            private static final /* synthetic */ Horizontal[] $values() {
                return new Horizontal[]{Left, Center, Right};
            }

            static {
                Horizontal[] horizontalArr$values = $values();
                $VALUES = horizontalArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(horizontalArr$values);
                INSTANCE = new Companion(null);
            }

            private Horizontal(String str, int i11) {
            }

            @NotNull
            public static EnumEntries<Horizontal> getEntries() {
                return $ENTRIES;
            }

            public static Horizontal valueOf(String str) {
                return (Horizontal) Enum.valueOf(Horizontal.class, str);
            }

            public static Horizontal[] values() {
                return (Horizontal[]) $VALUES.clone();
            }

            @NotNull
            public final String toFusion() {
                int i11 = C14575b.f43088a[ordinal()];
                if (i11 == 1) {
                    return "yandexMap_logo_alignment_horizontal_left";
                }
                if (i11 == 2) {
                    return "yandexMap_logo_alignment_horizontal_center";
                }
                if (i11 == 3) {
                    return "yandexMap_logo_alignment_horizontal_right";
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lfusion/biz/yandexMap/runtime/attribute/LogoAttribute$Alignment$Vertical;", "", "<init>", "(Ljava/lang/String;I)V", "", "toFusion", "()Ljava/lang/String;", "Companion", "a", "Top", "Bottom", "yandex-map-runtime_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Vertical {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Vertical[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE;
            public static final Vertical Top = new Vertical("Top", 0);
            public static final Vertical Bottom = new Vertical("Bottom", 1);

            /* renamed from: fusion.biz.yandexMap.runtime.attribute.LogoAttribute$Alignment$Vertical$a, reason: from kotlin metadata */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* renamed from: a */
                public final Vertical m51225a(Object obj) {
                    return Intrinsics.areEqual(obj, "yandexMap_logo_alignment_vertical_top") ? Vertical.Top : Intrinsics.areEqual(obj, "yandexMap_logo_alignment_vertical_bottom") ? Vertical.Bottom : Vertical.Bottom;
                }

                public Companion() {
                }
            }

            /* renamed from: fusion.biz.yandexMap.runtime.attribute.LogoAttribute$Alignment$Vertical$b */
            public /* synthetic */ class C14577b {

                /* renamed from: a */
                public static final /* synthetic */ int[] f43089a;

                static {
                    int[] iArr = new int[Vertical.values().length];
                    try {
                        iArr[Vertical.Top.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Vertical.Bottom.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f43089a = iArr;
                }
            }

            private static final /* synthetic */ Vertical[] $values() {
                return new Vertical[]{Top, Bottom};
            }

            static {
                Vertical[] verticalArr$values = $values();
                $VALUES = verticalArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(verticalArr$values);
                INSTANCE = new Companion(null);
            }

            private Vertical(String str, int i11) {
            }

            @NotNull
            public static EnumEntries<Vertical> getEntries() {
                return $ENTRIES;
            }

            public static Vertical valueOf(String str) {
                return (Vertical) Enum.valueOf(Vertical.class, str);
            }

            public static Vertical[] values() {
                return (Vertical[]) $VALUES.clone();
            }

            @NotNull
            public final String toFusion() {
                int i11 = C14577b.f43089a[ordinal()];
                if (i11 == 1) {
                    return "yandexMap_logo_alignment_vertical_top";
                }
                if (i11 == 2) {
                    return "yandexMap_logo_alignment_vertical_bottom";
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        /* renamed from: fusion.biz.yandexMap.runtime.attribute.LogoAttribute$Alignment$a */
        public static final class C14578a {
            public /* synthetic */ C14578a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final Alignment m51226a(Object obj) {
                Map mapEmptyMap = obj instanceof Map ? (Map) obj : null;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                return new Alignment(Horizontal.INSTANCE.m51224a(mapEmptyMap.get("yandexMap_logo_alignment_horizontal")), Vertical.INSTANCE.m51225a(mapEmptyMap.get("yandexMap_logo_alignment_vertical")));
            }

            public C14578a() {
            }
        }

        public Alignment(Horizontal horizontal, Vertical vertical) {
            Intrinsics.checkNotNullParameter(horizontal, "horizontal");
            Intrinsics.checkNotNullParameter(vertical, "vertical");
            this.f43086a = horizontal;
            this.f43087b = vertical;
        }

        /* renamed from: a */
        public final Horizontal m51222a() {
            return this.f43086a;
        }

        /* renamed from: b */
        public final Vertical m51223b() {
            return this.f43087b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Alignment)) {
                return false;
            }
            Alignment alignment = (Alignment) obj;
            return this.f43086a == alignment.f43086a && this.f43087b == alignment.f43087b;
        }

        public int hashCode() {
            return (this.f43086a.hashCode() * 31) + this.f43087b.hashCode();
        }

        public String toString() {
            return "Alignment(horizontal=" + this.f43086a + ", vertical=" + this.f43087b + ")";
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final LogoAttribute m51227a(FusionAttributesScope context_receiver_0, C8810a attrs) {
            Intrinsics.checkNotNullParameter(context_receiver_0, "$context_receiver_0");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            C21483a c21483aM51163n = BizAtomTypes.f43015d.m51163n();
            C21316g c21316gM68955o = c21483aM51163n.m68955o();
            Alignment.C14578a c14578a = Alignment.f43085c;
            InterfaceC8816f interfaceC8816fM33403d = context_receiver_0.m33403d(attrs, c21316gM68955o, c14578a.m51226a(null), new LogoAttribute$Companion$parse$1$1(c14578a));
            C21316g c21316gM68956p = c21483aM51163n.m68956p();
            C14579a.a aVar = C14579a.f43090c;
            return new LogoAttribute(interfaceC8816fM33403d, context_receiver_0.m33403d(attrs, c21316gM68956p, aVar.m51230a(null), new LogoAttribute$Companion$parse$1$2(aVar)));
        }

        public Companion() {
        }
    }

    /* renamed from: fusion.biz.yandexMap.runtime.attribute.LogoAttribute$a */
    public static final class C14579a {

        /* renamed from: c */
        public static final a f43090c = new a(null);

        /* renamed from: a */
        public final AbstractC22301e.b f43091a;

        /* renamed from: b */
        public final AbstractC22301e.b f43092b;

        /* renamed from: fusion.biz.yandexMap.runtime.attribute.LogoAttribute$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v5, types: [uy.e$b] */
            /* renamed from: a */
            public final C14579a m51230a(Object obj) {
                Map mapEmptyMap = obj instanceof Map ? (Map) obj : null;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                AbstractC22301e.b.C23849b c23849b = new AbstractC22301e.b.C23849b(0.0d);
                Object obj2 = mapEmptyMap.get("yandexMap_logo_padding_horizontal");
                Object obj3 = mapEmptyMap.get("yandexMap_logo_padding_vertical");
                ViewNodeFactory.C8855a c8855a = ViewNodeFactory.f27624e;
                AbstractC22301e.b bVarM33479c = c8855a.m33479c(obj2);
                if (bVarM33479c == null) {
                    bVarM33479c = c23849b;
                }
                ?? M33479c = c8855a.m33479c(obj3);
                if (M33479c != 0) {
                    c23849b = M33479c;
                }
                return new C14579a(bVarM33479c, c23849b);
            }

            public a() {
            }
        }

        public C14579a(AbstractC22301e.b bVar, AbstractC22301e.b bVar2) {
            this.f43091a = bVar;
            this.f43092b = bVar2;
        }

        /* renamed from: a */
        public final AbstractC22301e.b m51228a() {
            return this.f43091a;
        }

        /* renamed from: b */
        public final AbstractC22301e.b m51229b() {
            return this.f43092b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C14579a)) {
                return false;
            }
            C14579a c14579a = (C14579a) obj;
            return Intrinsics.areEqual(this.f43091a, c14579a.f43091a) && Intrinsics.areEqual(this.f43092b, c14579a.f43092b);
        }

        public int hashCode() {
            AbstractC22301e.b bVar = this.f43091a;
            int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
            AbstractC22301e.b bVar2 = this.f43092b;
            return iHashCode + (bVar2 != null ? bVar2.hashCode() : 0);
        }

        public String toString() {
            return "Padding(horizontal=" + this.f43091a + ", vertical=" + this.f43092b + ")";
        }
    }

    public LogoAttribute(InterfaceC8816f alignment, InterfaceC8816f padding) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.f43083a = alignment;
        this.f43084b = padding;
    }

    /* renamed from: a */
    public final InterfaceC8816f m51220a() {
        return this.f43083a;
    }

    /* renamed from: b */
    public final InterfaceC8816f m51221b() {
        return this.f43084b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogoAttribute)) {
            return false;
        }
        LogoAttribute logoAttribute = (LogoAttribute) obj;
        return Intrinsics.areEqual(this.f43083a, logoAttribute.f43083a) && Intrinsics.areEqual(this.f43084b, logoAttribute.f43084b);
    }

    public int hashCode() {
        return (this.f43083a.hashCode() * 31) + this.f43084b.hashCode();
    }

    public String toString() {
        return "LogoAttribute(alignment=" + this.f43083a + ", padding=" + this.f43084b + ")";
    }
}
