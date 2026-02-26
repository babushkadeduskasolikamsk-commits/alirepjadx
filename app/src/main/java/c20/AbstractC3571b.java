package c20;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.AbstractC10968z;
import d20.AbstractC13952c;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17645m;
import t10.AbstractC21671a;

/* renamed from: c20.b */
/* loaded from: classes5.dex */
public abstract class AbstractC3571b {

    /* renamed from: a */
    public int f12255a;

    /* renamed from: b */
    public int f12256b;

    /* renamed from: c */
    public int[] f12257c = new int[0];

    /* renamed from: d */
    public int f12258d;

    /* renamed from: e */
    public int f12259e;

    /* renamed from: f */
    public int f12260f;

    public AbstractC3571b(Context context, AttributeSet attributeSet, int i11, int i12) throws Resources.NotFoundException {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(AbstractC17637e.f50946M0);
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context, attributeSet, AbstractC17645m.f51707h0, i11, i12, new int[0]);
        this.f12255a = AbstractC13952c.m49400d(context, typedArrayM39242i, AbstractC17645m.f51819p0, dimensionPixelSize);
        this.f12256b = Math.min(AbstractC13952c.m49400d(context, typedArrayM39242i, AbstractC17645m.f51805o0, 0), this.f12255a / 2);
        this.f12259e = typedArrayM39242i.getInt(AbstractC17645m.f51763l0, 0);
        this.f12260f = typedArrayM39242i.getInt(AbstractC17645m.f51721i0, 0);
        m15536c(context, typedArrayM39242i);
        m15537d(context, typedArrayM39242i);
        typedArrayM39242i.recycle();
    }

    /* renamed from: a */
    public boolean m15534a() {
        return this.f12260f != 0;
    }

    /* renamed from: b */
    public boolean m15535b() {
        return this.f12259e != 0;
    }

    /* renamed from: c */
    public final void m15536c(Context context, TypedArray typedArray) throws Resources.NotFoundException {
        if (!typedArray.hasValue(AbstractC17645m.f51735j0)) {
            this.f12257c = new int[]{AbstractC21671a.m69417b(context, AbstractC17635c.f50890q, -1)};
            return;
        }
        if (typedArray.peekValue(AbstractC17645m.f51735j0).type != 1) {
            this.f12257c = new int[]{typedArray.getColor(AbstractC17645m.f51735j0, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(AbstractC17645m.f51735j0, -1));
        this.f12257c = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    /* renamed from: d */
    public final void m15537d(Context context, TypedArray typedArray) {
        if (typedArray.hasValue(AbstractC17645m.f51791n0)) {
            this.f12258d = typedArray.getColor(AbstractC17645m.f51791n0, -1);
            return;
        }
        this.f12258d = this.f12257c[0];
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f11 = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
        typedArrayObtainStyledAttributes.recycle();
        this.f12258d = AbstractC21671a.m69416a(this.f12258d, (int) (f11 * 255.0f));
    }

    /* renamed from: e */
    public abstract void mo15538e();
}
