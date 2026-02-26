package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.appcompat.widget.C0663o0;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import k10.AbstractC17635c;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p404m0.AbstractC19008a;
import p598s2.AbstractC21373b;
import p613t2.AbstractC21672a;
import v10.AbstractC22329c;

/* loaded from: classes5.dex */
public class MaterialSwitch extends SwitchCompat {

    /* renamed from: W */
    public Drawable f33829W;

    /* renamed from: c0 */
    public Drawable f33830c0;

    /* renamed from: k0 */
    public int f33831k0;

    /* renamed from: p0 */
    public Drawable f33832p0;

    /* renamed from: q0 */
    public Drawable f33833q0;

    /* renamed from: r0 */
    public ColorStateList f33834r0;

    /* renamed from: s0 */
    public ColorStateList f33835s0;

    /* renamed from: t0 */
    public PorterDuff.Mode f33836t0;

    /* renamed from: u0 */
    public ColorStateList f33837u0;

    /* renamed from: v0 */
    public ColorStateList f33838v0;

    /* renamed from: w0 */
    public PorterDuff.Mode f33839w0;

    /* renamed from: x0 */
    public int[] f33840x0;

    /* renamed from: y0 */
    public int[] f33841y0;

    /* renamed from: z0 */
    public static final int f33828z0 = AbstractC17644l.f51243t;

    /* renamed from: A0 */
    public static final int[] f33827A0 = {AbstractC17635c.f50883m0};

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialSwitch(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f33828z0;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f33831k0 = -1;
        Context context2 = getContext();
        this.f33829W = super.getThumbDrawable();
        this.f33834r0 = super.getThumbTintList();
        super.setThumbTintList(null);
        this.f33832p0 = super.getTrackDrawable();
        this.f33837u0 = super.getTrackTintList();
        super.setTrackTintList(null);
        C0663o0 c0663o0M39243j = AbstractC10968z.m39243j(context2, attributeSet, AbstractC17645m.f51713h6, i11, i12, new int[0]);
        this.f33830c0 = c0663o0M39243j.m2353g(AbstractC17645m.f51727i6);
        this.f33831k0 = c0663o0M39243j.m2352f(AbstractC17645m.f51741j6, -1);
        this.f33835s0 = c0663o0M39243j.m2349c(AbstractC17645m.f51755k6);
        int iM2357k = c0663o0M39243j.m2357k(AbstractC17645m.f51769l6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f33836t0 = AbstractC10946e0.m39129p(iM2357k, mode);
        this.f33833q0 = c0663o0M39243j.m2353g(AbstractC17645m.f51783m6);
        this.f33838v0 = c0663o0M39243j.m2349c(AbstractC17645m.f51797n6);
        this.f33839w0 = AbstractC10946e0.m39129p(c0663o0M39243j.m2357k(AbstractC17645m.f51811o6, -1), mode);
        c0663o0M39243j.m2367x();
        setEnforceSwitchWidth(false);
        m39245r();
        m39246s();
    }

    /* renamed from: t */
    public static void m39244t(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f11) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        AbstractC21672a.m69443n(drawable, AbstractC21373b.m68578c(colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0), f11));
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public Drawable getThumbDrawable() {
        return this.f33829W;
    }

    @Nullable
    public Drawable getThumbIconDrawable() {
        return this.f33830c0;
    }

    @Px
    public int getThumbIconSize() {
        return this.f33831k0;
    }

    @Nullable
    public ColorStateList getThumbIconTintList() {
        return this.f33835s0;
    }

