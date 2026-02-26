package p688vw;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: vw.a */
/* loaded from: classes4.dex */
public final class C22592a implements LineHeightSpan {

    /* renamed from: a */
    public final float f67189a;

    /* renamed from: b */
    public final int f67190b;

    /* renamed from: c */
    public final int f67191c;

    /* renamed from: d */
    public final boolean f67192d;

    /* renamed from: e */
    public final boolean f67193e;

    /* renamed from: f */
    public final float f67194f;

    /* renamed from: g */
    public int f67195g = Integer.MIN_VALUE;

    /* renamed from: h */
    public int f67196h = Integer.MIN_VALUE;

    /* renamed from: i */
    public int f67197i = Integer.MIN_VALUE;

    /* renamed from: j */
    public int f67198j = Integer.MIN_VALUE;

    /* renamed from: k */
    public int f67199k;

    /* renamed from: l */
    public int f67200l;

    public C22592a(float f11, int i11, int i12, boolean z11, boolean z12, float f12) {
        this.f67189a = f11;
        this.f67190b = i11;
        this.f67191c = i12;
        this.f67192d = z11;
        this.f67193e = z12;
        this.f67194f = f12;
        if ((0.0f > f12 || f12 > 1.0f) && f12 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    /* renamed from: a */
    public final void m71993a(Paint.FontMetricsInt fontMetricsInt) {
        int iCeil = (int) Math.ceil(this.f67189a);
        int iM71994a = iCeil - AbstractC22593b.m71994a(fontMetricsInt);
        float fAbs = this.f67194f;
        if (fAbs == -1.0f) {
            fAbs = Math.abs(fontMetricsInt.ascent) / AbstractC22593b.m71994a(fontMetricsInt);
        }
        int iCeil2 = (int) (iM71994a <= 0 ? Math.ceil(iM71994a * fAbs) : Math.ceil(iM71994a * (1.0f - fAbs)));
        int i11 = fontMetricsInt.descent;
        int i12 = iCeil2 + i11;
        this.f67197i = i12;
        int i13 = i12 - iCeil;
        this.f67196h = i13;
        if (this.f67192d) {
            i13 = fontMetricsInt.ascent;
        }
        this.f67195g = i13;
        if (this.f67193e) {
            i12 = i11;
        }
        this.f67198j = i12;
        this.f67199k = fontMetricsInt.ascent - i13;
        this.f67200l = i12 - i11;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence text, int i11, int i12, int i13, int i14, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(fontMetricsInt, "fontMetricsInt");
        if (AbstractC22593b.m71994a(fontMetricsInt) <= 0) {
            return;
        }
        boolean z11 = i11 == this.f67190b;
        boolean z12 = i12 == this.f67191c;
        if (z11 && z12 && this.f67192d && this.f67193e) {
            return;
        }
        if (this.f67195g == Integer.MIN_VALUE) {
            m71993a(fontMetricsInt);
        }
        fontMetricsInt.ascent = z11 ? this.f67195g : this.f67196h;
        fontMetricsInt.descent = z12 ? this.f67198j : this.f67197i;
    }
}
