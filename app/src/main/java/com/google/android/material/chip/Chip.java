package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.ViewCompat;
import com.google.android.material.chip.C10856a;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.internal.InterfaceC10952j;
import com.google.android.material.shape.C11020a;
import d20.AbstractC13952c;
import d20.AbstractC13955f;
import d20.C13953d;
import e20.AbstractC14121b;
import g20.AbstractC14700i;
import g20.InterfaceC14705n;
import io.appmetrica.analytics.impl.C15856P2;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import k10.AbstractC17635c;
import k10.AbstractC17643k;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import l10.C18840g;
import p007a3.C0105y;
import p176e3.AbstractC14122a;

/* loaded from: classes5.dex */
public class Chip extends AppCompatCheckBox implements C10856a.a, InterfaceC14705n, InterfaceC10952j {

    /* renamed from: e */
    public C10856a f33139e;

    /* renamed from: f */
    public InsetDrawable f33140f;

    /* renamed from: g */
    public RippleDrawable f33141g;

    /* renamed from: h */
    public View.OnClickListener f33142h;

    /* renamed from: i */
    public CompoundButton.OnCheckedChangeListener f33143i;

    /* renamed from: j */
    public InterfaceC10952j.a f33144j;

    /* renamed from: k */
    public boolean f33145k;

    /* renamed from: l */
    public boolean f33146l;

    /* renamed from: m */
    public boolean f33147m;

    /* renamed from: n */
    public boolean f33148n;

    /* renamed from: o */
    public boolean f33149o;

    /* renamed from: p */
    public int f33150p;

    /* renamed from: q */
    public int f33151q;

    /* renamed from: r */
    public CharSequence f33152r;

    /* renamed from: s */
    public final C10849c f33153s;

    /* renamed from: t */
    public boolean f33154t;

    /* renamed from: u */
    public final Rect f33155u;

    /* renamed from: v */
    public final RectF f33156v;

    /* renamed from: w */
    public final AbstractC13955f f33157w;

    /* renamed from: x */
    public static final int f33136x = AbstractC17644l.f51207C;

    /* renamed from: y */
    public static final Rect f33137y = new Rect();

    /* renamed from: z */
    public static final int[] f33138z = {R.attr.state_selected};

    /* renamed from: A */
    public static final int[] f33135A = {R.attr.state_checkable};

    /* renamed from: com.google.android.material.chip.Chip$a */
    public class C10847a extends AbstractC13955f {
        public C10847a() {
        }

        @Override // d20.AbstractC13955f
        /* renamed from: a */
        public void mo38498a(int i11) {
        }

