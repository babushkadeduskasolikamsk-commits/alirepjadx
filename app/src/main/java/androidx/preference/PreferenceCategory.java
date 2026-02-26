package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import p541r2.AbstractC20623i;

/* loaded from: classes3.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
    }

    @Override // androidx.preference.Preference
    /* renamed from: H */
    public boolean mo11385H() {
        return !super.mo11428t();
    }

    @Override // androidx.preference.Preference
    /* renamed from: t */
    public boolean mo11428t() {
        return false;
    }

    public PreferenceCategory(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC20623i.m65981a(context, AbstractC2443c.f8744e, R.attr.preferenceCategoryStyle));
    }
}
