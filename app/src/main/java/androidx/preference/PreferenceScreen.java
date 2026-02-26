package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.RestrictTo;
import p541r2.AbstractC20623i;

/* loaded from: classes3.dex */
public final class PreferenceScreen extends PreferenceGroup {

    /* renamed from: L */
    public boolean f8708L;

    @RestrictTo
    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, AbstractC20623i.m65981a(context, AbstractC2443c.f8745f, R.attr.preferenceScreenStyle));
        this.f8708L = true;
    }

    @Override // androidx.preference.Preference
    /* renamed from: x */
    public void mo11381x() {
        if (m11419j() == null && m11418i() == null && m11435K() != 0) {
            m11424o();
            throw null;
        }
    }
}
