package com.fusion.nodes;

import androidx.paging.AbstractC2394o;
import com.fusion.FusionContext;
import com.fusion.functions.FusionFunction;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p005a1.AbstractC0051k;
import p200ey.AbstractC14313b;
import p780yg.AbstractC23211a;
import uy.AbstractC22301e;

/* renamed from: com.fusion.nodes.b */
/* loaded from: classes.dex */
public interface InterfaceC8820b {

    /* renamed from: a */
    public static final a f27347a = a.f27348a;

    /* renamed from: com.fusion.nodes.b$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f27348a = new a();

        /* renamed from: b */
        public static final InterfaceC8820b[] f27349b = new InterfaceC8820b[0];

        /* renamed from: a */
        public final InterfaceC8820b[] m33179a() {
            return f27349b;
        }
    }

    /* renamed from: com.fusion.nodes.b$b */
    public interface b extends InterfaceC8820b {

        /* renamed from: com.fusion.nodes.b$b$a */
        public static final class a implements b {

            /* renamed from: b */
            public final AbstractC22301e.b.a f27350b;

            public a(AbstractC22301e.b.a value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.f27350b = value;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            /* renamed from: a */
            public Object mo33178a(FusionContext fusionContext, FusionScope fusionScope) {
                return f.m33185a(this, fusionContext, fusionScope);
            }

            @Override // com.fusion.nodes.InterfaceC8820b.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public AbstractC22301e.b.a getValue() {
                return this.f27350b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f27350b, ((a) obj).f27350b);
            }

            public int hashCode() {
                return this.f27350b.hashCode();
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            public boolean isConst() {
                return f.m33186b(this);
            }

            public String toString() {
                return getValue().toString();
            }
        }

        /* renamed from: com.fusion.nodes.b$b$b, reason: collision with other inner class name */
        public static final class C23691b implements b {

            /* renamed from: b */
            public final boolean f27351b;

            public C23691b(boolean z11) {
                this.f27351b = z11;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            /* renamed from: a */
            public Object mo33178a(FusionContext fusionContext, FusionScope fusionScope) {
                return f.m33185a(this, fusionContext, fusionScope);
            }

            @Override // com.fusion.nodes.InterfaceC8820b.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Boolean getValue() {
                return Boolean.valueOf(this.f27351b);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23691b) && this.f27351b == ((C23691b) obj).f27351b;
            }

            public int hashCode() {
                return AbstractC2394o.m11299a(this.f27351b);
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            public boolean isConst() {
                return f.m33186b(this);
            }

            public String toString() {
                return String.valueOf(getValue().booleanValue());
            }
        }

        /* renamed from: com.fusion.nodes.b$b$c */
        /* loaded from: classes4.dex */
        public static final class c implements b {

            /* renamed from: b */
            public final byte[] f27352b;

            public c(byte[] value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.f27352b = value;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            /* renamed from: a */
            public Object mo33178a(FusionContext fusionContext, FusionScope fusionScope) {
                return f.m33185a(this, fusionContext, fusionScope);
            }

            @Override // com.fusion.nodes.InterfaceC8820b.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public byte[] getValue() {
                return this.f27352b;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            public boolean isConst() {
                return f.m33186b(this);
            }

            public String toString() {
                return "ByteArray(size=" + getValue().length + ")";
            }
        }

        /* renamed from: com.fusion.nodes.b$b$d */
        public static final class d implements b {

            /* renamed from: b */
            public final char f27353b;

            public d(char c11) {
                this.f27353b = c11;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            /* renamed from: a */
            public Object mo33178a(FusionContext fusionContext, FusionScope fusionScope) {
                return f.m33185a(this, fusionContext, fusionScope);
            }

            @Override // com.fusion.nodes.InterfaceC8820b.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Character getValue() {
                return Character.valueOf(this.f27353b);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && this.f27353b == ((d) obj).f27353b;
            }

            public int hashCode() {
                return this.f27353b;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            public boolean isConst() {
                return f.m33186b(this);
            }

            public String toString() {
                return String.valueOf(getValue().charValue());
            }
        }

        /* renamed from: com.fusion.nodes.b$b$e */
        public static final class e implements b {

            /* renamed from: b */
            public final long f27354b;

            public e(long j11) {
                this.f27354b = j11;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            /* renamed from: a */
            public Object mo33178a(FusionContext fusionContext, FusionScope fusionScope) {
                return f.m33185a(this, fusionContext, fusionScope);
            }

            @Override // com.fusion.nodes.InterfaceC8820b.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Long getValue() {
                return Long.valueOf(this.f27354b);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && this.f27354b == ((e) obj).f27354b;
            }

            public int hashCode() {
                return AbstractC0051k.m126a(this.f27354b);
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            public boolean isConst() {
                return f.m33186b(this);
            }

            public String toString() {
                return String.valueOf(getValue().longValue());
            }
        }

        /* renamed from: com.fusion.nodes.b$b$f */
        public static final class f {
            /* renamed from: a */
            public static Object m33185a(b bVar, FusionContext context, FusionScope fusionScope) {
                Intrinsics.checkNotNullParameter(context, "context");
                return bVar.getValue();
            }

            /* renamed from: b */
            public static boolean m33186b(b bVar) {
                return true;
            }
        }

        /* renamed from: com.fusion.nodes.b$b$g */
        public static final class g implements b {

            /* renamed from: b */
            public final double f27355b;

            public g(double d11) {
                this.f27355b = d11;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            /* renamed from: a */
            public Object mo33178a(FusionContext fusionContext, FusionScope fusionScope) {
                return f.m33185a(this, fusionContext, fusionScope);
            }

            @Override // com.fusion.nodes.InterfaceC8820b.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Double getValue() {
                return Double.valueOf(this.f27355b);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof g) && Double.compare(this.f27355b, ((g) obj).f27355b) == 0;
            }

            public int hashCode() {
                return AbstractC23211a.m73543a(this.f27355b);
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            public boolean isConst() {
                return f.m33186b(this);
            }

            public String toString() {
                return String.valueOf(getValue().doubleValue());
            }
        }

        /* renamed from: com.fusion.nodes.b$b$h */
        public static final class h implements b {

            /* renamed from: b */
            public final int f27356b;

            public h(int i11) {
                this.f27356b = i11;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            /* renamed from: a */
            public Object mo33178a(FusionContext fusionContext, FusionScope fusionScope) {
                return f.m33185a(this, fusionContext, fusionScope);
            }

            @Override // com.fusion.nodes.InterfaceC8820b.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Integer getValue() {
                return Integer.valueOf(this.f27356b);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof h) && this.f27356b == ((h) obj).f27356b;
            }

            public int hashCode() {
                return this.f27356b;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            public boolean isConst() {
                return f.m33186b(this);
            }

            public String toString() {
                return String.valueOf(getValue().intValue());
            }
        }

        /* renamed from: com.fusion.nodes.b$b$i */
        public static final class i implements b {

            /* renamed from: b */
            public final long f27357b;

            public i(long j11) {
                this.f27357b = j11;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            /* renamed from: a */
            public Object mo33178a(FusionContext fusionContext, FusionScope fusionScope) {
                return f.m33185a(this, fusionContext, fusionScope);
            }

            @Override // com.fusion.nodes.InterfaceC8820b.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Long getValue() {
                return Long.valueOf(this.f27357b);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof i) && this.f27357b == ((i) obj).f27357b;
            }

            public int hashCode() {
                return AbstractC0051k.m126a(this.f27357b);
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            public boolean isConst() {
                return f.m33186b(this);
            }

            public String toString() {
                return String.valueOf(getValue().longValue());
            }
        }

        /* renamed from: com.fusion.nodes.b$b$j */
        public static final class j implements b {

            /* renamed from: b */
            public final AbstractC22301e.b.C23849b f27358b;

            public j(AbstractC22301e.b.C23849b value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.f27358b = value;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            /* renamed from: a */
            public Object mo33178a(FusionContext fusionContext, FusionScope fusionScope) {
                return f.m33185a(this, fusionContext, fusionScope);
            }

            @Override // com.fusion.nodes.InterfaceC8820b.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public AbstractC22301e.b.C23849b getValue() {
                return this.f27358b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof j) && Intrinsics.areEqual(this.f27358b, ((j) obj).f27358b);
            }

            public int hashCode() {
                return this.f27358b.hashCode();
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            public boolean isConst() {
                return f.m33186b(this);
            }

            public String toString() {
                return getValue().toString();
            }
        }

        /* renamed from: com.fusion.nodes.b$b$k */
        public static final class k implements b {

            /* renamed from: b */
            public static final k f27359b = new k();

            /* renamed from: c */
            public static final Object f27360c = null;

            @Override // com.fusion.nodes.InterfaceC8820b
            /* renamed from: a */
            public Object mo33178a(FusionContext fusionContext, FusionScope fusionScope) {
                return f.m33185a(this, fusionContext, fusionScope);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof k);
            }

            @Override // com.fusion.nodes.InterfaceC8820b.b
            public Object getValue() {
                return f27360c;
            }

            public int hashCode() {
                return -1496642231;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            public boolean isConst() {
                return f.m33186b(this);
            }

            public String toString() {
                return String.valueOf(getValue());
            }
        }

        /* renamed from: com.fusion.nodes.b$b$l */
        public static final class l implements b {

            /* renamed from: b */
            public final String f27361b;

            public l(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.f27361b = value;
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            /* renamed from: a */
            public Object mo33178a(FusionContext fusionContext, FusionScope fusionScope) {
                return f.m33185a(this, fusionContext, fusionScope);
            }

            @Override // com.fusion.nodes.InterfaceC8820b.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public String getValue() {
                return this.f27361b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof l) && Intrinsics.areEqual(this.f27361b, ((l) obj).f27361b);
            }

            public int hashCode() {
                return this.f27361b.hashCode();
            }

            @Override // com.fusion.nodes.InterfaceC8820b
            public boolean isConst() {
                return f.m33186b(this);
            }

            public String toString() {
                return getValue();
            }
        }

        Object getValue();
    }

    /* renamed from: com.fusion.nodes.b$d */
    public static final class d implements InterfaceC8820b {

        /* renamed from: b */
        public static final d f27366b = new d();

        /* renamed from: c */
        public static final boolean f27367c = true;

        @Override // com.fusion.nodes.InterfaceC8820b
        /* renamed from: a */
        public Object mo33178a(FusionContext context, FusionScope fusionScope) {
            Intrinsics.checkNotNullParameter(context, "context");
            return null;
        }

        @Override // com.fusion.nodes.InterfaceC8820b
        public boolean isConst() {
            return f27367c;
        }

        public String toString() {
            return String.valueOf(Reflection.getOrCreateKotlinClass(d.class).getSimpleName());
        }
    }

    /* renamed from: a */
    Object mo33178a(FusionContext fusionContext, FusionScope fusionScope);

    boolean isConst();

    /* renamed from: com.fusion.nodes.b$c */
    public static final class c implements InterfaceC8820b {

        /* renamed from: b */
        public final FusionFunction f27362b;

        /* renamed from: c */
        public InterfaceC8820b[] f27363c;

        /* renamed from: d */
        public Object f27364d;

        /* renamed from: e */
        public final boolean f27365e;

        public c(FusionFunction function, InterfaceC8820b[] argNodes) {
            Intrinsics.checkNotNullParameter(function, "function");
            Intrinsics.checkNotNullParameter(argNodes, "argNodes");
            this.f27362b = function;
            this.f27363c = argNodes;
            boolean z11 = false;
            if (function.mo15832b()) {
                int length = argNodes.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        z11 = true;
                        break;
                    } else if (!argNodes[i11].isConst()) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f27365e = z11;
        }

        @Override // com.fusion.nodes.InterfaceC8820b
        /* renamed from: a */
        public Object mo33178a(FusionContext context, FusionScope fusionScope) {
            Intrinsics.checkNotNullParameter(context, "context");
            InterfaceC8820b[] interfaceC8820bArr = this.f27363c;
            if (interfaceC8820bArr == null) {
                return this.f27364d;
            }
            if (!isConst()) {
                return m33192b(context, fusionScope, interfaceC8820bArr);
            }
            Object objM33192b = m33192b(context, fusionScope, interfaceC8820bArr);
            this.f27363c = null;
            this.f27364d = objM33192b;
            return objM33192b;
        }

        /* renamed from: b */
        public final Object m33192b(FusionContext fusionContext, FusionScope fusionScope, InterfaceC8820b[] interfaceC8820bArr) {
            FusionFunction.Args args = new FusionFunction.Args(fusionContext, interfaceC8820bArr);
            AbstractC14313b.m50471f(fusionContext, this, fusionScope);
            Object objMo15833c = this.f27362b.mo15833c(args, fusionContext, fusionScope);
            AbstractC14313b.m50470e(fusionContext, this, objMo15833c, fusionScope);
            return objMo15833c;
        }

        /* renamed from: c */
        public final List m33193c() {
            InterfaceC8820b[] interfaceC8820bArr = this.f27363c;
            if (interfaceC8820bArr != null) {
                return ArraysKt.toList(interfaceC8820bArr);
            }
            throw new IllegalArgumentException("Arguments has been dropped");
        }

        /* renamed from: d */
        public final FusionFunction m33194d() {
            return this.f27362b;
        }

        @Override // com.fusion.nodes.InterfaceC8820b
        public boolean isConst() {
            return this.f27365e;
        }

        public String toString() {
            Object objJoinToString$default;
            InterfaceC8820b[] interfaceC8820bArr = this.f27363c;
            if (interfaceC8820bArr == null || (objJoinToString$default = ArraysKt.joinToString$default(interfaceC8820bArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)) == null) {
                objJoinToString$default = this.f27364d;
            }
            return Reflection.getOrCreateKotlinClass(this.f27362b.getClass()).getSimpleName() + "(" + objJoinToString$default + ")";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public c(FusionFunction function, List argNodes) {
            this(function, (InterfaceC8820b[]) argNodes.toArray(new InterfaceC8820b[0]));
            Intrinsics.checkNotNullParameter(function, "function");
            Intrinsics.checkNotNullParameter(argNodes, "argNodes");
        }
    }
}
