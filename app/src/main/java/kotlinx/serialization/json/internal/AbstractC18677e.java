package kotlinx.serialization.json.internal;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.modules.AbstractC18721b;
import sa0.AbstractC21490d;
import sa0.AbstractC21491e;
import sa0.AbstractC21500n;
import sa0.AbstractC21501o;
import sa0.InterfaceC21492f;
import ta0.AbstractC21828b;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21832f;
import ua0.AbstractC22143n1;
import va0.AbstractC22443a;
import va0.AbstractC22454i;
import va0.C22450e;
import va0.C22466u;
import va0.InterfaceC22463r;

/* renamed from: kotlinx.serialization.json.internal.e */
/* loaded from: classes3.dex */
public abstract class AbstractC18677e extends AbstractC22143n1 implements InterfaceC22463r {

    /* renamed from: b */
    public final AbstractC22443a f54201b;

    /* renamed from: c */
    public final Function1 f54202c;

    /* renamed from: d */
    public final C22450e f54203d;

    /* renamed from: e */
    public String f54204e;

    /* renamed from: f */
    public String f54205f;

    /* renamed from: kotlinx.serialization.json.internal.e$a */
    /* loaded from: classes6.dex */
    public static final class a extends AbstractC21828b {

        /* renamed from: b */
        public final /* synthetic */ String f54207b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC21492f f54208c;

        public a(String str, InterfaceC21492f interfaceC21492f) {
            this.f54207b = str;
            this.f54208c = interfaceC21492f;
        }

        @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
        /* renamed from: F */
        public void mo60135F(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            AbstractC18677e.this.mo60095v0(this.f54207b, new C22466u(value, false, this.f54208c));
        }

        @Override // ta0.InterfaceC21832f
        /* renamed from: a */
        public AbstractC18721b mo60112a() {
            return AbstractC18677e.this.mo60115d().mo65355a();
        }
    }

    /* renamed from: kotlinx.serialization.json.internal.e$b */
    /* loaded from: classes6.dex */
    public static final class b extends AbstractC21828b {

        /* renamed from: a */
        public final AbstractC18721b f54209a;

        /* renamed from: c */
        public final /* synthetic */ String f54211c;

        public b(String str) {
            this.f54211c = str;
            this.f54209a = AbstractC18677e.this.mo60115d().mo65355a();
        }

        @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
        /* renamed from: E */
        public void mo60136E(int i11) {
            m60137J(Long.toString(UInt.m74412constructorimpl(i11) & 4294967295L, 10));
        }

        /* renamed from: J */
        public final void m60137J(String s11) {
            Intrinsics.checkNotNullParameter(s11, "s");
            AbstractC18677e.this.mo60095v0(this.f54211c, new C22466u(s11, false, null, 4, null));
        }

        @Override // ta0.InterfaceC21832f
        /* renamed from: a */
        public AbstractC18721b mo60112a() {
            return this.f54209a;
        }

        @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
        /* renamed from: h */
        public void mo60138h(byte b11) {
            m60137J(UByte.m74379toStringimpl(UByte.m74335constructorimpl(b11)));
        }

        @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
        /* renamed from: n */
        public void mo60139n(long j11) {
            m60137J(AbstractC18683h.m60155a(ULong.m74491constructorimpl(j11), 10));
        }

        @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
        /* renamed from: t */
        public void mo60140t(short s11) {
            m60137J(UShort.m74642toStringimpl(UShort.m74598constructorimpl(s11)));
        }
    }

