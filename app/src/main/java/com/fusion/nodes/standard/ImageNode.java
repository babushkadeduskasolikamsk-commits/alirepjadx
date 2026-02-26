package com.fusion.nodes.standard;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;

/* loaded from: classes.dex */
public final class ImageNode extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f27370g;

    /* renamed from: h */
    public final AbstractC8853p.a f27371h;

    /* renamed from: i */
    public final AbstractC8853p.e f27372i;

    /* renamed from: j */
    public final InterfaceC8816f f27373j;

    /* renamed from: k */
    public final InterfaceC8816f f27374k;

    /* renamed from: l */
    public final InterfaceC8816f f27375l;

    /* renamed from: m */
    public final InterfaceC8816f f27376m;

    /* renamed from: n */
    public final InterfaceC8816f f27377n;

    /* renamed from: o */
    public final InterfaceC8816f f27378o;

    /* renamed from: p */
    public final InterfaceC8816f f27379p;

    /* renamed from: q */
    public final InterfaceC8816f f27380q;

    /* renamed from: r */
    public final String f27381r;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lcom/fusion/nodes/standard/ImageNode$ResizeMode;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "AspectFit", "ScaleToFill", "AspectFill", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class ResizeMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ResizeMode[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final ResizeMode AspectFit = new ResizeMode("AspectFit", 0);
        public static final ResizeMode ScaleToFill = new ResizeMode("ScaleToFill", 1);
        public static final ResizeMode AspectFill = new ResizeMode("AspectFill", 2);

        /* renamed from: com.fusion.nodes.standard.ImageNode$ResizeMode$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final ResizeMode m33205a(Object obj) {
                if (obj instanceof String) {
                    return Intrinsics.areEqual(obj, "scaleToFill") ? ResizeMode.ScaleToFill : Intrinsics.areEqual(obj, "aspectFit") ? ResizeMode.AspectFit : Intrinsics.areEqual(obj, "aspectFill") ? ResizeMode.AspectFill : ResizeMode.AspectFit;
                }
                return null;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ ResizeMode[] $values() {
            return new ResizeMode[]{AspectFit, ScaleToFill, AspectFill};
        }

        static {
            ResizeMode[] resizeModeArr$values = $values();
            $VALUES = resizeModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(resizeModeArr$values);
            INSTANCE = new Companion(null);
        }

        private ResizeMode(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<ResizeMode> getEntries() {
            return $ENTRIES;
        }

        public static ResizeMode valueOf(String str) {
            return (ResizeMode) Enum.valueOf(ResizeMode.class, str);
        }

        public static ResizeMode[] values() {
            return (ResizeMode[]) $VALUES.clone();
        }
    }

    /* renamed from: com.fusion.nodes.standard.ImageNode$a */
    public static abstract class AbstractC8824a {

        /* renamed from: a */
        public static final a f27382a = new a(null);

        /* renamed from: com.fusion.nodes.standard.ImageNode$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final AbstractC8824a m33206a(Object obj) {
                if (obj == null) {
                    return null;
                }
                Object objM60518m = AbstractC18807q.m60518m(obj);
                String str = objM60518m instanceof String ? (String) objM60518m : null;
                if (Intrinsics.areEqual(str, "none")) {
                    return c.f27384b;
                }
                if (Intrinsics.areEqual(str, "cross_fade")) {
                    return b.f27383b;
                }
                return null;
            }

            public a() {
            }
        }

        /* renamed from: com.fusion.nodes.standard.ImageNode$a$b */
        public static final class b extends AbstractC8824a {

            /* renamed from: b */
            public static final b f27383b = new b();

            public b() {
                super(null);
            }
        }

        /* renamed from: com.fusion.nodes.standard.ImageNode$a$c */
        public static final class c extends AbstractC8824a {

            /* renamed from: b */
            public static final c f27384b = new c();

            public c() {
                super(null);
            }
        }

        public /* synthetic */ AbstractC8824a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC8824a() {
        }
    }

    /* renamed from: com.fusion.nodes.standard.ImageNode$b */
    public static abstract class AbstractC8825b {

        /* renamed from: a */
        public static final c f27385a = new c(null);

        /* renamed from: com.fusion.nodes.standard.ImageNode$b$a */
        public static final class a extends AbstractC8825b {

            /* renamed from: b */
            public final String f27386b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String asset) {
                super(null);
                Intrinsics.checkNotNullParameter(asset, "asset");
                this.f27386b = asset;
            }

            /* renamed from: a */
            public final String m33207a() {
                return this.f27386b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f27386b, ((a) obj).f27386b);
            }

            public int hashCode() {
                return this.f27386b.hashCode();
            }

            public String toString() {
                return "Asset(asset=" + this.f27386b + ")";
            }
        }

        /* renamed from: com.fusion.nodes.standard.ImageNode$b$b */
        public static final class b extends AbstractC8825b {

            /* renamed from: b */
            public final long f27387b;

            public b(long j11) {
                super(null);
                this.f27387b = j11;
            }

            /* renamed from: a */
            public final long m33208a() {
                return this.f27387b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.f27387b == ((b) obj).f27387b;
            }

            public int hashCode() {
                return AbstractC0051k.m126a(this.f27387b);
            }

            public String toString() {
                return "Color(color=" + this.f27387b + ")";
            }
        }

        /* renamed from: com.fusion.nodes.standard.ImageNode$b$c */
        public static final class c {
            public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final AbstractC8825b m33209a(Object obj) {
                if (obj == null) {
                    return null;
                }
                Object objM60518m = AbstractC18807q.m60518m(obj);
                if (!(objM60518m instanceof Long) && (!(objM60518m instanceof String) || !StringsKt.startsWith$default((CharSequence) objM60518m, '#', false, 2, (Object) null))) {
                    if (objM60518m instanceof String) {
                        return new a((String) objM60518m);
                    }
                    return null;
                }
                Long lM33477a = ViewNodeFactory.f27624e.m33477a(objM60518m);
                if (lM33477a != null) {
                    return new b(lM33477a.longValue());
                }
                return null;
            }

            public c() {
            }
        }

        public /* synthetic */ AbstractC8825b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC8825b() {
        }
    }

    public ImageNode(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f source, InterfaceC8816f placeholder, InterfaceC8816f placeholderTintColor, InterfaceC8816f tintColor, InterfaceC8816f resizeMode, InterfaceC8816f animateChanges, InterfaceC8816f errorPlaceholder, InterfaceC8816f errorPlaceholderTintColor) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(placeholderTintColor, "placeholderTintColor");
        Intrinsics.checkNotNullParameter(tintColor, "tintColor");
        Intrinsics.checkNotNullParameter(resizeMode, "resizeMode");
        Intrinsics.checkNotNullParameter(animateChanges, "animateChanges");
        Intrinsics.checkNotNullParameter(errorPlaceholder, "errorPlaceholder");
        Intrinsics.checkNotNullParameter(errorPlaceholderTintColor, "errorPlaceholderTintColor");
        this.f27370g = viewAttributes;
        this.f27371h = layoutAttributes;
        this.f27372i = tapAttributes;
        this.f27373j = source;
        this.f27374k = placeholder;
        this.f27375l = placeholderTintColor;
        this.f27376m = tintColor;
        this.f27377n = resizeMode;
        this.f27378o = animateChanges;
        this.f27379p = errorPlaceholder;
        this.f27380q = errorPlaceholderTintColor;
        this.f27381r = "Image";
    }

    /* renamed from: B */
    public final InterfaceC8816f m33197B() {
        return this.f27378o;
    }

    /* renamed from: C */
    public final InterfaceC8816f m33198C() {
        return this.f27379p;
    }

    /* renamed from: D */
    public final InterfaceC8816f m33199D() {
        return this.f27380q;
    }

    /* renamed from: E */
    public final InterfaceC8816f m33200E() {
        return this.f27374k;
    }

    /* renamed from: F */
    public final InterfaceC8816f m33201F() {
        return this.f27375l;
    }

    /* renamed from: G */
    public final InterfaceC8816f m33202G() {
        return this.f27377n;
    }

    /* renamed from: H */
    public final InterfaceC8816f m33203H() {
        return this.f27373j;
    }

    /* renamed from: I */
    public final InterfaceC8816f m33204I() {
        return this.f27376m;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f27381r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageNode)) {
            return false;
        }
        ImageNode imageNode = (ImageNode) obj;
        return Intrinsics.areEqual(this.f27370g, imageNode.f27370g) && Intrinsics.areEqual(this.f27371h, imageNode.f27371h) && Intrinsics.areEqual(this.f27372i, imageNode.f27372i) && Intrinsics.areEqual(this.f27373j, imageNode.f27373j) && Intrinsics.areEqual(this.f27374k, imageNode.f27374k) && Intrinsics.areEqual(this.f27375l, imageNode.f27375l) && Intrinsics.areEqual(this.f27376m, imageNode.f27376m) && Intrinsics.areEqual(this.f27377n, imageNode.f27377n) && Intrinsics.areEqual(this.f27378o, imageNode.f27378o) && Intrinsics.areEqual(this.f27379p, imageNode.f27379p) && Intrinsics.areEqual(this.f27380q, imageNode.f27380q);
    }

    public int hashCode() {
        return (((((((((((((((((((this.f27370g.hashCode() * 31) + this.f27371h.hashCode()) * 31) + this.f27372i.hashCode()) * 31) + this.f27373j.hashCode()) * 31) + this.f27374k.hashCode()) * 31) + this.f27375l.hashCode()) * 31) + this.f27376m.hashCode()) * 31) + this.f27377n.hashCode()) * 31) + this.f27378o.hashCode()) * 31) + this.f27379p.hashCode()) * 31) + this.f27380q.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f27371h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f27372i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f27370g;
    }

    public String toString() {
        return "ImageNode(viewAttributes=" + this.f27370g + ", layoutAttributes=" + this.f27371h + ", tapAttributes=" + this.f27372i + ", source=" + this.f27373j + ", placeholder=" + this.f27374k + ", placeholderTintColor=" + this.f27375l + ", tintColor=" + this.f27376m + ", resizeMode=" + this.f27377n + ", animateChanges=" + this.f27378o + ", errorPlaceholder=" + this.f27379p + ", errorPlaceholderTintColor=" + this.f27380q + ")";
    }
}
