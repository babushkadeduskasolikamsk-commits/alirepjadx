package com.fusion.lottie.runtime.parser.node;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.AbstractC18807q;
import kw.InterfaceC18806p;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;
import p780yg.AbstractC23211a;
import uy.C22302f;

/* loaded from: classes4.dex */
public final class LottieAnimationNode extends AbstractC8853p {

    /* renamed from: g */
    public final AbstractC8853p.f f27218g;

    /* renamed from: h */
    public final AbstractC8853p.a f27219h;

    /* renamed from: i */
    public final AbstractC8853p.e f27220i;

    /* renamed from: j */
    public final InterfaceC8816f f27221j;

    /* renamed from: k */
    public final InterfaceC8816f f27222k;

    /* renamed from: l */
    public final InterfaceC8816f f27223l;

    /* renamed from: m */
    public final InterfaceC8816f f27224m;

    /* renamed from: n */
    public final InterfaceC8816f f27225n;

    /* renamed from: o */
    public final InterfaceC8816f f27226o;

    /* renamed from: p */
    public final InterfaceC8816f f27227p;

    /* renamed from: q */
    public final InterfaceC8816f f27228q;

    /* renamed from: r */
    public final C22302f f27229r;

    /* renamed from: s */
    public final InterfaceC8816f f27230s;

    /* renamed from: t */
    public final InterfaceC8816f f27231t;

    /* renamed from: u */
    public final InterfaceC8816f f27232u;

    /* renamed from: v */
    public final InterfaceC8816f f27233v;

    /* renamed from: w */
    public final InterfaceC8816f f27234w;

    /* renamed from: x */
    public final InterfaceC8816f f27235x;

