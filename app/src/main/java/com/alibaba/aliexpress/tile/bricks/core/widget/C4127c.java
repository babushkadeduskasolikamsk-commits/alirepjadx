package com.alibaba.aliexpress.tile.bricks.core.widget;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Area;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.alibaba.fastjson.JSONObject;
import p243g8.AbstractC14775b;
import p261h8.AbstractC15061f;
import p412m8.AbstractC19052c;
import p412m8.AbstractC19054e;

/* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.c */
/* loaded from: classes4.dex */
public class C4127c implements Cloneable {

    /* renamed from: n */
    public static C4127c f14082n = new C4127c();

    /* renamed from: a */
    public int f14083a;

    /* renamed from: b */
    public int f14084b;

    /* renamed from: c */
    public int f14085c;

    /* renamed from: d */
    public int f14086d;

    /* renamed from: e */
    public float f14087e;

    /* renamed from: f */
    public int f14088f;

    /* renamed from: g */
    public int f14089g;

    /* renamed from: h */
    public int f14090h;

    /* renamed from: i */
    public int f14091i;

    /* renamed from: j */
    public int f14092j;

    /* renamed from: k */
    public int f14093k;

    /* renamed from: l */
    public int f14094l;

    /* renamed from: m */
    public int f14095m;

    /* renamed from: c */
    public static int m17351c(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return 0;
        }
        return str.equals("global_8") ? context.getResources().getDimensionPixelSize(AbstractC14775b.f43681b) : str.equals("global_16") ? context.getResources().getDimensionPixelSize(AbstractC14775b.f43680a) : AbstractC19052c.m61087a(context, str);
    }

    /* renamed from: q */
    public static C4127c m17352q() {
        try {
            return f14082n.clone();
        } catch (CloneNotSupportedException e11) {
            AbstractC15061f.m52608a("LayoutAttributes", e11.getMessage(), new Object[0]);
            return new C4127c();
        }
    }

    /* renamed from: r */
    public static C4127c m17353r(C4127c c4127c) {
        if (c4127c == null) {
            return m17352q();
        }
        try {
            return c4127c.clone();
        } catch (CloneNotSupportedException e11) {
            AbstractC15061f.m52608a("LayoutAttributes", e11.getMessage(), new Object[0]);
            C4127c c4127c2 = new C4127c();
            c4127c2.f14083a = c4127c.f14083a;
            c4127c2.f14085c = c4127c.f14085c;
            c4127c2.f14086d = c4127c.f14086d;
            c4127c2.f14084b = c4127c.f14084b;
            c4127c2.f14087e = c4127c.f14087e;
            c4127c2.m17372z(c4127c.f14088f, c4127c.f14090h, c4127c.f14089g, c4127c.f14091i);
            c4127c2.m17356A(c4127c.f14092j, c4127c.f14094l, c4127c.f14093k, c4127c.f14095m);
            return c4127c2;
        }
    }

    /* renamed from: s */
    public static void m17354s(C4127c c4127c, BaseAreaView baseAreaView, JSONObject jSONObject) {
        String str = jSONObject != null ? (String) jSONObject.get("margin") : null;
        if (str == null) {
            c4127c.f14088f = 0;
            c4127c.f14090h = 0;
            c4127c.f14089g = 0;
            c4127c.f14091i = 0;
            return;
        }
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length >= 4) {
            c4127c.f14088f = m17351c(baseAreaView.getContext(), strArrSplit[3]);
            c4127c.f14090h = m17351c(baseAreaView.getContext(), strArrSplit[0]);
            c4127c.f14089g = m17351c(baseAreaView.getContext(), strArrSplit[1]);
            c4127c.f14091i = m17351c(baseAreaView.getContext(), strArrSplit[2]);
            return;
        }
        c4127c.f14088f = 0;
        c4127c.f14090h = 0;
        c4127c.f14089g = 0;
        c4127c.f14091i = 0;
    }

    /* renamed from: u */
    public static void m17355u(C4127c c4127c, BaseAreaView baseAreaView, JSONObject jSONObject) {
        String str = jSONObject != null ? (String) jSONObject.get("padding") : null;
        if (baseAreaView.getHostView() != baseAreaView) {
            if (str == null) {
                c4127c.f14092j = 0;
                c4127c.f14094l = 0;
                c4127c.f14093k = 0;
                c4127c.f14095m = 0;
                return;
            }
            String[] strArrSplit = str.split(" ");
            if (strArrSplit == null || strArrSplit.length < 4) {
                c4127c.f14092j = 0;
                c4127c.f14094l = 0;
                c4127c.f14093k = 0;
                c4127c.f14095m = 0;
                return;
            }
            c4127c.f14092j = m17351c(baseAreaView.getContext(), strArrSplit[3]);
            c4127c.f14094l = m17351c(baseAreaView.getContext(), strArrSplit[0]);
            c4127c.f14093k = m17351c(baseAreaView.getContext(), strArrSplit[1]);
            c4127c.f14095m = m17351c(baseAreaView.getContext(), strArrSplit[2]);
            return;
        }
        if (str == null) {
            baseAreaView.coverCardViewPadding(jSONObject);
            int[] iArr = baseAreaView.cardViewPaddings;
            c4127c.f14092j = iArr[0];
            c4127c.f14094l = iArr[1];
            c4127c.f14093k = iArr[2];
            c4127c.f14095m = iArr[3];
            return;
        }
        String[] strArrSplit2 = str.split(" ");
        if (strArrSplit2 != null && strArrSplit2.length >= 4) {
            c4127c.f14092j = m17351c(baseAreaView.getContext(), strArrSplit2[3]) + baseAreaView.cardViewPaddings[0];
            c4127c.f14094l = m17351c(baseAreaView.getContext(), strArrSplit2[0]) + baseAreaView.cardViewPaddings[1];
            c4127c.f14093k = m17351c(baseAreaView.getContext(), strArrSplit2[1]) + baseAreaView.cardViewPaddings[2];
            c4127c.f14095m = m17351c(baseAreaView.getContext(), strArrSplit2[2]) + baseAreaView.cardViewPaddings[3];
            return;
        }
        baseAreaView.coverCardViewPadding(jSONObject);
        int[] iArr2 = baseAreaView.cardViewPaddings;
        c4127c.f14092j = iArr2[0];
        c4127c.f14094l = iArr2[1];
        c4127c.f14093k = iArr2[2];
        c4127c.f14095m = iArr2[3];
    }

    /* renamed from: A */
    public void m17356A(int i11, int i12, int i13, int i14) {
        this.f14092j = i11;
        this.f14094l = i12;
        this.f14093k = i13;
        this.f14095m = i14;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C4127c clone() {
        return (C4127c) super.clone();
    }

    /* renamed from: d */
    public int m17358d() {
        return this.f14086d;
    }

    /* renamed from: e */
    public int m17359e() {
        return this.f14084b;
    }

    /* renamed from: f */
    public int m17360f() {
        return this.f14088f + this.f14089g;
    }

    /* renamed from: h */
    public int m17361h() {
        return this.f14092j + this.f14093k;
    }

    /* renamed from: j */
    public int m17362j() {
        return this.f14090h + this.f14091i;
    }

    /* renamed from: l */
    public int m17363l() {
        return this.f14094l + this.f14095m;
    }

    /* renamed from: m */
    public void m17364m(BaseAreaView baseAreaView, Area area, int i11, int i12) {
        JSONObject style = area.getStyle();
        if (style != null) {
            m17365n(baseAreaView, this, style, i11, i12);
            return;
        }
        m17372z(0, 0, 0, 0);
        m17356A(0, 0, 0, 0);
        this.f14087e = Float.NaN;
        this.f14083a = i11;
        this.f14084b = i11;
        this.f14085c = i12;
        this.f14086d = i12;
    }

    /* renamed from: n */
    public void m17365n(BaseAreaView baseAreaView, C4127c c4127c, JSONObject jSONObject, int i11, int i12) {
        if (c4127c == null) {
            c4127c = m17352q();
        }
        C4127c c4127c2 = c4127c;
        int iM61096g = AbstractC19054e.m61096g(baseAreaView.getContext(), jSONObject, "width", i11, i11);
        int iM61096g2 = AbstractC19054e.m61096g(baseAreaView.getContext(), jSONObject, "height", i12, i12);
        if (iM61096g == -1 && i11 > 0) {
            iM61096g = i11;
        }
        if (iM61096g2 == -1 && i12 > 0) {
            iM61096g2 = i12;
        }
        float fM61094e = AbstractC19054e.m61094e(jSONObject, "aspect-ratio", Float.NaN);
        m17354s(c4127c2, baseAreaView, jSONObject);
        m17355u(c4127c2, baseAreaView, jSONObject);
        c4127c2.f14087e = fM61094e;
        if (iM61096g > 0 && iM61096g == i11) {
            iM61096g = i11 - c4127c2.m17360f();
        }
        int i13 = iM61096g;
        if (iM61096g2 > 0 && iM61096g2 == i12) {
            iM61096g2 = i12 - c4127c2.m17362j();
        }
        int i14 = iM61096g2;
        if (i13 > 0 && i14 > 0) {
            if (baseAreaView.getLayoutParams() instanceof VirtualLayoutManager.C4252d) {
                c4127c2.f14084b = i13;
                c4127c2.f14083a = i13 + c4127c2.m17360f();
                c4127c2.f14086d = i14;
                c4127c2.f14085c = i14 + c4127c2.m17362j();
                return;
            }
            c4127c2.f14084b = i13;
            c4127c2.f14083a = i13;
            c4127c2.f14086d = i14;
            c4127c2.f14085c = i14;
            return;
        }
        if (i13 > 0 && i14 == -2) {
            m17366o(baseAreaView, c4127c2, i13, i14, fM61094e);
            return;
        }
        if (i13 == -2 && i14 > 0) {
            m17367p(baseAreaView, c4127c2, i13, i14, fM61094e);
            return;
        }
        c4127c2.f14084b = i13;
        c4127c2.f14083a = i13;
        c4127c2.f14086d = i14;
        c4127c2.f14085c = i14;
    }

    /* renamed from: o */
    public final void m17366o(BaseAreaView baseAreaView, C4127c c4127c, int i11, int i12, float f11) {
        if (baseAreaView.getLayoutParams() instanceof VirtualLayoutManager.C4252d) {
            c4127c.f14084b = i11;
            c4127c.f14083a = i11 + c4127c.m17360f();
            if (Float.isNaN(f11)) {
                c4127c.f14085c = i12;
                c4127c.f14086d = i12;
                return;
            } else {
                int i13 = (int) ((c4127c.f14084b / f11) + 0.5f);
                c4127c.f14086d = i13;
                c4127c.f14085c = i13 + c4127c.m17362j();
                return;
            }
        }
        c4127c.f14084b = i11;
        c4127c.f14083a = i11;
        if (Float.isNaN(f11)) {
            c4127c.f14085c = i12;
            c4127c.f14086d = i12;
        } else {
            int i14 = (int) ((c4127c.f14083a / f11) + 0.5f);
            c4127c.f14085c = i14;
            c4127c.f14086d = i14;
        }
    }

    /* renamed from: p */
    public final void m17367p(BaseAreaView baseAreaView, C4127c c4127c, int i11, int i12, float f11) {
        if (baseAreaView.getLayoutParams() instanceof VirtualLayoutManager.C4252d) {
            c4127c.f14086d = i12;
            c4127c.f14085c = i12 + c4127c.m17362j();
            if (Float.isNaN(f11)) {
                c4127c.f14083a = i11;
                c4127c.f14084b = i11;
                return;
            } else {
                int i13 = (int) ((c4127c.f14086d * f11) + 0.5f);
                c4127c.f14084b = i13;
                c4127c.f14083a = i13 + c4127c.m17360f();
                return;
            }
        }
        c4127c.f14086d = i12;
        c4127c.f14085c = i12;
        if (Float.isNaN(f11)) {
            c4127c.f14083a = i11;
            c4127c.f14084b = i11;
        } else {
            int i14 = (int) ((c4127c.f14085c * f11) + 0.5f);
            c4127c.f14083a = i14;
            c4127c.f14084b = i14;
        }
    }

    /* renamed from: v */
    public void m17368v(int i11) {
        this.f14085c = i11;
    }

    /* renamed from: w */
    public void m17369w(int i11) {
        this.f14083a = i11;
    }

    /* renamed from: x */
    public void m17370x(int i11) {
        this.f14086d = i11;
    }

    /* renamed from: y */
    public void m17371y(int i11) {
        this.f14084b = i11;
    }

    /* renamed from: z */
    public void m17372z(int i11, int i12, int i13, int i14) {
        this.f14088f = i11;
        this.f14090h = i12;
        this.f14089g = i13;
        this.f14091i = i14;
    }
}