    public /* synthetic */ AbstractC18677e(AbstractC22443a abstractC22443a, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC22443a, function1);
    }

    /* renamed from: e0 */
    public static final Unit m60097e0(AbstractC18677e abstractC18677e, JsonElement node) {
        Intrinsics.checkNotNullParameter(node, "node");
        abstractC18677e.mo60095v0((String) abstractC18677e.m70716U(), node);
        return Unit.INSTANCE;
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: A */
    public void mo60098A() {
    }

    @Override // ua0.AbstractC22196z2
    /* renamed from: T */
    public void mo60110T(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f54202c.invoke(mo60094r0());
    }

    @Override // ua0.AbstractC22143n1
    /* renamed from: Z */
    public String mo60111Z(String parentName, String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: a */
    public final AbstractC18721b mo60112a() {
        return this.f54201b.mo65355a();
    }

    @Override // ua0.AbstractC22143n1
    /* renamed from: a0 */
    public String mo60113a0(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return AbstractC18670a0.m60038h(descriptor, this.f54201b, i11);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: b */
    public InterfaceC21830d mo60114b(InterfaceC21492f descriptor) {
        AbstractC18677e c18688j0;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Function1 function1 = m70717V() == null ? this.f54202c : new Function1() { // from class: kotlinx.serialization.json.internal.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC18677e.m60097e0(this.f54199a, (JsonElement) obj);
            }
        };
        AbstractC21500n kind = descriptor.getKind();
        if (Intrinsics.areEqual(kind, AbstractC21501o.b.f63758a) || (kind instanceof AbstractC21490d)) {
            c18688j0 = new C18688j0(this.f54201b, function1);
        } else if (Intrinsics.areEqual(kind, AbstractC21501o.c.f63759a)) {
            AbstractC22443a abstractC22443a = this.f54201b;
            InterfaceC21492f interfaceC21492fM60262a = AbstractC18718y0.m60262a(descriptor.mo68985g(0), abstractC22443a.mo65355a());
            AbstractC21500n kind2 = interfaceC21492fM60262a.getKind();
            if ((kind2 instanceof AbstractC21491e) || Intrinsics.areEqual(kind2, AbstractC21500n.b.f63756a)) {
                c18688j0 = new C18692l0(this.f54201b, function1);
            } else {
                if (!abstractC22443a.m71659f().m71679c()) {
                    throw AbstractC18717y.m60252d(interfaceC21492fM60262a);
                }
                c18688j0 = new C18688j0(this.f54201b, function1);
            }
        } else {
            c18688j0 = new C18684h0(this.f54201b, function1);
        }
        String str = this.f54204e;
        if (str != null) {
            if (c18688j0 instanceof C18692l0) {
                C18692l0 c18692l0 = (C18692l0) c18688j0;
                c18692l0.mo60095v0(ExperimentGroupDO.COLUMN_KEY, AbstractC22454i.m71700c(str));
                String strMo68986h = this.f54205f;
                if (strMo68986h == null) {
                    strMo68986h = descriptor.mo68986h();
                }
                c18692l0.mo60095v0("value", AbstractC22454i.m71700c(strMo68986h));
            } else {
                String strMo68986h2 = this.f54205f;
                if (strMo68986h2 == null) {
                    strMo68986h2 = descriptor.mo68986h();
                }
                c18688j0.mo60095v0(str, AbstractC22454i.m71700c(strMo68986h2));
            }
            this.f54204e = null;
            this.f54205f = null;
        }
        return c18688j0;
    }

    @Override // va0.InterfaceC22463r
    /* renamed from: d */
    public final AbstractC22443a mo60115d() {
        return this.f54201b;
    }

    @Override // ua0.AbstractC22196z2
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void mo60099I(String tag, boolean z11) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo60095v0(tag, AbstractC22454i.m71698a(Boolean.valueOf(z11)));
    }

    @Override // ua0.AbstractC22196z2, ta0.InterfaceC21832f
    /* renamed from: g */
    public InterfaceC21832f mo60117g(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (m70717V() == null) {
            return new C18676d0(this.f54201b, this.f54202c).mo60117g(descriptor);
        }
        if (this.f54204e != null) {
            this.f54205f = descriptor.mo68986h();
        }
        return super.mo60117g(descriptor);
    }

    @Override // ua0.AbstractC22196z2
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public void mo60100J(String tag, byte b11) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo60095v0(tag, AbstractC22454i.m71699b(Byte.valueOf(b11)));
    }

    @Override // ua0.AbstractC22196z2
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public void mo60101K(String tag, char c11) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo60095v0(tag, AbstractC22454i.m71700c(String.valueOf(c11)));
    }

    @Override // ua0.AbstractC22196z2
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public void mo60102L(String tag, double d11) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo60095v0(tag, AbstractC22454i.m71699b(Double.valueOf(d11)));
        if (this.f54203d.m71678b()) {
            return;
        }
        if (Double.isInfinite(d11) || Double.isNaN(d11)) {
            throw AbstractC18717y.m60251c(Double.valueOf(d11), tag, mo60094r0().toString());
        }
    }

    @Override // ua0.AbstractC22196z2
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void mo60103M(String tag, InterfaceC21492f enumDescriptor, int i11) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        mo60095v0(tag, AbstractC22454i.m71700c(enumDescriptor.mo68983e(i11)));
    }

    @Override // ua0.AbstractC22196z2
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public void mo60104N(String tag, float f11) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo60095v0(tag, AbstractC22454i.m71699b(Float.valueOf(f11)));
        if (this.f54203d.m71678b()) {
            return;
        }
        if (Float.isInfinite(f11) || Float.isNaN(f11)) {
            throw AbstractC18717y.m60251c(Float.valueOf(f11), tag, mo60094r0().toString());
        }
    }

    @Override // ua0.AbstractC22196z2
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public InterfaceC21832f mo60105O(String tag, InterfaceC21492f inlineDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        return AbstractC18702q0.m60229b(inlineDescriptor) ? m60134u0(tag) : AbstractC18702q0.m60228a(inlineDescriptor) ? m60132t0(tag, inlineDescriptor) : super.mo60105O(tag, inlineDescriptor);
    }

    @Override // ua0.AbstractC22196z2
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public void mo60106P(String tag, int i11) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo60095v0(tag, AbstractC22454i.m71699b(Integer.valueOf(i11)));
    }

    @Override // ua0.AbstractC22196z2
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public void mo60107Q(String tag, long j11) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo60095v0(tag, AbstractC22454i.m71699b(Long.valueOf(j11)));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    @Override // ua0.AbstractC22196z2, ta0.InterfaceC21832f
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo60126o(qa0.InterfaceC20427l r4, java.lang.Object r5) {
        /*
            r3 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object r0 = r3.m70717V()
            if (r0 != 0) goto L2b
            sa0.f r0 = r4.getDescriptor()
            kotlinx.serialization.modules.b r1 = r3.mo60112a()
            sa0.f r0 = kotlinx.serialization.json.internal.AbstractC18718y0.m60262a(r0, r1)
            boolean r0 = kotlinx.serialization.json.internal.AbstractC18716x0.m60245b(r0)
            if (r0 != 0) goto L1e
            goto L2b
        L1e:
            kotlinx.serialization.json.internal.d0 r0 = new kotlinx.serialization.json.internal.d0
            va0.a r1 = r3.f54201b
            kotlin.jvm.functions.Function1 r2 = r3.f54202c
            r0.<init>(r1, r2)
            r0.mo60126o(r4, r5)
            return
        L2b:
            va0.a r0 = r3.mo60115d()
            va0.e r0 = r0.m71659f()
            boolean r0 = r0.m71692p()
            if (r0 == 0) goto L3d
            r4.serialize(r3, r5)
            return
        L3d:
            boolean r0 = r4 instanceof ua0.AbstractC22081b
            if (r0 == 0) goto L52
            va0.a r1 = r3.mo60115d()
            va0.e r1 = r1.m71659f()
            kotlinx.serialization.json.ClassDiscriminatorMode r1 = r1.m71682f()
            kotlinx.serialization.json.ClassDiscriminatorMode r2 = kotlinx.serialization.json.ClassDiscriminatorMode.NONE
            if (r1 == r2) goto L9a
            goto L87
        L52:
            va0.a r1 = r3.mo60115d()
            va0.e r1 = r1.m71659f()
            kotlinx.serialization.json.ClassDiscriminatorMode r1 = r1.m71682f()
            int[] r2 = kotlinx.serialization.json.internal.AbstractC18694m0.a.f54236a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L9a
            r2 = 2
            if (r1 == r2) goto L9a
            r2 = 3
            if (r1 != r2) goto L94
            sa0.f r1 = r4.getDescriptor()
            sa0.n r1 = r1.getKind()
            sa0.o$a r2 = sa0.AbstractC21501o.a.f63757a
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 != 0) goto L87
            sa0.o$d r2 = sa0.AbstractC21501o.d.f63760a
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L9a
        L87:
            sa0.f r1 = r4.getDescriptor()
            va0.a r2 = r3.mo60115d()
            java.lang.String r1 = kotlinx.serialization.json.internal.AbstractC18694m0.m60173c(r1, r2)
            goto L9b
        L94:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L9a:
            r1 = 0
        L9b:
            if (r0 == 0) goto Le1
            r0 = r4
            ua0.b r0 = (ua0.AbstractC22081b) r0
            if (r5 == 0) goto Lbd
            qa0.l r0 = qa0.AbstractC20421f.m65348b(r0, r3, r5)
            if (r1 == 0) goto Lab
            kotlinx.serialization.json.internal.AbstractC18694m0.m60171a(r4, r0, r1)
        Lab:
            sa0.f r4 = r0.getDescriptor()
            sa0.n r4 = r4.getKind()
            kotlinx.serialization.json.internal.AbstractC18694m0.m60172b(r4)
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r4)
            r4 = r0
            goto Le1
        Lbd:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Value for serializer "
            r4.append(r5)
            sa0.f r5 = r0.getDescriptor()
            r4.append(r5)
            java.lang.String r5 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        Le1:
            if (r1 == 0) goto Lef
            sa0.f r0 = r4.getDescriptor()
            java.lang.String r0 = r0.mo68986h()
            r3.f54204e = r1
            r3.f54205f = r0
        Lef:
            r4.serialize(r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.AbstractC18677e.mo60126o(qa0.l, java.lang.Object):void");
    }

    /* renamed from: o0 */
    public void m60127o0(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo60095v0(tag, C18668a.INSTANCE);
    }

    @Override // ua0.AbstractC22196z2
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public void mo60108R(String tag, short s11) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        mo60095v0(tag, AbstractC22454i.m71699b(Short.valueOf(s11)));
    }

    @Override // ua0.AbstractC22196z2
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public void mo60109S(String tag, String value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(value, "value");
        mo60095v0(tag, AbstractC22454i.m71700c(value));
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: r */
    public void mo60130r() {
        String str = (String) m70717V();
        if (str == null) {
            this.f54202c.invoke(C18668a.INSTANCE);
        } else {
            m60127o0(str);
        }
    }

    /* renamed from: r0 */
    public abstract JsonElement mo60094r0();

    /* renamed from: s0 */
    public final Function1 m60131s0() {
        return this.f54202c;
    }

    /* renamed from: t0 */
    public final a m60132t0(String str, InterfaceC21492f interfaceC21492f) {
        return new a(str, interfaceC21492f);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: u */
    public boolean mo60133u(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.f54203d.m71685i();
    }

    /* renamed from: u0 */
    public final b m60134u0(String str) {
        return new b(str);
    }

    /* renamed from: v0 */
    public abstract void mo60095v0(String str, JsonElement jsonElement);

    public AbstractC18677e(AbstractC22443a abstractC22443a, Function1 function1) {
        this.f54201b = abstractC22443a;
        this.f54202c = function1;
        this.f54203d = abstractC22443a.m71659f();
    }
}