    /* renamed from: y */
    public final String f27236y;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/fusion/lottie/runtime/parser/node/LottieAnimationNode$BackgroundBehavior;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Stop", "Pause", "PauseAndRestore", "ForceFinish", "lottie-runtime_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class BackgroundBehavior {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BackgroundBehavior[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final BackgroundBehavior Stop = new BackgroundBehavior("Stop", 0);
        public static final BackgroundBehavior Pause = new BackgroundBehavior("Pause", 1);
        public static final BackgroundBehavior PauseAndRestore = new BackgroundBehavior("PauseAndRestore", 2);
        public static final BackgroundBehavior ForceFinish = new BackgroundBehavior("ForceFinish", 3);

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$BackgroundBehavior$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final BackgroundBehavior m33040a(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                if (Intrinsics.areEqual(obj, UCCore.EVENT_STOP)) {
                    return BackgroundBehavior.Stop;
                }
                if (Intrinsics.areEqual(obj, "pause")) {
                    return BackgroundBehavior.Pause;
                }
                if (Intrinsics.areEqual(obj, "pauseAndRestore")) {
                    return BackgroundBehavior.PauseAndRestore;
                }
                if (Intrinsics.areEqual(obj, "forceFinish")) {
                    return BackgroundBehavior.ForceFinish;
                }
                return null;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ BackgroundBehavior[] $values() {
            return new BackgroundBehavior[]{Stop, Pause, PauseAndRestore, ForceFinish};
        }

        static {
            BackgroundBehavior[] backgroundBehaviorArr$values = $values();
            $VALUES = backgroundBehaviorArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(backgroundBehaviorArr$values);
            INSTANCE = new Companion(null);
        }

        private BackgroundBehavior(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<BackgroundBehavior> getEntries() {
            return $ENTRIES;
        }

        public static BackgroundBehavior valueOf(String str) {
            return (BackgroundBehavior) Enum.valueOf(BackgroundBehavior.class, str);
        }

        public static BackgroundBehavior[] values() {
            return (BackgroundBehavior[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lcom/fusion/lottie/runtime/parser/node/LottieAnimationNode$Direction;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Forward", "Backward", "AutoReverse", "lottie-runtime_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Direction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Direction[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final Direction Forward = new Direction("Forward", 0);
        public static final Direction Backward = new Direction("Backward", 1);
        public static final Direction AutoReverse = new Direction("AutoReverse", 2);

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$Direction$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final Direction m33041a(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                if (Intrinsics.areEqual(obj, "forward")) {
                    return Direction.Forward;
                }
                if (Intrinsics.areEqual(obj, "backward")) {
                    return Direction.Backward;
                }
                if (Intrinsics.areEqual(obj, "autoReverse")) {
                    return Direction.AutoReverse;
                }
                return null;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ Direction[] $values() {
            return new Direction[]{Forward, Backward, AutoReverse};
        }

        static {
            Direction[] directionArr$values = $values();
            $VALUES = directionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(directionArr$values);
            INSTANCE = new Companion(null);
        }

        private Direction(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Direction> getEntries() {
            return $ENTRIES;
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lcom/fusion/lottie/runtime/parser/node/LottieAnimationNode$ResizeMode;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "AspectFit", "ScaleToFill", "AspectFill", "lottie-runtime_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class ResizeMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ResizeMode[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final ResizeMode AspectFit = new ResizeMode("AspectFit", 0);
        public static final ResizeMode ScaleToFill = new ResizeMode("ScaleToFill", 1);
        public static final ResizeMode AspectFill = new ResizeMode("AspectFill", 2);

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$ResizeMode$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final ResizeMode m33042a(Object obj) {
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

    /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$a */
    public interface InterfaceC8795a {

        /* renamed from: a */
        public static final a f27237a = a.f27238a;

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$a$a */
        public static final class a {

            /* renamed from: a */
            public static final /* synthetic */ a f27238a = new a();

            /* renamed from: a */
            public final InterfaceC8795a m33043a(Object obj) {
                if (obj instanceof InterfaceC8795a) {
                    return (InterfaceC8795a) obj;
                }
                return null;
            }
        }

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$a$b */
        public static final class b implements InterfaceC8795a, InterfaceC18806p {

            /* renamed from: b */
            public final int f27239b;

            public b(int i11) {
                this.f27239b = i11;
            }

            /* renamed from: a */
            public final int m33044a() {
                return this.f27239b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.f27239b == ((b) obj).f27239b;
            }

            public int hashCode() {
                return this.f27239b;
            }

            public String toString() {
                return "Frame(frame=" + this.f27239b + ")";
            }
        }

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$a$c */
        public static final class c implements InterfaceC8795a, InterfaceC18806p {

            /* renamed from: b */
            public final String f27240b;

            public c(String marker) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                this.f27240b = marker;
            }

            /* renamed from: a */
            public final String m33045a() {
                return this.f27240b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f27240b, ((c) obj).f27240b);
            }

            public int hashCode() {
                return this.f27240b.hashCode();
            }

            public String toString() {
                return "Marker(marker=" + this.f27240b + ")";
            }
        }

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$a$d */
        public static final class d implements InterfaceC8795a, InterfaceC18806p {

            /* renamed from: b */
            public final double f27241b;

            public d(double d11) {
                this.f27241b = d11;
            }

            /* renamed from: a */
            public final double m33046a() {
                return this.f27241b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Double.compare(this.f27241b, ((d) obj).f27241b) == 0;
            }

            public int hashCode() {
                return AbstractC23211a.m73543a(this.f27241b);
            }

            public String toString() {
                return "Progress(progress=" + this.f27241b + ")";
            }
        }
    }

    /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$b */
    public static abstract class AbstractC8796b {

        /* renamed from: a */
        public static final c f27242a = new c(null);

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$b$a */
        public static final class a extends AbstractC8796b {

            /* renamed from: b */
            public final String f27243b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String asset) {
                super(null);
                Intrinsics.checkNotNullParameter(asset, "asset");
                this.f27243b = asset;
            }

            /* renamed from: a */
            public final String m33047a() {
                return this.f27243b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f27243b, ((a) obj).f27243b);
            }

            public int hashCode() {
                return this.f27243b.hashCode();
            }

            public String toString() {
                return "Asset(asset=" + this.f27243b + ")";
            }
        }

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$b$b */
        public static final class b extends AbstractC8796b {

            /* renamed from: b */
            public final long f27244b;

            public b(long j11) {
                super(null);
                this.f27244b = j11;
            }

            /* renamed from: a */
            public final long m33048a() {
                return this.f27244b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.f27244b == ((b) obj).f27244b;
            }

            public int hashCode() {
                return AbstractC0051k.m126a(this.f27244b);
            }

            public String toString() {
                return "Color(color=" + this.f27244b + ")";
            }
        }

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$b$c */
        public static final class c {
            public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final AbstractC8796b m33049a(Object obj) {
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

        public /* synthetic */ AbstractC8796b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC8796b() {
        }
    }

    /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$c */
    public interface InterfaceC8797c {

        /* renamed from: a */
        public static final a f27245a = a.f27246a;

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$c$a */
        public static final class a {

            /* renamed from: a */
            public static final /* synthetic */ a f27246a = new a();

            /* renamed from: a */
            public final InterfaceC8797c m33050a(Object obj) {
                if (Intrinsics.areEqual(obj, (Object) (-1))) {
                    return c.f27248b;
                }
                if (obj instanceof Long) {
                    return new b((int) ((Number) obj).longValue());
                }
                if (obj instanceof Integer) {
                    return new b(((Number) obj).intValue());
                }
                return null;
            }
        }

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$c$b */
        public static final class b implements InterfaceC8797c {

            /* renamed from: b */
            public final int f27247b;

            public b(int i11) {
                this.f27247b = i11;
            }

            /* renamed from: a */
            public final int m33051a() {
                return this.f27247b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.f27247b == ((b) obj).f27247b;
            }

            public int hashCode() {
                return this.f27247b;
            }

            public String toString() {
                return "Count(value=" + this.f27247b + ")";
            }
        }

        /* renamed from: com.fusion.lottie.runtime.parser.node.LottieAnimationNode$c$c */
        public static final class c implements InterfaceC8797c {

            /* renamed from: b */
            public static final c f27248b = new c();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return 1736682347;
            }

            public String toString() {
                return "Loop";
            }
        }
    }

    public LottieAnimationNode(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f source, InterfaceC8816f placeholder, InterfaceC8816f placeholderTintColor, InterfaceC8816f errorPlaceholder, InterfaceC8816f errorPlaceholderTintColor, InterfaceC8816f resizeMode, InterfaceC8816f animationSpeed, InterfaceC8816f backgroundBehavior, C22302f c22302f, InterfaceC8816f repeat, InterfaceC8816f direction, InterfaceC8816f isPlaying, InterfaceC8816f min, InterfaceC8816f max, InterfaceC8816f textReplacer) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(placeholderTintColor, "placeholderTintColor");
        Intrinsics.checkNotNullParameter(errorPlaceholder, "errorPlaceholder");
        Intrinsics.checkNotNullParameter(errorPlaceholderTintColor, "errorPlaceholderTintColor");
        Intrinsics.checkNotNullParameter(resizeMode, "resizeMode");
        Intrinsics.checkNotNullParameter(animationSpeed, "animationSpeed");
        Intrinsics.checkNotNullParameter(backgroundBehavior, "backgroundBehavior");
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(isPlaying, "isPlaying");
        Intrinsics.checkNotNullParameter(min, "min");
        Intrinsics.checkNotNullParameter(max, "max");
        Intrinsics.checkNotNullParameter(textReplacer, "textReplacer");
        this.f27218g = viewAttributes;
        this.f27219h = layoutAttributes;
        this.f27220i = tapAttributes;
        this.f27221j = source;
        this.f27222k = placeholder;
        this.f27223l = placeholderTintColor;
        this.f27224m = errorPlaceholder;
        this.f27225n = errorPlaceholderTintColor;
        this.f27226o = resizeMode;
        this.f27227p = animationSpeed;
        this.f27228q = backgroundBehavior;
        this.f27229r = c22302f;
        this.f27230s = repeat;
        this.f27231t = direction;
        this.f27232u = isPlaying;
        this.f27233v = min;
        this.f27234w = max;
        this.f27235x = textReplacer;
        this.f27236y = "LottieAnimation";
    }

    /* renamed from: B */
    public final void m33022B(boolean z11) {
        C22302f c22302f = this.f27229r;
        if (c22302f != null) {
            c22302f.m71180c(Boolean.valueOf(z11));
        }
    }

    /* renamed from: C */
    public final InterfaceC8816f m33023C() {
        return this.f27227p;
    }

    /* renamed from: D */
    public final InterfaceC8816f m33024D() {
        return this.f27231t;
    }

    /* renamed from: E */
    public final InterfaceC8816f m33025E() {
        return this.f27224m;
    }

    /* renamed from: F */
    public final InterfaceC8816f m33026F() {
        return this.f27225n;
    }

    /* renamed from: G */
    public final InterfaceC8816f m33027G() {
        return this.f27234w;
    }

    /* renamed from: H */
    public final InterfaceC8816f m33028H() {
        return this.f27233v;
    }

    /* renamed from: I */
    public final InterfaceC8816f m33029I() {
        return this.f27222k;
    }

    /* renamed from: J */
    public final InterfaceC8816f m33030J() {
        return this.f27223l;
    }

    /* renamed from: K */
    public final InterfaceC8816f m33031K() {
        return this.f27230s;
    }

    /* renamed from: L */
    public final InterfaceC8816f m33032L() {
        return this.f27226o;
    }

    /* renamed from: M */
    public final InterfaceC8816f m33033M() {
        return this.f27221j;
    }

    /* renamed from: N */
    public final InterfaceC8816f m33034N() {
        return this.f27235x;
    }

    /* renamed from: O */
    public final InterfaceC8816f m33035O() {
        return this.f27232u;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f27236y;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LottieAnimationNode)) {
            return false;
        }
        LottieAnimationNode lottieAnimationNode = (LottieAnimationNode) obj;
        return Intrinsics.areEqual(this.f27218g, lottieAnimationNode.f27218g) && Intrinsics.areEqual(this.f27219h, lottieAnimationNode.f27219h) && Intrinsics.areEqual(this.f27220i, lottieAnimationNode.f27220i) && Intrinsics.areEqual(this.f27221j, lottieAnimationNode.f27221j) && Intrinsics.areEqual(this.f27222k, lottieAnimationNode.f27222k) && Intrinsics.areEqual(this.f27223l, lottieAnimationNode.f27223l) && Intrinsics.areEqual(this.f27224m, lottieAnimationNode.f27224m) && Intrinsics.areEqual(this.f27225n, lottieAnimationNode.f27225n) && Intrinsics.areEqual(this.f27226o, lottieAnimationNode.f27226o) && Intrinsics.areEqual(this.f27227p, lottieAnimationNode.f27227p) && Intrinsics.areEqual(this.f27228q, lottieAnimationNode.f27228q) && Intrinsics.areEqual(this.f27229r, lottieAnimationNode.f27229r) && Intrinsics.areEqual(this.f27230s, lottieAnimationNode.f27230s) && Intrinsics.areEqual(this.f27231t, lottieAnimationNode.f27231t) && Intrinsics.areEqual(this.f27232u, lottieAnimationNode.f27232u) && Intrinsics.areEqual(this.f27233v, lottieAnimationNode.f27233v) && Intrinsics.areEqual(this.f27234w, lottieAnimationNode.f27234w) && Intrinsics.areEqual(this.f27235x, lottieAnimationNode.f27235x);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((this.f27218g.hashCode() * 31) + this.f27219h.hashCode()) * 31) + this.f27220i.hashCode()) * 31) + this.f27221j.hashCode()) * 31) + this.f27222k.hashCode()) * 31) + this.f27223l.hashCode()) * 31) + this.f27224m.hashCode()) * 31) + this.f27225n.hashCode()) * 31) + this.f27226o.hashCode()) * 31) + this.f27227p.hashCode()) * 31) + this.f27228q.hashCode()) * 31;
        C22302f c22302f = this.f27229r;
        return ((((((((((((iHashCode + (c22302f == null ? 0 : c22302f.hashCode())) * 31) + this.f27230s.hashCode()) * 31) + this.f27231t.hashCode()) * 31) + this.f27232u.hashCode()) * 31) + this.f27233v.hashCode()) * 31) + this.f27234w.hashCode()) * 31) + this.f27235x.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f27219h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f27220i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f27218g;
    }

    public String toString() {
        return "LottieAnimationNode(viewAttributes=" + this.f27218g + ", layoutAttributes=" + this.f27219h + ", tapAttributes=" + this.f27220i + ", source=" + this.f27221j + ", placeholder=" + this.f27222k + ", placeholderTintColor=" + this.f27223l + ", errorPlaceholder=" + this.f27224m + ", errorPlaceholderTintColor=" + this.f27225n + ", resizeMode=" + this.f27226o + ", animationSpeed=" + this.f27227p + ", backgroundBehavior=" + this.f27228q + ", onAnimationStateChanged=" + this.f27229r + ", repeat=" + this.f27230s + ", direction=" + this.f27231t + ", isPlaying=" + this.f27232u + ", min=" + this.f27233v + ", max=" + this.f27234w + ", textReplacer=" + this.f27235x + ")";
    }
}
