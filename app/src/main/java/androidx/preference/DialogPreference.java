package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import p541r2.AbstractC20623i;

/* loaded from: classes3.dex */
public abstract class DialogPreference extends Preference {

    /* renamed from: D */
    public CharSequence f8643D;

    /* renamed from: E */
    public CharSequence f8644E;

    /* renamed from: F */
    public Drawable f8645F;

    /* renamed from: G */
    public CharSequence f8646G;

    /* renamed from: H */
    public CharSequence f8647H;

    /* renamed from: I */
    public int f8648I;

    public DialogPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2447g.f8759C, i11, i12);
        String strM65995o = AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8789M, AbstractC2447g.f8762D);
        this.f8643D = strM65995o;
        if (strM65995o == null) {
            this.f8643D = m11426r();
        }
        this.f8644E = AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8786L, AbstractC2447g.f8765E);
        this.f8645F = AbstractC20623i.m65983c(typedArrayObtainStyledAttributes, AbstractC2447g.f8780J, AbstractC2447g.f8768F);
        this.f8646G = AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8795O, AbstractC2447g.f8771G);
        this.f8647H = AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8792N, AbstractC2447g.f8774H);
        this.f8648I = AbstractC20623i.m65994n(typedArrayObtainStyledAttributes, AbstractC2447g.f8783K, AbstractC2447g.f8777I, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* renamed from: x */
    public void mo11381x() {
        m11424o();
        throw null;
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC20623i.m65981a(context, AbstractC2443c.f8741b, R.attr.dialogPreferenceStyle));
    }
}
