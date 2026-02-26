package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c20.AbstractC3571b;
import com.google.android.material.internal.AbstractC10968z;
import k10.AbstractC17635c;
import k10.AbstractC17645m;

/* loaded from: classes5.dex */
public final class LinearProgressIndicatorSpec extends AbstractC3571b {

    /* renamed from: g */
    public int f33914g;

    /* renamed from: h */
    public int f33915h;

    /* renamed from: i */
    public boolean f33916i;

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50834C);
    }

    @Override // c20.AbstractC3571b
    /* renamed from: e */
    public void mo15538e() {
        if (this.f33914g == 0) {
            if (this.f12256b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.f12257c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        this(context, attributeSet, i11, LinearProgressIndicator.f33913p);
    }

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context, attributeSet, AbstractC17645m.f51823p4, AbstractC17635c.f50834C, LinearProgressIndicator.f33913p, new int[0]);
        this.f33914g = typedArrayM39242i.getInt(AbstractC17645m.f51837q4, 1);
        this.f33915h = typedArrayM39242i.getInt(AbstractC17645m.f51851r4, 0);
        typedArrayM39242i.recycle();
        mo15538e();
        this.f33916i = this.f33915h == 1;
    }
}
