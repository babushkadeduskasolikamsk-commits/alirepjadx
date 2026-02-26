package com.alibaba.felin.core.chips;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.CheckedTextView;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes4.dex */
public class FelinToggleChip extends CheckedTextView {
    public FelinToggleChip(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    public void setLabel(String str) {
        setText(str);
    }

    public FelinToggleChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
