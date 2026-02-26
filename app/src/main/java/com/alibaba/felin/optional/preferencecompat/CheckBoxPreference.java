package com.alibaba.felin.optional.preferencecompat;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20718h;

/* loaded from: classes4.dex */
public class CheckBoxPreference extends TwoStatePreference {
    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18780a(context, attributeSet, i11, 0);
    }

    /* renamed from: a */
    public final void m18780a(Context context, AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.summaryOn, R.attr.summaryOff, R.attr.disableDependentsState}, i11, i12);
        m18789j(typedArrayObtainStyledAttributes.getString(0));
        m18788i(typedArrayObtainStyledAttributes.getString(1));
        m18787e(typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
        setWidgetLayoutResource(AbstractC20718h.f61061j);
    }

    @Override // com.alibaba.felin.optional.preferencecompat.FelinPreference, android.preference.Preference
    public void onBindView(View view) {
        super.onBindView(view);
        CheckBox checkBox = (CheckBox) view.findViewById(AbstractC20717g.f61040o);
        checkBox.setChecked(m18785b());
        if (AbstractC4474b.m18795a()) {
            checkBox.setBackgroundDrawable(null);
        }
        m18790k(view);
    }
}
