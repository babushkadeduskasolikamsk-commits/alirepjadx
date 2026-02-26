package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.modules.AbstractC18721b;
import qa0.InterfaceC20416a;
import sa0.AbstractC21500n;
import sa0.InterfaceC21492f;
import ta0.AbstractC21827a;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21831e;
import va0.AbstractC22443a;
import va0.C22450e;
import va0.InterfaceC22452g;

/* renamed from: kotlinx.serialization.json.internal.o0 */
/* loaded from: classes3.dex */
public class C18698o0 extends AbstractC21827a implements InterfaceC22452g {

    /* renamed from: a */
    public final AbstractC22443a f54242a;

    /* renamed from: b */
    public final WriteMode f54243b;

    /* renamed from: c */
    public final AbstractC18669a f54244c;

    /* renamed from: d */
    public final AbstractC18721b f54245d;

    /* renamed from: e */
    public int f54246e;

    /* renamed from: f */
    public a f54247f;

    /* renamed from: g */
    public final C22450e f54248g;

    /* renamed from: h */
    public final JsonElementMarker f54249h;

    /* renamed from: kotlinx.serialization.json.internal.o0$a */
    public static final class a {

        /* renamed from: a */
        public String f54250a;

        public a(String str) {
            this.f54250a = str;
        }
    }

