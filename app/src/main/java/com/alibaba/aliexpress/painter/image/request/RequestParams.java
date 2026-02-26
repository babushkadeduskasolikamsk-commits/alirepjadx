package com.alibaba.aliexpress.painter.image.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.core.util.C1610e;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;
import com.alibaba.aliexpress.painter.util.C4099d;
import java.util.ArrayList;
import java.util.List;
import p700w7.InterfaceC22685b;
import p735x7.InterfaceC22929i;

/* loaded from: classes4.dex */
public class RequestParams {

    /* renamed from: C */
    public boolean f13931C;

    /* renamed from: E */
    public List f13933E;

    /* renamed from: F */
    public List f13934F;

    /* renamed from: H */
    public List f13936H;

    /* renamed from: a */
    public String f13937a;

    /* renamed from: b */
    public String f13938b;

    /* renamed from: d */
    public int f13940d;

    /* renamed from: e */
    public int f13941e;

    /* renamed from: f */
    public Drawable f13942f;

    /* renamed from: g */
    public Drawable f13943g;

    /* renamed from: l */
    public C4099d.b f13948l;

    /* renamed from: m */
    public int f13949m;

    /* renamed from: n */
    public int f13950n;

    /* renamed from: p */
    public int f13952p;

    /* renamed from: q */
    public int f13953q;

    /* renamed from: r */
    public boolean f13954r;

    /* renamed from: s */
    public boolean f13955s;

    /* renamed from: t */
    public String f13956t;

    /* renamed from: u */
    public String f13957u;

    /* renamed from: w */
    public boolean f13959w;

    /* renamed from: x */
    public PainterScaleType f13960x;

    /* renamed from: y */
    public PainterShapeType f13961y;

    /* renamed from: z */
    public InterfaceC22929i f13962z;

    /* renamed from: c */
    public boolean f13939c = true;

    /* renamed from: h */
    public boolean f13944h = true;

    /* renamed from: i */
    public boolean f13945i = false;

    /* renamed from: j */
    public boolean f13946j = false;

    /* renamed from: k */
    public boolean f13947k = false;

    /* renamed from: o */
    public int f13951o = Integer.MIN_VALUE;

    /* renamed from: A */
    public boolean f13929A = true;

    /* renamed from: B */
    public int f13930B = -1;

    /* renamed from: D */
    public boolean f13932D = true;

    /* renamed from: G */
    public Bitmap.Config f13935G = Bitmap.Config.RGB_565;

    /* renamed from: v */
    public Priority f13958v = Priority.NORMAL;

    public enum Priority {
        IMMEDIATE,
        HIGH,
        NORMAL,
        LOW
    }

    /* renamed from: m */
    public static RequestParams m17213m() {
        return new RequestParams();
    }

    /* renamed from: A */
    public RequestParams m17214A(int i11) {
        this.f13949m = i11;
        return this;
    }

    /* renamed from: B */
    public boolean m17215B() {
        return this.f13944h;
    }

    /* renamed from: C */
    public boolean m17216C() {
        return this.f13946j;
    }

    /* renamed from: D */
    public boolean m17217D() {
        return this.f13932D;
    }

    /* renamed from: E */
    public boolean m17218E() {
        return this.f13931C;
    }

    /* renamed from: F */
    public boolean m17219F() {
        return this.f13947k;
    }

    /* renamed from: G */
    public boolean m17220G() {
        return this.f13945i;
    }

    /* renamed from: H */
    public RequestParams m17221H(boolean z11) {
        this.f13931C = z11;
        return this;
    }

    /* renamed from: I */
    public RequestParams m17222I(boolean z11) {
        this.f13955s = z11;
        return this;
    }

    /* renamed from: J */
    public boolean m17223J() {
        return this.f13955s;
    }

    /* renamed from: K */
    public RequestParams m17224K() {
        if (this.f13940d != 0) {
            throw new IllegalStateException("Placeholder resource already set.");
        }
        if (this.f13942f != null) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.f13939c = false;
        return this;
    }

    /* renamed from: L */
    public RequestParams m17225L(String str) {
        this.f13957u = str;
        return this;
    }

    /* renamed from: M */
    public String m17226M() {
        return this.f13957u;
    }

    /* renamed from: N */
    public RequestParams m17227N(int i11) {
        if (!this.f13939c) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (i11 == 0) {
            throw new IllegalArgumentException("Placeholder image resource invalid.");
        }
        if (this.f13942f != null) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.f13940d = i11;
        return this;
    }

    /* renamed from: O */
    public RequestParams m17228O(Drawable drawable) {
        if (!this.f13939c) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (this.f13940d != 0) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.f13942f = drawable;
        return this;
    }

    /* renamed from: P */
    public Priority m17229P() {
        return this.f13958v;
    }

    /* renamed from: Q */
    public RequestParams m17230Q(Priority priority) {
        this.f13958v = priority;
        return this;
    }

    /* renamed from: R */
    public RequestParams m17231R(boolean z11) {
        this.f13954r = z11;
        return this;
    }

    /* renamed from: S */
    public boolean m17232S() {
        return this.f13954r;
    }

    /* renamed from: T */
    public RequestParams m17233T(InterfaceC22929i interfaceC22929i) {
        this.f13962z = interfaceC22929i;
        return this;
    }

    /* renamed from: U */
    public RequestParams m17234U(PainterScaleType painterScaleType) {
        this.f13960x = painterScaleType;
        return this;
    }

    /* renamed from: V */
    public RequestParams m17235V(PainterShapeType painterShapeType) {
        this.f13961y = painterShapeType;
        return this;
    }