        @Override // d20.AbstractC13955f
        /* renamed from: b */
        public void mo38499b(Typeface typeface, boolean z11) {
            Chip chip = Chip.this;
            chip.setText(chip.f33139e.m38548q0() ? Chip.this.f33139e.getText() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    /* renamed from: com.google.android.material.chip.Chip$b */
    public class C10848b extends ViewOutlineProvider {
        public C10848b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f33139e != null) {
                Chip.this.f33139e.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: com.google.android.material.chip.Chip$c */
    public class C10849c extends AbstractC14122a {
        public C10849c(Chip chip) {
            super(chip);
        }

        @Override // p176e3.AbstractC14122a
        /* renamed from: B */
        public int mo38500B(float f11, float f12) {
            return (Chip.this.m38485n() && Chip.this.getCloseIconTouchBounds().contains(f11, f12)) ? 1 : 0;
        }

        @Override // p176e3.AbstractC14122a
        /* renamed from: C */
        public void mo38501C(List list) {
            list.add(0);
            if (Chip.this.m38485n() && Chip.this.m38490s() && Chip.this.f33142h != null) {
                list.add(1);
            }
        }

        @Override // p176e3.AbstractC14122a
        /* renamed from: L */
        public boolean mo38502L(int i11, int i12, Bundle bundle) {
            if (i12 != 16) {
                return false;
            }
            if (i11 == 0) {
                return Chip.this.performClick();
            }
            if (i11 == 1) {
                return Chip.this.m38491t();
            }
            return false;
        }

        @Override // p176e3.AbstractC14122a
        /* renamed from: O */
        public void mo38503O(C0105y c0105y) {
            c0105y.m327m0(Chip.this.m38489r());
            c0105y.m333p0(Chip.this.isClickable());
            c0105y.m331o0(Chip.this.getAccessibilityClassName());
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                c0105y.m293R0(text);
            } else {
                c0105y.m338s0(text);
            }
        }

        @Override // p176e3.AbstractC14122a
        /* renamed from: P */
        public void mo38504P(int i11, C0105y c0105y) {
            if (i11 != 1) {
                c0105y.m338s0("");
                c0105y.m321j0(Chip.f33137y);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                c0105y.m338s0(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                c0105y.m338s0(Chip.this.getContext().getString(AbstractC17643k.f51198t, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            c0105y.m321j0(Chip.this.getCloseIconTouchBoundsInt());
            c0105y.m307b(C0105y.a.f179i);
            c0105y.m342u0(Chip.this.isEnabled());
        }

        @Override // p176e3.AbstractC14122a
        /* renamed from: Q */
        public void mo38505Q(int i11, boolean z11) {
            if (i11 == 1) {
                Chip.this.f33148n = z11;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50872h);
    }

    /* renamed from: C */
    private void m38469C(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", C15856P2.f46649g);
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627);
    }

    /* renamed from: b */
    public static /* synthetic */ void m38470b(Chip chip, CompoundButton compoundButton, boolean z11) {
        InterfaceC10952j.a aVar = chip.f33144j;
        if (aVar != null) {
            aVar.mo38998a(chip, z11);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f33143i;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        this.f33156v.setEmpty();
        if (m38485n() && this.f33142h != null) {
            this.f33139e.m38540e0(this.f33156v);
        }
        return this.f33156v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f33155u.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f33155u;
    }

    @Nullable
    private C13953d getTextAppearance() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getTextAppearance();
        }
        return null;
    }

    private void setCloseIconHovered(boolean z11) {
        if (this.f33147m != z11) {
            this.f33147m = z11;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z11) {
        if (this.f33146l != z11) {
            this.f33146l = z11;
            refreshDrawableState();
        }
    }

    /* renamed from: A */
    public final void m38478A() {
        C10856a c10856a;
        if (TextUtils.isEmpty(getText()) || (c10856a = this.f33139e) == null) {
            return;
        }
        int chipEndPadding = (int) (c10856a.getChipEndPadding() + this.f33139e.getTextEndPadding() + this.f33139e.m38526P());
        int chipStartPadding = (int) (this.f33139e.getChipStartPadding() + this.f33139e.getTextStartPadding() + this.f33139e.m38522L());
        if (this.f33140f != null) {
            Rect rect = new Rect();
            this.f33140f.getPadding(rect);
            chipStartPadding += rect.left;
            chipEndPadding += rect.right;
        }
        ViewCompat.m7234T0(this, chipStartPadding, getPaddingTop(), chipEndPadding, getPaddingBottom());
    }

    /* renamed from: B */
    public final void m38479B() {
        TextPaint paint = getPaint();
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            paint.drawableState = c10856a.getState();
        }
        C13953d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m49421n(getContext(), paint, this.f33157w);
        }
    }

    @Override // com.google.android.material.chip.C10856a.a
    /* renamed from: a */
    public void mo38480a() {
        m38483l(this.f33151q);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return !this.f33154t ? super.dispatchHoverEvent(motionEvent) : this.f33153s.m49927v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f33154t) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f33153s.m49928w(keyEvent) || this.f33153s.m49903A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C10856a c10856a = this.f33139e;
        if ((c10856a == null || !c10856a.m38542h0()) ? false : this.f33139e.m38547p0(m38482k())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f33152r)) {
            return this.f33152r;
        }
        if (!m38489r()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).m38511i()) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f33140f;
        return insetDrawable == null ? this.f33139e : insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getCheckedIcon();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getCheckedIconTint();
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getChipBackgroundColor();
        }
        return null;
    }

    public float getChipCornerRadius() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return Math.max(0.0f, c10856a.getChipCornerRadius());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f33139e;
    }

