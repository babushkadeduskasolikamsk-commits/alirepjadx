package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c20.AbstractC3571b;
import com.google.android.material.internal.AbstractC10968z;
import d20.AbstractC13952c;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17645m;

/* loaded from: classes5.dex */
public final class CircularProgressIndicatorSpec extends AbstractC3571b {

    /* renamed from: g */
    public int f33910g;

    /* renamed from: h */
    public int f33911h;

    /* renamed from: i */
    public int f33912i;

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50874i);
    }

    @Override // c20.AbstractC3571b
    /* renamed from: e */
    public void mo15538e() {
    }

    public CircularProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        this(context, attributeSet, i11, CircularProgressIndicator.f33909p);
    }

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i11, int i12) throws Resources.NotFoundException {
        super(context, attributeSet, i11, i12);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(AbstractC17637e.f50944L0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(AbstractC17637e.f50942K0);
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context, attributeSet, AbstractC17645m.f51821p2, i11, i12, new int[0]);
        this.f33910g = Math.max(AbstractC13952c.m49400d(context, typedArrayM39242i, AbstractC17645m.f51863s2, dimensionPixelSize), this.f12255a * 2);
        this.f33911h = AbstractC13952c.m49400d(context, typedArrayM39242i, AbstractC17645m.f51849r2, dimensionPixelSize2);
        this.f33912i = typedArrayM39242i.getInt(AbstractC17645m.f51835q2, 0);
        typedArrayM39242i.recycle();
        mo15538e();
    }
}