    @NonNull
    public PorterDuff.Mode getThumbIconTintMode() {
        return this.f33836t0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public ColorStateList getThumbTintList() {
        return this.f33834r0;
    }

    @Nullable
    public Drawable getTrackDecorationDrawable() {
        return this.f33833q0;
    }

    @Nullable
    public ColorStateList getTrackDecorationTintList() {
        return this.f33838v0;
    }

    @NonNull
    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.f33839w0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public Drawable getTrackDrawable() {
        return this.f33832p0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public ColorStateList getTrackTintList() {
        return this.f33837u0;
    }

    @Override // android.view.View
    public void invalidate() {
        m39247u();
        super.invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        if (this.f33830c0 != null) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f33827A0);
        }
        this.f33840x0 = AbstractC22329c.m71225j(iArrOnCreateDrawableState);
        this.f33841y0 = AbstractC22329c.m71221f(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    /* renamed from: r */
    public final void m39245r() {
        this.f33829W = AbstractC22329c.m71218c(this.f33829W, this.f33834r0, getThumbTintMode());
        this.f33830c0 = AbstractC22329c.m71218c(this.f33830c0, this.f33835s0, this.f33836t0);
        m39247u();
        Drawable drawable = this.f33829W;
        Drawable drawable2 = this.f33830c0;
        int i11 = this.f33831k0;
        super.setThumbDrawable(AbstractC22329c.m71217b(drawable, drawable2, i11, i11));
        refreshDrawableState();
    }

    /* renamed from: s */
    public final void m39246s() {
        this.f33832p0 = AbstractC22329c.m71218c(this.f33832p0, this.f33837u0, getTrackTintMode());
        this.f33833q0 = AbstractC22329c.m71218c(this.f33833q0, this.f33838v0, this.f33839w0);
        m39247u();
        Drawable layerDrawable = this.f33832p0;
        if (layerDrawable != null && this.f33833q0 != null) {
            layerDrawable = new LayerDrawable(new Drawable[]{this.f33832p0, this.f33833q0});
        } else if (layerDrawable == null) {
            layerDrawable = this.f33833q0;
        }
        if (layerDrawable != null) {
            setSwitchMinWidth(layerDrawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(layerDrawable);
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(@Nullable Drawable drawable) {
        this.f33829W = drawable;
        m39245r();
    }

    public void setThumbIconDrawable(@Nullable Drawable drawable) {
        this.f33830c0 = drawable;
        m39245r();
    }

    public void setThumbIconResource(@DrawableRes int i11) {
        setThumbIconDrawable(AbstractC19008a.m60966b(getContext(), i11));
    }

    public void setThumbIconSize(@Px int i11) {
        if (this.f33831k0 != i11) {
            this.f33831k0 = i11;
            m39245r();
        }
    }

    public void setThumbIconTintList(@Nullable ColorStateList colorStateList) {
        this.f33835s0 = colorStateList;
        m39245r();
    }

    public void setThumbIconTintMode(@NonNull PorterDuff.Mode mode) {
        this.f33836t0 = mode;
        m39245r();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        this.f33834r0 = colorStateList;
        m39245r();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintMode(@Nullable PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        m39245r();
    }

    public void setTrackDecorationDrawable(@Nullable Drawable drawable) {
        this.f33833q0 = drawable;
        m39246s();
    }

    public void setTrackDecorationResource(@DrawableRes int i11) {
        setTrackDecorationDrawable(AbstractC19008a.m60966b(getContext(), i11));
    }

    public void setTrackDecorationTintList(@Nullable ColorStateList colorStateList) {
        this.f33838v0 = colorStateList;
        m39246s();
    }

    public void setTrackDecorationTintMode(@NonNull PorterDuff.Mode mode) {
        this.f33839w0 = mode;
        m39246s();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(@Nullable Drawable drawable) {
        this.f33832p0 = drawable;
        m39246s();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        this.f33837u0 = colorStateList;
        m39246s();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintMode(@Nullable PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        m39246s();
    }

    /* renamed from: u */
    public final void m39247u() {
        if (this.f33834r0 == null && this.f33835s0 == null && this.f33837u0 == null && this.f33838v0 == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.f33834r0;
        if (colorStateList != null) {
            m39244t(this.f33829W, colorStateList, this.f33840x0, this.f33841y0, thumbPosition);
        }
        ColorStateList colorStateList2 = this.f33835s0;
        if (colorStateList2 != null) {
            m39244t(this.f33830c0, colorStateList2, this.f33840x0, this.f33841y0, thumbPosition);
        }
        ColorStateList colorStateList3 = this.f33837u0;
        if (colorStateList3 != null) {
            m39244t(this.f33832p0, colorStateList3, this.f33840x0, this.f33841y0, thumbPosition);
        }
        ColorStateList colorStateList4 = this.f33838v0;
        if (colorStateList4 != null) {
            m39244t(this.f33833q0, colorStateList4, this.f33840x0, this.f33841y0, thumbPosition);
        }
    }
}