    /* renamed from: kotlinx.serialization.json.internal.o0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f54251a;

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
            try {
                iArr[WriteMode.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f54251a = iArr;
        }
    }

    public C18698o0(AbstractC22443a json, WriteMode mode, AbstractC18669a lexer, InterfaceC21492f descriptor, a aVar) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f54242a = json;
        this.f54243b = mode;
        this.f54244c = lexer;
        this.f54245d = json.mo65355a();
        this.f54246e = -1;
        this.f54247f = aVar;
        C22450e c22450eM71659f = json.m71659f();
        this.f54248g = c22450eM71659f;
        this.f54249h = c22450eM71659f.m71686j() ? null : new JsonElementMarker(descriptor);
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: B */
    public int mo60197B(InterfaceC21492f enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return AbstractC18670a0.m60040j(enumDescriptor, this.f54242a, mo60198E(), " at path " + this.f54244c.f54185b.m60047a());
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: E */
    public String mo60198E() {
        return this.f54248g.m71693q() ? this.f54244c.m60024r() : this.f54244c.m60021o();
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: F */
    public boolean mo60058F() {
        JsonElementMarker jsonElementMarker = this.f54249h;
        return ((jsonElementMarker != null ? jsonElementMarker.m59974b() : false) || AbstractC18669a.m59988O(this.f54244c, false, 1, null)) ? false : true;
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: H */
    public byte mo60199H() {
        long jM60020m = this.f54244c.m60020m();
        byte b11 = (byte) jM60020m;
        if (jM60020m == b11) {
            return b11;
        }
        AbstractC18669a.m59990x(this.f54244c, "Failed to parse byte for input '" + jM60020m + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: K */
    public final void m60200K() {
        if (this.f54244c.mo59997F() != 4) {
            return;
        }
        AbstractC18669a.m59990x(this.f54244c, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: L */
    public final boolean m60201L(InterfaceC21492f interfaceC21492f, int i11) {
        String strM59998G;
        AbstractC22443a abstractC22443a = this.f54242a;
        boolean zMo68987i = interfaceC21492f.mo68987i(i11);
        InterfaceC21492f interfaceC21492fMo68985g = interfaceC21492f.mo68985g(i11);
        if (zMo68987i && !interfaceC21492fMo68985g.mo68980b() && this.f54244c.m60005N(true)) {
            return true;
        }
        if (!Intrinsics.areEqual(interfaceC21492fMo68985g.getKind(), AbstractC21500n.b.f63756a) || ((interfaceC21492fMo68985g.mo68980b() && this.f54244c.m60005N(false)) || (strM59998G = this.f54244c.m59998G(this.f54248g.m71693q())) == null)) {
            return false;
        }
        int iM60039i = AbstractC18670a0.m60039i(interfaceC21492fMo68985g, abstractC22443a, strM59998G);
        boolean z11 = !abstractC22443a.m71659f().m71686j() && interfaceC21492fMo68985g.mo68980b();
        if (iM60039i == -3 && (zMo68987i || z11)) {
            this.f54244c.m60021o();
            return true;
        }
        return false;
    }

    /* renamed from: M */
    public final int m60202M() {
        boolean zM60004M = this.f54244c.m60004M();
        if (!this.f54244c.mo60012e()) {
            if (!zM60004M || this.f54242a.m71659f().m71680d()) {
                return -1;
            }
            AbstractC18717y.m60256h(this.f54244c, "array");
            throw new KotlinNothingValueException();
        }
        int i11 = this.f54246e;
        if (i11 != -1 && !zM60004M) {
            AbstractC18669a.m59990x(this.f54244c, "Expected end of the array or comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i12 = i11 + 1;
        this.f54246e = i12;
        return i12;
    }

    /* renamed from: N */
    public final int m60203N() {
        int i11 = this.f54246e;
        boolean zM60004M = false;
        boolean z11 = i11 % 2 != 0;
        if (!z11) {
            this.f54244c.mo60019l(':');
        } else if (i11 != -1) {
            zM60004M = this.f54244c.m60004M();
        }
        if (!this.f54244c.mo60012e()) {
            if (!zM60004M || this.f54242a.m71659f().m71680d()) {
                return -1;
            }
            AbstractC18717y.m60257i(this.f54244c, null, 1, null);
            throw new KotlinNothingValueException();
        }
        if (z11) {
            if (this.f54246e == -1) {
                AbstractC18669a abstractC18669a = this.f54244c;
                int i12 = abstractC18669a.f54184a;
                if (zM60004M) {
                    AbstractC18669a.m59990x(abstractC18669a, "Unexpected leading comma", i12, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                AbstractC18669a abstractC18669a2 = this.f54244c;
                boolean z12 = zM60004M;
                int i13 = abstractC18669a2.f54184a;
                if (!z12) {
                    AbstractC18669a.m59990x(abstractC18669a2, "Expected comma after the key-value pair", i13, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        int i14 = this.f54246e + 1;
        this.f54246e = i14;
        return i14;
    }

    /* renamed from: O */
    public final int m60204O(InterfaceC21492f interfaceC21492f) {
        int iM60039i;
        boolean zM60004M;
        boolean zM60004M2 = this.f54244c.m60004M();
        while (true) {
            boolean z11 = true;
            if (!this.f54244c.mo60012e()) {
                if (zM60004M2 && !this.f54242a.m71659f().m71680d()) {
                    AbstractC18717y.m60257i(this.f54244c, null, 1, null);
                    throw new KotlinNothingValueException();
                }
                JsonElementMarker jsonElementMarker = this.f54249h;
                if (jsonElementMarker != null) {
                    return jsonElementMarker.m59976d();
                }
                return -1;
            }
            String strM60205P = m60205P();
            this.f54244c.mo60019l(':');
            iM60039i = AbstractC18670a0.m60039i(interfaceC21492f, this.f54242a, strM60205P);
            if (iM60039i == -3) {
                zM60004M = false;
            } else {
                if (!this.f54248g.m71683g() || !m60201L(interfaceC21492f, iM60039i)) {
                    break;
                }
                zM60004M = this.f54244c.m60004M();
                z11 = false;
            }
            zM60004M2 = z11 ? m60206Q(strM60205P) : zM60004M;
        }
        JsonElementMarker jsonElementMarker2 = this.f54249h;
        if (jsonElementMarker2 != null) {
            jsonElementMarker2.m59975c(iM60039i);
        }
        return iM60039i;
    }

    /* renamed from: P */
    public final String m60205P() {
        return this.f54248g.m71693q() ? this.f54244c.m60024r() : this.f54244c.mo60016i();
    }

    /* renamed from: Q */
    public final boolean m60206Q(String str) {
        if (this.f54248g.m71687k() || m60208S(this.f54247f, str)) {
            this.f54244c.m60000I(this.f54248g.m71693q());
        } else {
            this.f54244c.m59992A(str);
        }
        return this.f54244c.m60004M();
    }

    /* renamed from: R */
    public final void m60207R(InterfaceC21492f interfaceC21492f) {
        while (mo60093w(interfaceC21492f) != -1) {
        }
    }

    /* renamed from: S */
    public final boolean m60208S(a aVar, String str) {
        if (aVar == null || !Intrinsics.areEqual(aVar.f54250a, str)) {
            return false;
        }
        aVar.f54250a = null;
        return true;
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: a */
    public AbstractC18721b mo60070a() {
        return this.f54245d;
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: b */
    public InterfaceC21829c mo60071b(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        WriteMode writeModeM60263b = AbstractC18718y0.m60263b(this.f54242a, descriptor);
        this.f54244c.f54185b.m60049c(descriptor);
        this.f54244c.mo60019l(writeModeM60263b.begin);
        m60200K();
        int i11 = b.f54251a[writeModeM60263b.ordinal()];
        return (i11 == 1 || i11 == 2 || i11 == 3) ? new C18698o0(this.f54242a, writeModeM60263b, this.f54244c, descriptor, this.f54247f) : (this.f54243b == writeModeM60263b && this.f54242a.m71659f().m71686j()) ? this : new C18698o0(this.f54242a, writeModeM60263b, this.f54244c, descriptor, this.f54247f);
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21829c
    /* renamed from: c */
    public void mo60072c(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.f54242a.m71659f().m71687k() && descriptor.mo68982d() == 0) {
            m60207R(descriptor);
        }
        if (this.f54244c.m60004M() && !this.f54242a.m71659f().m71680d()) {
            AbstractC18717y.m60256h(this.f54244c, "");
            throw new KotlinNothingValueException();
        }
        this.f54244c.mo60019l(this.f54243b.end);
        this.f54244c.f54185b.m60048b();
    }

    @Override // va0.InterfaceC22452g
    /* renamed from: d */
    public final AbstractC22443a mo60073d() {
        return this.f54242a;
    }

    @Override // va0.InterfaceC22452g
    /* renamed from: h */
    public JsonElement mo60075h() {
        return new JsonTreeReader(this.f54242a.m71659f(), this.f54244c).m59982e();
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: i */
    public int mo60209i() {
        long jM60020m = this.f54244c.m60020m();
        int i11 = (int) jM60020m;
        if (jM60020m == i11) {
            return i11;
        }
        AbstractC18669a.m59990x(this.f54244c, "Failed to parse int for input '" + jM60020m + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: j */
    public InterfaceC21831e mo60076j(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return AbstractC18702q0.m60229b(descriptor) ? new C18715x(this.f54244c, this.f54242a) : super.mo60076j(descriptor);
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: k */
    public Void mo60210k() {
        return null;
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: m */
    public long mo60211m() {
        return this.f54244c.m60020m();
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: q */
    public short mo60212q() {
        long jM60020m = this.f54244c.m60020m();
        short s11 = (short) jM60020m;
        if (jM60020m == s11) {
            return s11;
        }
        AbstractC18669a.m59990x(this.f54244c, "Failed to parse short for input '" + jM60020m + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: r */
    public float mo60213r() throws NumberFormatException {
        AbstractC18669a abstractC18669a = this.f54244c;
        String strM60023q = abstractC18669a.m60023q();
        try {
            float f11 = Float.parseFloat(strM60023q);
            if (this.f54242a.m71659f().m71678b()) {
                return f11;
            }
            if (!Float.isInfinite(f11) && !Float.isNaN(f11)) {
                return f11;
            }
            AbstractC18717y.m60260l(this.f54244c, Float.valueOf(f11));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            AbstractC18669a.m59990x(abstractC18669a, "Failed to parse type 'float' for input '" + strM60023q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: t */
    public double mo60214t() throws NumberFormatException {
        AbstractC18669a abstractC18669a = this.f54244c;
        String strM60023q = abstractC18669a.m60023q();
        try {
            double d11 = Double.parseDouble(strM60023q);
            if (this.f54242a.m71659f().m71678b()) {
                return d11;
            }
            if (!Double.isInfinite(d11) && !Double.isNaN(d11)) {
                return d11;
            }
            AbstractC18717y.m60260l(this.f54244c, Double.valueOf(d11));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            AbstractC18669a.m59990x(abstractC18669a, "Failed to parse type 'double' for input '" + strM60023q + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21829c
    /* renamed from: u */
    public Object mo60215u(InterfaceC21492f descriptor, int i11, InterfaceC20416a deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        boolean z11 = this.f54243b == WriteMode.MAP && (i11 & 1) == 0;
        if (z11) {
            this.f54244c.f54185b.m60050d();
        }
        Object objMo60215u = super.mo60215u(descriptor, i11, deserializer, obj);
        if (z11) {
            this.f54244c.f54185b.m60052f(objMo60215u);
        }
        return objMo60215u;
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: v */
    public boolean mo60216v() {
        return this.f54244c.m60014g();
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: w */
    public int mo60093w(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i11 = b.f54251a[this.f54243b.ordinal()];
        int iM60202M = i11 != 2 ? i11 != 4 ? m60202M() : m60204O(descriptor) : m60203N();
        if (this.f54243b != WriteMode.MAP) {
            this.f54244c.f54185b.m60053g(iM60202M);
        }
        return iM60202M;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0157  */
    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo60089x(qa0.InterfaceC20416a r12) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.C18698o0.mo60089x(qa0.a):java.lang.Object");
    }

    @Override // ta0.AbstractC21827a, ta0.InterfaceC21831e
    /* renamed from: y */
    public char mo60217y() {
        String strM60023q = this.f54244c.m60023q();
        if (strM60023q.length() == 1) {
            return strM60023q.charAt(0);
        }
        AbstractC18669a.m59990x(this.f54244c, "Expected single char, but got '" + strM60023q + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }
}
