package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import androidx.annotation.RestrictTo;

@SuppressLint({"AppCompatCustomView"})
@RestrictTo
/* loaded from: classes5.dex */
public class VisibilityAwareImageButton extends ImageButton {

    /* renamed from: a */
    public int f33656a;

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f33656a = getVisibility();
    }

    /* renamed from: b */
    public final void m38979b(int i11, boolean z11) {
        super.setVisibility(i11);
        if (z11) {
            this.f33656a = i11;
        }
    }

    public final int getUserSetVisibility() {
        return this.f33656a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i11) {
        m38979b(i11, true);
    }
}
