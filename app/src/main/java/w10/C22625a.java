package w10;

import android.content.Context;
import android.graphics.Color;
import d20.AbstractC13951b;
import k10.AbstractC17635c;
import kotlin.KotlinVersion;
import p598s2.AbstractC21373b;
import t10.AbstractC21671a;

/* renamed from: w10.a */
/* loaded from: classes.dex */
public class C22625a {

    /* renamed from: f */
    public static final int f67257f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a */
    public final boolean f67258a;

    /* renamed from: b */
    public final int f67259b;

    /* renamed from: c */
    public final int f67260c;

    /* renamed from: d */
    public final int f67261d;

    /* renamed from: e */
    public final float f67262e;

    public C22625a(Context context) {
        this(AbstractC13951b.m49392b(context, AbstractC17635c.f50902x, false), AbstractC21671a.m69417b(context, AbstractC17635c.f50901w, 0), AbstractC21671a.m69417b(context, AbstractC17635c.f50900v, 0), AbstractC21671a.m69417b(context, AbstractC17635c.f50894s, 0), context.getResources().getDisplayMetrics().density);
    }

    /* renamed from: a */
    public float m72040a(float f11) {
        if (this.f67262e <= 0.0f || f11 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f11 / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* renamed from: b */
    public int m72041b(int i11, float f11) {
        int i12;
        float fM72040a = m72040a(f11);
        int iAlpha = Color.alpha(i11);
        int iM69426k = AbstractC21671a.m69426k(AbstractC21373b.m68586k(i11, KotlinVersion.MAX_COMPONENT_VALUE), this.f67259b, fM72040a);
        if (fM72040a > 0.0f && (i12 = this.f67260c) != 0) {
            iM69426k = AbstractC21671a.m69425j(iM69426k, AbstractC21373b.m68586k(i12, f67257f));
        }
        return AbstractC21373b.m68586k(iM69426k, iAlpha);
    }

    /* renamed from: c */
    public int m72042c(int i11, float f11) {
        return (this.f67258a && m72045f(i11)) ? m72041b(i11, f11) : i11;
    }

    /* renamed from: d */
    public int m72043d(float f11) {
        return m72042c(this.f67261d, f11);
    }

    /* renamed from: e */
    public boolean m72044e() {
        return this.f67258a;
    }

    /* renamed from: f */
    public final boolean m72045f(int i11) {
        return AbstractC21373b.m68586k(i11, KotlinVersion.MAX_COMPONENT_VALUE) == this.f67261d;
    }

    public C22625a(boolean z11, int i11, int i12, int i13, float f11) {
        this.f67258a = z11;
        this.f67259b = i11;
        this.f67260c = i12;
        this.f67261d = i13;
        this.f67262e = f11;
    }
}
