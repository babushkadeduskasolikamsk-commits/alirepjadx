package com.alibaba.felin.core.progress.horizontal;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: com.alibaba.felin.core.progress.horizontal.b */
/* loaded from: classes4.dex */
public class C4333b extends LayerDrawable implements InterfaceC4339h, InterfaceC4343l, InterfaceC4346o {

    /* renamed from: a */
    public int f14940a;

    /* renamed from: b */
    public C4344m f14941b;

    /* renamed from: c */
    public C4344m f14942c;

    /* renamed from: d */
    public C4344m f14943d;

    public C4333b(Context context) {
        super(new Drawable[]{new C4344m(context), new C4344m(context), new C4344m(context)});
        setId(0, R.id.background);
        this.f14941b = (C4344m) getDrawable(0);
        setId(1, R.id.secondaryProgress);
        this.f14942c = (C4344m) getDrawable(1);
        int iRound = Math.round(AbstractC4345n.m18258b(R.attr.disabledAlpha, context) * 255.0f);
        this.f14940a = iRound;
        this.f14942c.setAlpha(iRound);
        this.f14942c.setShowTrack(false);
        setId(2, R.id.progress);
        C4344m c4344m = (C4344m) getDrawable(2);
        this.f14943d = c4344m;
        c4344m.setShowTrack(false);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.InterfaceC4343l
    public boolean getShowTrack() {
        return this.f14941b.getShowTrack();
    }

    @Override // com.alibaba.felin.core.progress.horizontal.InterfaceC4339h
    public boolean getUseIntrinsicPadding() {
        return this.f14941b.getUseIntrinsicPadding();
    }

    @Override // com.alibaba.felin.core.progress.horizontal.InterfaceC4343l
    public void setShowTrack(boolean z11) {
        if (this.f14941b.getShowTrack() != z11) {
            this.f14941b.setShowTrack(z11);
            this.f14942c.setAlpha(z11 ? this.f14940a : this.f14940a * 2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @SuppressLint({"NewApi"})
    public void setTint(@ColorInt int i11) {
        this.f14941b.setTint(i11);
        this.f14942c.setTint(i11);
        this.f14943d.setTint(i11);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.InterfaceC4346o
    @SuppressLint({"NewApi"})
    public void setTintList(@Nullable ColorStateList colorStateList) {
        this.f14941b.setTintList(colorStateList);
        this.f14942c.setTintList(colorStateList);
        this.f14943d.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.InterfaceC4346o
    @SuppressLint({"NewApi"})
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.f14941b.setTintMode(mode);
        this.f14942c.setTintMode(mode);
        this.f14943d.setTintMode(mode);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.InterfaceC4339h
    public void setUseIntrinsicPadding(boolean z11) {
        this.f14941b.setUseIntrinsicPadding(z11);
        this.f14942c.setUseIntrinsicPadding(z11);
        this.f14943d.setUseIntrinsicPadding(z11);
    }
}