    /* renamed from: W */
    public RequestParams m17236W(String str) {
        this.f13956t = str;
        return this;
    }

    /* renamed from: X */
    public String m17237X() {
        return this.f13956t;
    }

    /* renamed from: Y */
    public RequestParams m17238Y(String str) {
        this.f13938b = str;
        return this;
    }

    /* renamed from: Z */
    public int m17239Z() {
        return this.f13952p;
    }

    /* renamed from: a */
    public RequestParams m17240a(String str, String str2) {
        if (this.f13933E == null) {
            this.f13933E = new ArrayList();
        }
        this.f13933E.add(new C1610e(str, str2));
        return this;
    }

    /* renamed from: a0 */
    public int m17241a0() {
        return this.f13953q;
    }

    /* renamed from: b */
    public RequestParams m17242b(InterfaceC22685b interfaceC22685b) {
        if (interfaceC22685b != null) {
            if (this.f13936H == null) {
                this.f13936H = new ArrayList();
            }
            this.f13936H.add(interfaceC22685b);
        }
        return this;
    }

    /* renamed from: b0 */
    public RequestParams m17243b0(List list) {
        this.f13934F = list;
        return this;
    }

    /* renamed from: c */
    public RequestParams m17244c(C4099d.b bVar) {
        this.f13948l = bVar;
        return this;
    }

    /* renamed from: c0 */
    public List m17245c0() {
        return this.f13934F;
    }

    /* renamed from: d */
    public RequestParams m17246d(boolean z11) {
        this.f13946j = z11;
        return this;
    }

    /* renamed from: d0 */
    public int m17247d0() {
        return this.f13951o;
    }

    /* renamed from: e */
    public RequestParams m17248e(boolean z11) {
        this.f13932D = z11;
        return this;
    }

    /* renamed from: e0 */
    public RequestParams m17249e0(int i11) {
        this.f13951o = i11;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestParams)) {
            return false;
        }
        RequestParams requestParams = (RequestParams) obj;
        String str = this.f13937a;
        if (str == null ? requestParams.f13937a != null : !str.equals(requestParams.f13937a)) {
            return false;
        }
        String str2 = this.f13938b;
        if (str2 == null ? requestParams.f13938b == null : str2.equals(requestParams.f13938b)) {
            return this.f13960x == requestParams.f13960x && this.f13961y == requestParams.f13961y && this.f13935G == requestParams.f13935G;
        }
        return false;
    }

    /* renamed from: f */
    public Bitmap.Config m17250f() {
        return this.f13935G;
    }

    /* renamed from: f0 */
    public RequestParams m17251f0(String str) {
        this.f13937a = str;
        return this;
    }

    /* renamed from: g */
    public RequestParams m17252g(Bitmap.Config config) {
        this.f13935G = config;
        return this;
    }

    /* renamed from: g0 */
    public RequestParams m17253g0(boolean z11) {
        this.f13945i = z11;
        return this;
    }

    /* renamed from: h */
    public int m17254h() {
        return this.f13930B;
    }

    /* renamed from: h0 */
    public int m17255h0() {
        return this.f13950n;
    }

    public int hashCode() {
        String str = this.f13937a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f13938b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        PainterScaleType painterScaleType = this.f13960x;
        int iHashCode3 = (iHashCode2 + (painterScaleType != null ? painterScaleType.hashCode() : 0)) * 31;
        PainterShapeType painterShapeType = this.f13961y;
        int iHashCode4 = (iHashCode3 + (painterShapeType != null ? painterShapeType.hashCode() : 0)) * 31;
        Bitmap.Config config = this.f13935G;
        return iHashCode4 + (config != null ? config.hashCode() : 0);
    }

    /* renamed from: i */
    public RequestParams m17256i(int i11) {
        this.f13930B = i11;
        return this;
    }

    /* renamed from: i0 */
    public RequestParams m17257i0(int i11) {
        this.f13950n = i11;
        return this;
    }

    /* renamed from: j */
    public RequestParams m17258j() {
        this.f13944h = false;
        return this;
    }

    /* renamed from: k */
    public RequestParams m17259k(int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("Error image resource invalid.");
        }
        if (this.f13943g != null) {
            throw new IllegalStateException("Error image already set.");
        }
        this.f13941e = i11;
        return this;
    }

    /* renamed from: l */
    public RequestParams m17260l(Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Error image may not be null.");
        }
        if (this.f13941e != 0) {
            throw new IllegalStateException("Error image already set.");
        }
        this.f13943g = drawable;
        return this;
    }

    /* renamed from: n */
    public C4099d.b m17261n() {
        return this.f13948l;
    }

    /* renamed from: o */
    public Drawable m17262o() {
        return this.f13943g;
    }

    /* renamed from: p */
    public int m17263p() {
        return this.f13941e;
    }

    /* renamed from: q */
    public InterfaceC22929i m17264q() {
        return this.f13962z;
    }

    /* renamed from: r */
    public PainterScaleType m17265r() {
        return this.f13960x;
    }

    /* renamed from: s */
    public PainterShapeType m17266s() {
        return this.f13961y;
    }

    /* renamed from: t */
    public List m17267t() {
        return this.f13936H;
    }

    /* renamed from: u */
    public Drawable m17268u() {
        return this.f13942f;
    }

    /* renamed from: v */
    public int m17269v() {
        return this.f13940d;
    }

    /* renamed from: w */
    public String m17270w() {
        return this.f13938b;
    }

    /* renamed from: x */
    public String m17271x() {
        return this.f13937a;
    }

    /* renamed from: y */
    public List m17272y() {
        return this.f13933E;
    }

    /* renamed from: z */
    public int m17273z() {
        return this.f13949m;
    }
}
