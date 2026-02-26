package va0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.ClassDiscriminatorMode;

/* renamed from: va0.e */
/* loaded from: classes3.dex */
public final class C22450e {

    /* renamed from: a */
    public final boolean f66755a;

    /* renamed from: b */
    public final boolean f66756b;

    /* renamed from: c */
    public final boolean f66757c;

    /* renamed from: d */
    public final boolean f66758d;

    /* renamed from: e */
    public final boolean f66759e;

    /* renamed from: f */
    public final boolean f66760f;

    /* renamed from: g */
    public final String f66761g;

    /* renamed from: h */
    public final boolean f66762h;

    /* renamed from: i */
    public final boolean f66763i;

    /* renamed from: j */
    public final String f66764j;

    /* renamed from: k */
    public final boolean f66765k;

    /* renamed from: l */
    public final boolean f66766l;

    /* renamed from: m */
    public final boolean f66767m;

    /* renamed from: n */
    public final boolean f66768n;

    /* renamed from: o */
    public final boolean f66769o;

    /* renamed from: p */
    public ClassDiscriminatorMode f66770p;

    public C22450e(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, String prettyPrintIndent, boolean z17, boolean z18, String classDiscriminator, boolean z19, boolean z21, InterfaceC22468w interfaceC22468w, boolean z22, boolean z23, boolean z24, ClassDiscriminatorMode classDiscriminatorMode) {
        Intrinsics.checkNotNullParameter(prettyPrintIndent, "prettyPrintIndent");
        Intrinsics.checkNotNullParameter(classDiscriminator, "classDiscriminator");
        Intrinsics.checkNotNullParameter(classDiscriminatorMode, "classDiscriminatorMode");
        this.f66755a = z11;
        this.f66756b = z12;
        this.f66757c = z13;
        this.f66758d = z14;
        this.f66759e = z15;
        this.f66760f = z16;
        this.f66761g = prettyPrintIndent;
        this.f66762h = z17;
        this.f66763i = z18;
        this.f66764j = classDiscriminator;
        this.f66765k = z19;
        this.f66766l = z21;
        this.f66767m = z22;
        this.f66768n = z23;
        this.f66769o = z24;
        this.f66770p = classDiscriminatorMode;
    }

    /* renamed from: a */
    public final boolean m71677a() {
        return this.f66769o;
    }

    /* renamed from: b */
    public final boolean m71678b() {
        return this.f66765k;
    }

    /* renamed from: c */
    public final boolean m71679c() {
        return this.f66758d;
    }

    /* renamed from: d */
    public final boolean m71680d() {
        return this.f66768n;
    }

    /* renamed from: e */
    public final String m71681e() {
        return this.f66764j;
    }

    /* renamed from: f */
    public final ClassDiscriminatorMode m71682f() {
        return this.f66770p;
    }

    /* renamed from: g */
    public final boolean m71683g() {
        return this.f66762h;
    }

    /* renamed from: h */
    public final boolean m71684h() {
        return this.f66767m;
    }

    /* renamed from: i */
    public final boolean m71685i() {
        return this.f66755a;
    }

    /* renamed from: j */
    public final boolean m71686j() {
        return this.f66760f;
    }

    /* renamed from: k */
    public final boolean m71687k() {
        return this.f66756b;
    }

    /* renamed from: l */
    public final InterfaceC22468w m71688l() {
        return null;
    }

    /* renamed from: m */
    public final boolean m71689m() {
        return this.f66759e;
    }

    /* renamed from: n */
    public final String m71690n() {
        return this.f66761g;
    }

    /* renamed from: o */
    public final boolean m71691o() {
        return this.f66766l;
    }

    /* renamed from: p */
    public final boolean m71692p() {
        return this.f66763i;
    }

    /* renamed from: q */
    public final boolean m71693q() {
        return this.f66757c;
    }

    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f66755a + ", ignoreUnknownKeys=" + this.f66756b + ", isLenient=" + this.f66757c + ", allowStructuredMapKeys=" + this.f66758d + ", prettyPrint=" + this.f66759e + ", explicitNulls=" + this.f66760f + ", prettyPrintIndent='" + this.f66761g + "', coerceInputValues=" + this.f66762h + ", useArrayPolymorphism=" + this.f66763i + ", classDiscriminator='" + this.f66764j + "', allowSpecialFloatingPointValues=" + this.f66765k + ", useAlternativeNames=" + this.f66766l + ", namingStrategy=" + ((Object) null) + ", decodeEnumsCaseInsensitive=" + this.f66767m + ", allowTrailingComma=" + this.f66768n + ", allowComments=" + this.f66769o + ", classDiscriminatorMode=" + this.f66770p + ')';
    }

    public /* synthetic */ C22450e(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, String str, boolean z17, boolean z18, String str2, boolean z19, boolean z21, InterfaceC22468w interfaceC22468w, boolean z22, boolean z23, boolean z24, ClassDiscriminatorMode classDiscriminatorMode, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? false : z12, (i11 & 4) != 0 ? false : z13, (i11 & 8) != 0 ? false : z14, (i11 & 16) != 0 ? false : z15, (i11 & 32) != 0 ? true : z16, (i11 & 64) != 0 ? "    " : str, (i11 & 128) != 0 ? false : z17, (i11 & 256) != 0 ? false : z18, (i11 & 512) != 0 ? "type" : str2, (i11 & 1024) != 0 ? false : z19, (i11 & 2048) == 0 ? z21 : true, (i11 & 4096) != 0 ? null : interfaceC22468w, (i11 & 8192) != 0 ? false : z22, (i11 & 16384) != 0 ? false : z23, (i11 & 32768) != 0 ? false : z24, (i11 & 65536) != 0 ? ClassDiscriminatorMode.POLYMORPHIC : classDiscriminatorMode);
    }
}
