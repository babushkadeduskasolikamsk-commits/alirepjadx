package com.google.android.material.carousel;

import android.content.Context;
import com.google.android.material.carousel.C10841b;
import k10.AbstractC17637e;
import r10.AbstractC20609f;
import r10.C20604a;

/* renamed from: com.google.android.material.carousel.a */
/* loaded from: classes5.dex */
public abstract class AbstractC10840a {
    /* renamed from: a */
    public static float m38400a(float f11, float f12, int i11) {
        return f11 + (Math.max(0, i11 - 1) * f12);
    }

    /* renamed from: b */
    public static float m38401b(float f11, float f12, int i11) {
        return i11 > 0 ? f11 + (f12 / 2.0f) : f11;
    }

    /* renamed from: c */
    public static C10841b m38402c(Context context, float f11, float f12, C20604a c20604a) {
        float f13;
        float f14;
        float fMin = Math.min(m38405f(context) + f11, c20604a.f60706f);
        float f15 = fMin / 2.0f;
        float f16 = 0.0f - f15;
        float fM38401b = m38401b(0.0f, c20604a.f60702b, c20604a.f60703c);
        float fM38409j = m38409j(0.0f, m38400a(fM38401b, c20604a.f60702b, (int) Math.floor(c20604a.f60703c / 2.0f)), c20604a.f60702b, c20604a.f60703c);
        float fM38401b2 = m38401b(fM38409j, c20604a.f60705e, c20604a.f60704d);
        float fM38409j2 = m38409j(fM38409j, m38400a(fM38401b2, c20604a.f60705e, (int) Math.floor(c20604a.f60704d / 2.0f)), c20604a.f60705e, c20604a.f60704d);
        float fM38401b3 = m38401b(fM38409j2, c20604a.f60706f, c20604a.f60707g);
        float fM38409j3 = m38409j(fM38409j2, m38400a(fM38401b3, c20604a.f60706f, c20604a.f60707g), c20604a.f60706f, c20604a.f60707g);
        float fM38401b4 = m38401b(fM38409j3, c20604a.f60705e, c20604a.f60704d);
        float fM38401b5 = m38401b(m38409j(fM38409j3, m38400a(fM38401b4, c20604a.f60705e, (int) Math.ceil(c20604a.f60704d / 2.0f)), c20604a.f60705e, c20604a.f60704d), c20604a.f60702b, c20604a.f60703c);
        float f17 = f15 + f12;
        float fM65925b = AbstractC20609f.m65925b(fMin, c20604a.f60706f, f11);
        float fM65925b2 = AbstractC20609f.m65925b(c20604a.f60702b, c20604a.f60706f, f11);
        float fM65925b3 = AbstractC20609f.m65925b(c20604a.f60705e, c20604a.f60706f, f11);
        C10841b.b bVarM38424a = new C10841b.b(c20604a.f60706f, f12).m38424a(f16, fM65925b, fMin);
        if (c20604a.f60703c > 0) {
            f13 = f17;
            f14 = 2.0f;
            bVarM38424a.m38429f(fM38401b, fM65925b2, c20604a.f60702b, (int) Math.floor(r7 / 2.0f));
        } else {
            f13 = f17;
            f14 = 2.0f;
        }
        if (c20604a.f60704d > 0) {
            bVarM38424a.m38429f(fM38401b2, fM65925b3, c20604a.f60705e, (int) Math.floor(r4 / f14));
        }
        bVarM38424a.m38430g(fM38401b3, 0.0f, c20604a.f60706f, c20604a.f60707g, true);
        if (c20604a.f60704d > 0) {
            bVarM38424a.m38429f(fM38401b4, fM65925b3, c20604a.f60705e, (int) Math.ceil(r4 / f14));
        }
        if (c20604a.f60703c > 0) {
            bVarM38424a.m38429f(fM38401b5, fM65925b2, c20604a.f60702b, (int) Math.ceil(r0 / f14));
        }
        bVarM38424a.m38424a(f13, fM65925b, fMin);
        return bVarM38424a.m38431h();
    }

    /* renamed from: d */
    public static C10841b m38403d(Context context, float f11, float f12, C20604a c20604a, int i11) {
        return i11 == 1 ? m38402c(context, f11, f12, c20604a) : m38404e(context, f11, f12, c20604a);
    }

    /* renamed from: e */
    public static C10841b m38404e(Context context, float f11, float f12, C20604a c20604a) {
        float fMin = Math.min(m38405f(context) + f11, c20604a.f60706f);
        float f13 = fMin / 2.0f;
        float f14 = 0.0f - f13;
        float fM38401b = m38401b(0.0f, c20604a.f60706f, c20604a.f60707g);
        float fM38409j = m38409j(0.0f, m38400a(fM38401b, c20604a.f60706f, c20604a.f60707g), c20604a.f60706f, c20604a.f60707g);
        float fM38401b2 = m38401b(fM38409j, c20604a.f60705e, c20604a.f60704d);
        float fM38401b3 = m38401b(m38409j(fM38409j, fM38401b2, c20604a.f60705e, c20604a.f60704d), c20604a.f60702b, c20604a.f60703c);
        float f15 = f13 + f12;
        float fM65925b = AbstractC20609f.m65925b(fMin, c20604a.f60706f, f11);
        float fM65925b2 = AbstractC20609f.m65925b(c20604a.f60702b, c20604a.f60706f, f11);
        float fM65925b3 = AbstractC20609f.m65925b(c20604a.f60705e, c20604a.f60706f, f11);
        C10841b.b bVarM38430g = new C10841b.b(c20604a.f60706f, f12).m38424a(f14, fM65925b, fMin).m38430g(fM38401b, 0.0f, c20604a.f60706f, c20604a.f60707g, true);
        if (c20604a.f60704d > 0) {
            bVarM38430g.m38425b(fM38401b2, fM65925b3, c20604a.f60705e);
        }
        int i11 = c20604a.f60703c;
        if (i11 > 0) {
            bVarM38430g.m38429f(fM38401b3, fM65925b2, c20604a.f60702b, i11);
        }
        bVarM38430g.m38424a(f15, fM65925b, fMin);
        return bVarM38430g.m38431h();
    }

    /* renamed from: f */
    public static float m38405f(Context context) {
        return context.getResources().getDimension(AbstractC17637e.f50927D);
    }

    /* renamed from: g */
    public static float m38406g(Context context) {
        return context.getResources().getDimension(AbstractC17637e.f50929E);
    }

    /* renamed from: h */
    public static float m38407h(Context context) {
        return context.getResources().getDimension(AbstractC17637e.f50931F);
    }

    /* renamed from: i */
    public static int m38408i(int[] iArr) {
        int i11 = Integer.MIN_VALUE;
        for (int i12 : iArr) {
            if (i12 > i11) {
                i11 = i12;
            }
        }
        return i11;
    }

    /* renamed from: j */
    public static float m38409j(float f11, float f12, float f13, int i11) {
        return i11 > 0 ? f12 + (f13 / 2.0f) : f11;
    }
}
