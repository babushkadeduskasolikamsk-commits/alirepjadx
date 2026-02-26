package com.alibaba.felin.optional.preferencecompat;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20718h;

/* loaded from: classes4.dex */
public class SwitchPreference extends TwoStatePreference {
    public SwitchPreference(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18784a(context, attributeSet, i11, 0);
    }

    /* renamed from: a */
    private void m18784a(Context context, AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.summaryOn, R.attr.summaryOff, R.attr.disableDependentsState}, i11, i12);
        m18789j(typedArrayObtainStyledAttributes.getString(0));
        m18788i(typedArrayObtainStyledAttributes.getString(1));
        m18787e(typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
        setWidgetLayoutResource(AbstractC20718h.f61064m);
    }

    @Override // com.alibaba.felin.optional.preferencecompat.FelinPreference, android.preference.Preference
    public void onBindView(View view) throws Resources.NotFoundException {
        super.onBindView(view);
        ((SwitchCompat) view.findViewById(AbstractC20717g.f61048w)).setChecked(m18785b());
        m18790k(view);
    }
}
