package com.alibaba.felin.core.seekbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import p360ka.C17709a;

/* loaded from: classes4.dex */
public class FelinHintSeekBar extends AppCompatSeekBar {

    /* renamed from: b */
    public FelinProgressHintDelegate f15051b;

    public FelinHintSeekBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18288a(attributeSet, i11);
    }

    /* renamed from: a */
    public final void m18288a(AttributeSet attributeSet, int i11) {
        if (isInEditMode()) {
            return;
        }
        this.f15051b = new C17709a(this, attributeSet, i11);
    }

    public FelinProgressHintDelegate getHintDelegate() {
        return this.f15051b;
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        super.setOnSeekBarChangeListener(this.f15051b.m18302n(onSeekBarChangeListener));
    }
}
