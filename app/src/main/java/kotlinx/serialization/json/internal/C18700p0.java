package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.AbstractC18721b;
import qa0.InterfaceC20427l;
import sa0.InterfaceC21492f;
import ta0.AbstractC21828b;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21832f;
import va0.AbstractC22443a;
import va0.C22450e;
import va0.InterfaceC22463r;

/* renamed from: kotlinx.serialization.json.internal.p0 */
/* loaded from: classes3.dex */
public final class C18700p0 extends AbstractC21828b implements InterfaceC22463r {

    /* renamed from: a */
    public final C18695n f54252a;

    /* renamed from: b */
    public final AbstractC22443a f54253b;

    /* renamed from: c */
    public final WriteMode f54254c;

    /* renamed from: d */
    public final InterfaceC22463r[] f54255d;

    /* renamed from: e */
    public final AbstractC18721b f54256e;

    /* renamed from: f */
    public final C22450e f54257f;

    /* renamed from: g */
    public boolean f54258g;

    /* renamed from: h */
    public String f54259h;

    /* renamed from: i */
    public String f54260i;

    /* renamed from: kotlinx.serialization.json.internal.p0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f54261a;

        static {
            int[] iArr = new int[WriteMode.values().length];
            try {
                iArr[WriteMode.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WriteMode.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WriteMode.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f54261a = iArr;
        }
    }

    public C18700p0(C18695n composer, AbstractC22443a json, WriteMode mode, InterfaceC22463r[] interfaceC22463rArr) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.f54252a = composer;
        this.f54253b = json;
        this.f54254c = mode;
        this.f54255d = interfaceC22463rArr;
        this.f54256e = mo60115d().mo65355a();
        this.f54257f = mo60115d().m71659f();
        int iOrdinal = mode.ordinal();
        if (interfaceC22463rArr != null) {
            InterfaceC22463r interfaceC22463r = interfaceC22463rArr[iOrdinal];
            if (interfaceC22463r == null && interfaceC22463r == this) {
                return;
            }
            interfaceC22463rArr[iOrdinal] = this;
        }
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21830d
    /* renamed from: D */
    public void mo60156D(InterfaceC21492f descriptor, int i11, InterfaceC20427l serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (obj != null || this.f54257f.m71686j()) {
            super.mo60156D(descriptor, i11, serializer, obj);
        }
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: E */
    public void mo60136E(int i11) {
        if (this.f54258g) {
            mo60135F(String.valueOf(i11));
        } else {
            this.f54252a.mo60183i(i11);
        }
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: F */
    public void mo60135F(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f54252a.mo60188n(value);
    }

    @Override // ta0.AbstractC21828b
    /* renamed from: G */
    public boolean mo60219G(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i12 = a.f54261a[this.f54254c.ordinal()];
        if (i12 != 1) {
            boolean z11 = false;
            if (i12 != 2) {
                if (i12 != 3) {
                    if (!this.f54252a.m60175a()) {
                        this.f54252a.m60180f(',');
                    }
                    this.f54252a.mo60177c();
                    mo60135F(AbstractC18670a0.m60038h(descriptor, mo60115d(), i11));
                    this.f54252a.m60180f(':');
                    this.f54252a.mo60190p();
                } else {
                    if (i11 == 0) {
                        this.f54258g = true;
                    }
                    if (i11 == 1) {
                        this.f54252a.m60180f(',');
                        this.f54252a.mo60190p();
                        this.f54258g = false;
                    }
                }
            } else if (this.f54252a.m60175a()) {
                this.f54258g = true;
                this.f54252a.mo60177c();
            } else {
                if (i11 % 2 == 0) {
                    this.f54252a.m60180f(',');
                    this.f54252a.mo60177c();
                    z11 = true;
                } else {
                    this.f54252a.m60180f(':');
                    this.f54252a.mo60190p();
                }
                this.f54258g = z11;
            }
        } else {
            if (!this.f54252a.m60175a()) {
                this.f54252a.m60180f(',');
            }
            this.f54252a.mo60177c();
        }
        return true;
    }

    /* renamed from: J */
    public final void m60220J(String str, String str2) {
        this.f54252a.mo60177c();
        mo60135F(str);
        this.f54252a.m60180f(':');
        this.f54252a.mo60190p();
        mo60135F(str2);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: a */
    public AbstractC18721b mo60112a() {
        return this.f54256e;
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: b */
    public InterfaceC21830d mo60114b(InterfaceC21492f descriptor) {
        InterfaceC22463r interfaceC22463r;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        WriteMode writeModeM60263b = AbstractC18718y0.m60263b(mo60115d(), descriptor);
        char c11 = writeModeM60263b.begin;
        if (c11 != 0) {
            this.f54252a.m60180f(c11);
            this.f54252a.mo60176b();
        }
        String str = this.f54259h;
        if (str != null) {
            String strMo68986h = this.f54260i;
            if (strMo68986h == null) {
                strMo68986h = descriptor.mo68986h();
            }
            m60220J(str, strMo68986h);
            this.f54259h = null;
            this.f54260i = null;
        }
        if (this.f54254c == writeModeM60263b) {
            return this;
        }
        InterfaceC22463r[] interfaceC22463rArr = this.f54255d;
        return (interfaceC22463rArr == null || (interfaceC22463r = interfaceC22463rArr[writeModeM60263b.ordinal()]) == null) ? new C18700p0(this.f54252a, mo60115d(), writeModeM60263b, this.f54255d) : interfaceC22463r;
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21830d
    /* renamed from: c */
    public void mo60221c(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.f54254c.end != 0) {
            this.f54252a.mo60191q();
            this.f54252a.mo60178d();
            this.f54252a.m60180f(this.f54254c.end);
        }
    }

    @Override // va0.InterfaceC22463r
    /* renamed from: d */
    public AbstractC22443a mo60115d() {
        return this.f54253b;
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: f */
    public void mo60222f(double d11) {
        if (this.f54258g) {
            mo60135F(String.valueOf(d11));
        } else {
            this.f54252a.m60181g(d11);
        }
        if (this.f54257f.m71678b()) {
            return;
        }
        if (Double.isInfinite(d11) || Double.isNaN(d11)) {
            throw AbstractC18717y.m60250b(Double.valueOf(d11), this.f54252a.f54237a.toString());
        }
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: g */
    public InterfaceC21832f mo60117g(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (AbstractC18702q0.m60229b(descriptor)) {
            C18695n c18703r = this.f54252a;
            if (!(c18703r instanceof C18703r)) {
                c18703r = new C18703r(c18703r.f54237a, this.f54258g);
            }
            return new C18700p0(c18703r, mo60115d(), this.f54254c, (InterfaceC22463r[]) null);
        }
        if (AbstractC18702q0.m60228a(descriptor)) {
            C18695n c18697o = this.f54252a;
            if (!(c18697o instanceof C18697o)) {
                c18697o = new C18697o(c18697o.f54237a, this.f54258g);
            }
            return new C18700p0(c18697o, mo60115d(), this.f54254c, (InterfaceC22463r[]) null);
        }
        if (this.f54259h == null) {
            return super.mo60117g(descriptor);
        }
        this.f54260i = descriptor.mo68986h();
        return this;
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: h */
    public void mo60138h(byte b11) {
        if (this.f54258g) {
            mo60135F(String.valueOf((int) b11));
        } else {
            this.f54252a.mo60179e(b11);
        }
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: n */
    public void mo60139n(long j11) {
        if (this.f54258g) {
            mo60135F(String.valueOf(j11));
        } else {
            this.f54252a.mo60184j(j11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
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
            va0.a r0 = r3.mo60115d()
            va0.e r0 = r0.m71659f()
            boolean r0 = r0.m71692p()
            if (r0 == 0) goto L17
            r4.serialize(r3, r5)
            return
        L17:
            boolean r0 = r4 instanceof ua0.AbstractC22081b
            if (r0 == 0) goto L2c
            va0.a r1 = r3.mo60115d()
            va0.e r1 = r1.m71659f()
            kotlinx.serialization.json.ClassDiscriminatorMode r1 = r1.m71682f()
            kotlinx.serialization.json.ClassDiscriminatorMode r2 = kotlinx.serialization.json.ClassDiscriminatorMode.NONE
            if (r1 == r2) goto L74
            goto L61
        L2c:
            va0.a r1 = r3.mo60115d()
            va0.e r1 = r1.m71659f()
            kotlinx.serialization.json.ClassDiscriminatorMode r1 = r1.m71682f()
            int[] r2 = kotlinx.serialization.json.internal.AbstractC18694m0.a.f54236a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L74
            r2 = 2
            if (r1 == r2) goto L74
            r2 = 3
            if (r1 != r2) goto L6e
            sa0.f r1 = r4.getDescriptor()
            sa0.n r1 = r1.getKind()
            sa0.o$a r2 = sa0.AbstractC21501o.a.f63757a
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 != 0) goto L61
            sa0.o$d r2 = sa0.AbstractC21501o.d.f63760a
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L74
        L61:
            sa0.f r1 = r4.getDescriptor()
            va0.a r2 = r3.mo60115d()
            java.lang.String r1 = kotlinx.serialization.json.internal.AbstractC18694m0.m60173c(r1, r2)
            goto L75
        L6e:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L74:
            r1 = 0
        L75:
            if (r0 == 0) goto Lbb
            r0 = r4
            ua0.b r0 = (ua0.AbstractC22081b) r0
            if (r5 == 0) goto L97
            qa0.l r0 = qa0.AbstractC20421f.m65348b(r0, r3, r5)
            if (r1 == 0) goto L85
            kotlinx.serialization.json.internal.AbstractC18694m0.m60171a(r4, r0, r1)
        L85:
            sa0.f r4 = r0.getDescriptor()
            sa0.n r4 = r4.getKind()
            kotlinx.serialization.json.internal.AbstractC18694m0.m60172b(r4)
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r4)
            r4 = r0
            goto Lbb
        L97:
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
        Lbb:
            if (r1 == 0) goto Lc9
            sa0.f r0 = r4.getDescriptor()
            java.lang.String r0 = r0.mo68986h()
            r3.f54259h = r1
            r3.f54260i = r0
        Lc9:
            r4.serialize(r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.C18700p0.mo60126o(qa0.l, java.lang.Object):void");
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: q */
    public void mo60223q(InterfaceC21492f enumDescriptor, int i11) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        mo60135F(enumDescriptor.mo68983e(i11));
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: r */
    public void mo60130r() {
        this.f54252a.m60185k("null");
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: t */
    public void mo60140t(short s11) {
        if (this.f54258g) {
            mo60135F(String.valueOf((int) s11));
        } else {
            this.f54252a.mo60186l(s11);
        }
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21830d
    /* renamed from: u */
    public boolean mo60133u(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.f54257f.m71685i();
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: v */
    public void mo60224v(boolean z11) {
        if (this.f54258g) {
            mo60135F(String.valueOf(z11));
        } else {
            this.f54252a.m60187m(z11);
        }
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: x */
    public void mo60225x(float f11) {
        if (this.f54258g) {
            mo60135F(String.valueOf(f11));
        } else {
            this.f54252a.m60182h(f11);
        }
        if (this.f54257f.m71678b()) {
            return;
        }
        if (Float.isInfinite(f11) || Float.isNaN(f11)) {
            throw AbstractC18717y.m60250b(Float.valueOf(f11), this.f54252a.f54237a.toString());
        }
    }

    @Override // ta0.AbstractC21828b, ta0.InterfaceC21832f
    /* renamed from: z */
    public void mo60226z(char c11) {
        mo60135F(String.valueOf(c11));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C18700p0(InterfaceC18713w output, AbstractC22443a json, WriteMode mode, InterfaceC22463r[] modeReuseCache) {
        this(AbstractC18707t.m60232a(output, json), json, mode, modeReuseCache);
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(modeReuseCache, "modeReuseCache");
    }
}