    public float getChipEndPadding() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getChipEndPadding();
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getChipIcon() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getChipIcon();
        }
        return null;
    }

    public float getChipIconSize() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getChipIconSize();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getChipIconTint();
        }
        return null;
    }

    public float getChipMinHeight() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getChipMinHeight();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getChipStartPadding();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getChipStrokeColor();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getChipStrokeWidth();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Nullable
    public Drawable getCloseIcon() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getCloseIcon();
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getCloseIconContentDescription();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getCloseIconEndPadding();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getCloseIconSize();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getCloseIconStartPadding();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getCloseIconTint();
        }
        return null;
    }

    @Override // android.widget.TextView
    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getEllipsize();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f33154t && (this.f33153s.m49903A() == 1 || this.f33153s.m49929x() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    @Nullable
    public C18840g getHideMotionSpec() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getHideMotionSpec();
        }
        return null;
    }

    public float getIconEndPadding() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getIconEndPadding();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getIconStartPadding();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getRippleColor();
        }
        return null;
    }

    @Override // g20.InterfaceC14705n
    @NonNull
    public C11020a getShapeAppearanceModel() {
        return this.f33139e.getShapeAppearanceModel();
    }

    @Nullable
    public C18840g getShowMotionSpec() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getShowMotionSpec();
        }
        return null;
    }

    public float getTextEndPadding() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getTextEndPadding();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            return c10856a.getTextStartPadding();
        }
        return 0.0f;
    }

    /* renamed from: j */
    public final void m38481j(C10856a c10856a) {
        c10856a.setDelegate(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    /* renamed from: k */
    public final int[] m38482k() {
        ?? IsEnabled = isEnabled();
        int i11 = IsEnabled;
        if (this.f33148n) {
            i11 = IsEnabled + 1;
        }
        int i12 = i11;
        if (this.f33147m) {
            i12 = i11 + 1;
        }
        int i13 = i12;
        if (this.f33146l) {
            i13 = i12 + 1;
        }
        int i14 = i13;
        if (isChecked()) {
            i14 = i13 + 1;
        }
        int[] iArr = new int[i14];
        int i15 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i15 = 1;
        }
        if (this.f33148n) {
            iArr[i15] = 16842908;
            i15++;
        }
        if (this.f33147m) {
            iArr[i15] = 16843623;
            i15++;
        }
        if (this.f33146l) {
            iArr[i15] = 16842919;
            i15++;
        }
        if (isChecked()) {
            iArr[i15] = 16842913;
        }
        return iArr;
    }

    /* renamed from: l */
    public boolean m38483l(int i11) {
        this.f33151q = i11;
        if (!m38493v()) {
            if (this.f33140f != null) {
                m38492u();
            } else {
                m38496y();
            }
            return false;
        }
        int iMax = Math.max(0, i11 - this.f33139e.getIntrinsicHeight());
        int iMax2 = Math.max(0, i11 - this.f33139e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f33140f != null) {
                m38492u();
            } else {
                m38496y();
            }
            return false;
        }
        int i12 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i13 = iMax > 0 ? iMax / 2 : 0;
        if (this.f33140f != null) {
            Rect rect = new Rect();
            this.f33140f.getPadding(rect);
            if (rect.top == i13 && rect.bottom == i13 && rect.left == i12 && rect.right == i12) {
                m38496y();
                return true;
            }
        }
        if (getMinHeight() != i11) {
            setMinHeight(i11);
        }
        if (getMinWidth() != i11) {
            setMinWidth(i11);
        }
        m38488q(i12, i13, i12, i13);
        m38496y();
        return true;
    }

    /* renamed from: m */
    public final void m38484m() {
        if (getBackgroundDrawable() == this.f33140f && this.f33139e.getCallback() == null) {
            this.f33139e.setCallback(this.f33140f);
        }
    }

    /* renamed from: n */
    public final boolean m38485n() {
        C10856a c10856a = this.f33139e;
        return (c10856a == null || c10856a.getCloseIcon() == null) ? false : true;
    }

    /* renamed from: o */
    public final void m38486o(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context, attributeSet, AbstractC17645m.f51848r1, i11, f33136x, new int[0]);
        this.f33149o = typedArrayM39242i.getBoolean(AbstractC17645m.f51584Y1, false);
        this.f33151q = (int) Math.ceil(typedArrayM39242i.getDimension(AbstractC17645m.f51420M1, (float) Math.ceil(AbstractC10946e0.m39120g(getContext(), 48))));
        typedArrayM39242i.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC14700i.m51801f(this, this.f33139e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f33138z);
        }
        if (m38489r()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f33135A);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z11, int i11, Rect rect) {
        super.onFocusChanged(z11, i11, rect);
        if (this.f33154t) {
            this.f33153s.m49909K(z11, i11, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(m38489r());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            C0105y.m252W0(accessibilityNodeInfo).m336r0(C0105y.g.m367a(chipGroup.m38953b(this), 1, chipGroup.mo38508c() ? chipGroup.m38509g(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i11) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i11);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i11) {
        super.onRtlPropertiesChanged(i11);
        if (this.f33150p != i11) {
            this.f33150p = i11;
            m38478A();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L22;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L35
            goto L40
        L21:
            boolean r0 = r5.f33146l
            if (r0 == 0) goto L40
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = 1
            goto L41
        L2c:
            boolean r0 = r5.f33146l
            if (r0 == 0) goto L35
            r5.m38491t()
            r0 = 1
            goto L36
        L35:
            r0 = 0
        L36:
            r5.setCloseIconPressed(r3)
            goto L41
        L3a:
            if (r1 == 0) goto L40
            r5.setCloseIconPressed(r2)
            goto L2a
        L40:
            r0 = 0
        L41:
            if (r0 != 0) goto L4b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L4a
            goto L4b
        L4a:
            return r3
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public final void m38487p() {
        setOutlineProvider(new C10848b());
    }

    /* renamed from: q */
    public final void m38488q(int i11, int i12, int i13, int i14) {
        this.f33140f = new InsetDrawable((Drawable) this.f33139e, i11, i12, i13, i14);
    }

    /* renamed from: r */
    public boolean m38489r() {
        C10856a c10856a = this.f33139e;
        return c10856a != null && c10856a.m38541g0();
    }

    /* renamed from: s */
    public boolean m38490s() {
        C10856a c10856a = this.f33139e;
        return c10856a != null && c10856a.m38543i0();
    }

    public void setAccessibilityClassName(@Nullable CharSequence charSequence) {
        this.f33152r = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f33141g) {
            super.setBackground(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f33141g) {
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i11) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
    }

    public void setCheckable(boolean z11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCheckable(z11);
        }
    }

    public void setCheckableResource(@BoolRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCheckableResource(i11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z11) {
        C10856a c10856a = this.f33139e;
        if (c10856a == null) {
            this.f33145k = z11;
        } else if (c10856a.m38541g0()) {
            super.setChecked(z11);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCheckedIcon(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCheckedIconVisible(z11);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCheckedIconVisible(i11);
    }

    public void setCheckedIconResource(@DrawableRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCheckedIconResource(i11);
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCheckedIconTint(colorStateList);
        }
    }

    public void setCheckedIconTintResource(@ColorRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCheckedIconTintResource(i11);
        }
    }

    public void setCheckedIconVisible(@BoolRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCheckedIconVisible(i11);
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipBackgroundColor(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(@ColorRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipBackgroundColorResource(i11);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipCornerRadius(f11);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipCornerRadiusResource(i11);
        }
    }

    public void setChipDrawable(@NonNull C10856a c10856a) {
        C10856a c10856a2 = this.f33139e;
        if (c10856a2 != c10856a) {
            m38494w(c10856a2);
            this.f33139e = c10856a;
            c10856a.setShouldDrawText(false);
            m38481j(this.f33139e);
            m38483l(this.f33151q);
        }
    }

    public void setChipEndPadding(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipEndPadding(f11);
        }
    }

    public void setChipEndPaddingResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipEndPaddingResource(i11);
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipIcon(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setChipIconVisible(z11);
    }

    @Deprecated
    public void setChipIconEnabledResource(@BoolRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setChipIconVisible(i11);
    }

    public void setChipIconResource(@DrawableRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipIconResource(i11);
        }
    }

    public void setChipIconSize(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipIconSize(f11);
        }
    }

    public void setChipIconSizeResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipIconSizeResource(i11);
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipIconTint(colorStateList);
        }
    }

    public void setChipIconTintResource(@ColorRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipIconTintResource(i11);
        }
    }

    public void setChipIconVisible(@BoolRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipIconVisible(i11);
        }
    }

    public void setChipMinHeight(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipMinHeight(f11);
        }
    }

    public void setChipMinHeightResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipMinHeightResource(i11);
        }
    }

    public void setChipStartPadding(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipStartPadding(f11);
        }
    }

    public void setChipStartPaddingResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipStartPaddingResource(i11);
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipStrokeColor(colorStateList);
        }
    }

    public void setChipStrokeColorResource(@ColorRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipStrokeColorResource(i11);
        }
    }

    public void setChipStrokeWidth(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipStrokeWidth(f11);
        }
    }

    public void setChipStrokeWidthResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipStrokeWidthResource(i11);
        }
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(@StringRes int i11) {
        setText(getResources().getString(i11));
    }

    public void setCloseIcon(@Nullable Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCloseIcon(drawable);
        }
        m38495x();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCloseIconContentDescription(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCloseIconVisible(z11);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@BoolRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCloseIconVisible(i11);
    }

    public void setCloseIconEndPadding(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCloseIconEndPadding(f11);
        }
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCloseIconEndPaddingResource(i11);
        }
    }

    public void setCloseIconResource(@DrawableRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCloseIconResource(i11);
        }
        m38495x();
    }

    public void setCloseIconSize(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCloseIconSize(f11);
        }
    }

    public void setCloseIconSizeResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCloseIconSizeResource(i11);
        }
    }

    public void setCloseIconStartPadding(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCloseIconStartPadding(f11);
        }
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCloseIconStartPaddingResource(i11);
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCloseIconTint(colorStateList);
        }
    }

    public void setCloseIconTintResource(@ColorRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCloseIconTintResource(i11);
        }
    }

    public void setCloseIconVisible(@BoolRes int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        setCloseIconVisible(getResources().getBoolean(i11));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i11, int i12, int i13, int i14) {
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i13 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i11, i12, i13, i14);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i11, int i12, int i13, int i14) {
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i13 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i11, i12, i13, i14);
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f11) {
        super.setElevation(f11);
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setElevation(f11);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f33139e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setEllipsize(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z11) {
        this.f33149o = z11;
        m38483l(this.f33151q);
    }

    @Override // android.widget.TextView
    public void setGravity(int i11) {
        if (i11 != 8388627) {
            return;
        }
        super.setGravity(i11);
    }

    public void setHideMotionSpec(@Nullable C18840g c18840g) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setHideMotionSpec(c18840g);
        }
    }

    public void setHideMotionSpecResource(@AnimatorRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setHideMotionSpecResource(i11);
        }
    }

    public void setIconEndPadding(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setIconEndPadding(f11);
        }
    }

    public void setIconEndPaddingResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setIconEndPaddingResource(i11);
        }
    }

    public void setIconStartPadding(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setIconStartPadding(f11);
        }
    }

    public void setIconStartPaddingResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setIconStartPaddingResource(i11);
        }
    }

    @Override // com.google.android.material.internal.InterfaceC10952j
    @RestrictTo
    public void setInternalOnCheckedChangeListener(@Nullable InterfaceC10952j.a aVar) {
        this.f33144j = aVar;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i11) {
        if (this.f33139e == null) {
            return;
        }
        super.setLayoutDirection(i11);
    }

    @Override // android.widget.TextView
    public void setLines(int i11) {
        if (i11 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i11);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i11) {
        if (i11 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i11);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@Px int i11) {
        super.setMaxWidth(i11);
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setMaxWidth(i11);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i11) {
        if (i11 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i11);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f33143i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f33142h = onClickListener;
        m38495x();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setRippleColor(colorStateList);
        }
        if (this.f33139e.getUseCompatRipple()) {
            return;
        }
        m38497z();
    }

    public void setRippleColorResource(@ColorRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setRippleColorResource(i11);
            if (this.f33139e.getUseCompatRipple()) {
                return;
            }
            m38497z();
        }
    }

    @Override // g20.InterfaceC14705n
    public void setShapeAppearanceModel(@NonNull C11020a c11020a) {
        this.f33139e.setShapeAppearanceModel(c11020a);
    }

    public void setShowMotionSpec(@Nullable C18840g c18840g) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setShowMotionSpec(c18840g);
        }
    }

    public void setShowMotionSpecResource(@AnimatorRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setShowMotionSpecResource(i11);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z11) {
        if (!z11) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z11);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C10856a c10856a = this.f33139e;
        if (c10856a == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(c10856a.m38548q0() ? null : charSequence, bufferType);
        C10856a c10856a2 = this.f33139e;
        if (c10856a2 != null) {
            c10856a2.setText(charSequence);
        }
    }

    public void setTextAppearance(@Nullable C13953d c13953d) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setTextAppearance(c13953d);
        }
        m38479B();
    }

    public void setTextAppearanceResource(@StyleRes int i11) {
        setTextAppearance(getContext(), i11);
    }

    public void setTextEndPadding(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setTextEndPadding(f11);
        }
    }

    public void setTextEndPaddingResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setTextEndPaddingResource(i11);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i11, float f11) {
        super.setTextSize(i11, f11);
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setTextSize(TypedValue.applyDimension(i11, f11, getResources().getDisplayMetrics()));
        }
        m38479B();
    }

    public void setTextStartPadding(float f11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setTextStartPadding(f11);
        }
    }

    public void setTextStartPaddingResource(@DimenRes int i11) {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setTextStartPaddingResource(i11);
        }
    }

    /* renamed from: t */
    public boolean m38491t() {
        boolean z11 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f33142h;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z11 = true;
        }
        if (this.f33154t) {
            this.f33153s.m49917W(1, 1);
        }
        return z11;
    }

    /* renamed from: u */
    public final void m38492u() {
        if (this.f33140f != null) {
            this.f33140f = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m38496y();
        }
    }

    /* renamed from: v */
    public boolean m38493v() {
        return this.f33149o;
    }

    /* renamed from: w */
    public final void m38494w(C10856a c10856a) {
        if (c10856a != null) {
            c10856a.setDelegate(null);
        }
    }

    /* renamed from: x */
    public final void m38495x() {
        if (m38485n() && m38490s() && this.f33142h != null) {
            ViewCompat.m7196A0(this, this.f33153s);
            this.f33154t = true;
        } else {
            ViewCompat.m7196A0(this, null);
            this.f33154t = false;
        }
    }

    /* renamed from: y */
    public final void m38496y() {
        if (AbstractC14121b.f41721a) {
            m38497z();
            return;
        }
        this.f33139e.setUseCompatRipple(true);
        ViewCompat.m7206F0(this, getBackgroundDrawable());
        m38478A();
        m38484m();
    }

    /* renamed from: z */
    public final void m38497z() {
        this.f33141g = new RippleDrawable(AbstractC14121b.m49897e(this.f33139e.getRippleColor()), getBackgroundDrawable(), null);
        this.f33139e.setUseCompatRipple(false);
        ViewCompat.m7206F0(this, this.f33141g);
        m38478A();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i12 = f33136x;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f33155u = new Rect();
        this.f33156v = new RectF();
        this.f33157w = new C10847a();
        Context context2 = getContext();
        m38469C(attributeSet);
        C10856a c10856aM38515U = C10856a.m38515U(context2, attributeSet, i11, i12);
        m38486o(context2, attributeSet, i11);
        setChipDrawable(c10856aM38515U);
        c10856aM38515U.setElevation(ViewCompat.m7197B(this));
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51848r1, i11, i12, new int[0]);
        if (Build.VERSION.SDK_INT < 23) {
            setTextColor(AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51890u1));
        }
        boolean zHasValue = typedArrayM39242i.hasValue(AbstractC17645m.f51653d2);
        typedArrayM39242i.recycle();
        this.f33153s = new C10849c(this);
        m38495x();
        if (!zHasValue) {
            m38487p();
        }
        setChecked(this.f33145k);
        setText(c10856aM38515U.getText());
        setEllipsize(c10856aM38515U.getEllipsize());
        m38479B();
        if (!this.f33139e.m38548q0()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m38478A();
        if (m38493v()) {
            setMinHeight(this.f33151q);
        }
        this.f33150p = ViewCompat.m7209H(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: s10.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                Chip.m38470b(this.f63312a, compoundButton, z11);
            }
        });
    }

    public void setCloseIconVisible(boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCloseIconVisible(z11);
        }
        m38495x();
    }

    public void setCheckedIconVisible(boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setCheckedIconVisible(z11);
        }
    }

    public void setChipIconVisible(boolean z11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setChipIconVisible(z11);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setTextAppearanceResource(i11);
        }
        m38479B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i11) {
        super.setTextAppearance(i11);
        C10856a c10856a = this.f33139e;
        if (c10856a != null) {
            c10856a.setTextAppearanceResource(i11);
        }
        m38479B();
    }
}
