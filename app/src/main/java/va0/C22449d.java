package va0;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.modules.AbstractC18721b;

/* renamed from: va0.d */
/* loaded from: classes3.dex */
public final class C22449d {

    /* renamed from: a */
    public boolean f66738a;

    /* renamed from: b */
    public boolean f66739b;

    /* renamed from: c */
    public boolean f66740c;

    /* renamed from: d */
    public boolean f66741d;

    /* renamed from: e */
    public boolean f66742e;

    /* renamed from: f */
    public String f66743f;

    /* renamed from: g */
    public boolean f66744g;

    /* renamed from: h */
    public String f66745h;

    /* renamed from: i */
    public ClassDiscriminatorMode f66746i;

    /* renamed from: j */
    public boolean f66747j;

    /* renamed from: k */
    public boolean f66748k;

    /* renamed from: l */
    public boolean f66749l;

    /* renamed from: m */
    public boolean f66750m;

    /* renamed from: n */
    public boolean f66751n;

    /* renamed from: o */
    public boolean f66752o;

    /* renamed from: p */
    public boolean f66753p;

    /* renamed from: q */
    public AbstractC18721b f66754q;

    public C22449d(AbstractC22443a json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.f66738a = json.m71659f().m71685i();
        this.f66739b = json.m71659f().m71686j();
        this.f66740c = json.m71659f().m71687k();
        this.f66741d = json.m71659f().m71693q();
        this.f66742e = json.m71659f().m71689m();
        this.f66743f = json.m71659f().m71690n();
        this.f66744g = json.m71659f().m71683g();
        this.f66745h = json.m71659f().m71681e();
        this.f66746i = json.m71659f().m71682f();
        this.f66747j = json.m71659f().m71691o();
        json.m71659f().m71688l();
        this.f66748k = json.m71659f().m71684h();
        this.f66749l = json.m71659f().m71680d();
        this.f66750m = json.m71659f().m71677a();
        this.f66751n = json.m71659f().m71678b();
        this.f66752o = json.m71659f().m71679c();
        this.f66753p = json.m71659f().m71692p();
        this.f66754q = json.mo65355a();
    }

    /* renamed from: a */
    public final C22450e m71671a() {
        if (this.f66753p) {
            if (!Intrinsics.areEqual(this.f66745h, "type")) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
            }
            if (this.f66746i != ClassDiscriminatorMode.POLYMORPHIC) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
            }
        }
        if (this.f66742e) {
            if (!Intrinsics.areEqual(this.f66743f, "    ")) {
                String str = this.f66743f;
                for (int i11 = 0; i11 < str.length(); i11++) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.f66743f).toString());
                    }
                }
            }
        } else if (!Intrinsics.areEqual(this.f66743f, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        return new C22450e(this.f66738a, this.f66740c, this.f66741d, this.f66752o, this.f66742e, this.f66739b, this.f66743f, this.f66744g, this.f66753p, this.f66745h, this.f66751n, this.f66747j, null, this.f66748k, this.f66749l, this.f66750m, this.f66746i);
    }

    /* renamed from: b */
    public final AbstractC18721b m71672b() {
        return this.f66754q;
    }

    /* renamed from: c */
    public final void m71673c(boolean z11) {
        this.f66751n = z11;
    }

    /* renamed from: d */
    public final void m71674d(boolean z11) {
        this.f66738a = z11;
    }

    /* renamed from: e */
    public final void m71675e(boolean z11) {
        this.f66740c = z11;
    }

    /* renamed from: f */
    public final void m71676f(boolean z11) {
        this.f66742e = z11;
    }
}
