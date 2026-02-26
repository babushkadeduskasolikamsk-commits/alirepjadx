package com.google.android.material.checkbox;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.C0663o0;
import androidx.core.widget.AbstractC1726c;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import d20.AbstractC13952c;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k10.AbstractC17635c;
import k10.AbstractC17638f;
import k10.AbstractC17639g;
import k10.AbstractC17643k;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p257h4.AbstractC15033b;
import p257h4.C15034c;
import p404m0.AbstractC19008a;
import p613t2.AbstractC21672a;
import t10.AbstractC21671a;
import v10.AbstractC22329c;

/* loaded from: classes5.dex */
public class MaterialCheckBox extends AppCompatCheckBox {

    /* renamed from: A */
    public static final int[] f33108A;

    /* renamed from: B */
    public static final int[][] f33109B;

    /* renamed from: C */
    public static final int f33110C;

    /* renamed from: y */
    public static final int f33111y = AbstractC17644l.f51209E;

    /* renamed from: z */
    public static final int[] f33112z = {AbstractC17635c.f50877j0};

    /* renamed from: e */
    public final LinkedHashSet f33113e;

    /* renamed from: f */
    public final LinkedHashSet f33114f;

    /* renamed from: g */
    public ColorStateList f33115g;

    /* renamed from: h */
    public boolean f33116h;

    /* renamed from: i */
    public boolean f33117i;

    /* renamed from: j */
    public boolean f33118j;

    /* renamed from: k */
    public CharSequence f33119k;

    /* renamed from: l */
    public Drawable f33120l;

    /* renamed from: m */
    public Drawable f33121m;

    /* renamed from: n */
    public boolean f33122n;

    /* renamed from: o */
    public ColorStateList f33123o;

    /* renamed from: p */
    public ColorStateList f33124p;

    /* renamed from: q */
    public PorterDuff.Mode f33125q;

    /* renamed from: r */
    public int f33126r;

    /* renamed from: s */
    public int[] f33127s;

    /* renamed from: t */
    public boolean f33128t;

    /* renamed from: u */
    public CharSequence f33129u;

    /* renamed from: v */
    public CompoundButton.OnCheckedChangeListener f33130v;

    /* renamed from: w */
    public final C15034c f33131w;

    /* renamed from: x */
    public final AbstractC15033b f33132x;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface CheckedState {
    }

    public static class SavedState extends View.BaseSavedState {

        @NonNull
        public static final Parcelable.Creator<SavedState> CREATOR = new C10843a();

        /* renamed from: a */
        public int f33133a;

        /* renamed from: com.google.android.material.checkbox.MaterialCheckBox$SavedState$a */
        public class C10843a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, C10844a c10844a) {
            this(parcel);
        }

        /* renamed from: a */
        public final String m38462a() {
            int i11 = this.f33133a;
            return i11 != 1 ? i11 != 2 ? "unchecked" : "indeterminate" : "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + m38462a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeValue(Integer.valueOf(this.f33133a));
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f33133a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    /* renamed from: com.google.android.material.checkbox.MaterialCheckBox$a */
    public class C10844a extends AbstractC15033b {
        public C10844a() {
        }

        @Override // p257h4.AbstractC15033b
        /* renamed from: b */
        public void mo38465b(Drawable drawable) {
            super.mo38465b(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.f33123o;
            if (colorStateList != null) {
                AbstractC21672a.m69444o(drawable, colorStateList);
            }
        }

        @Override // p257h4.AbstractC15033b
        /* renamed from: c */
        public void mo38466c(Drawable drawable) {
            super.mo38466c(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.f33123o;
            if (colorStateList != null) {
                AbstractC21672a.m69443n(drawable, colorStateList.getColorForState(materialCheckBox.f33127s, MaterialCheckBox.this.f33123o.getDefaultColor()));
            }
        }
    }

    static {
        int i11 = AbstractC17635c.f50875i0;
        f33108A = new int[]{i11};
        f33109B = new int[][]{new int[]{R.attr.state_enabled, i11}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        f33110C = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", ConstantDeviceInfo.APP_PLATFORM);
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50870g);
    }

    @NonNull
    private String getButtonStateDescription() {
        int i11 = this.f33126r;
        return i11 == 1 ? getResources().getString(AbstractC17643k.f51195q) : i11 == 0 ? getResources().getString(AbstractC17643k.f51197s) : getResources().getString(AbstractC17643k.f51196r);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f33115g == null) {
            int[][] iArr = f33109B;
            int[] iArr2 = new int[iArr.length];
            int iM69419d = AbstractC21671a.m69419d(this, AbstractC17635c.f50878k);
            int iM69419d2 = AbstractC21671a.m69419d(this, AbstractC17635c.f50882m);
            int iM69419d3 = AbstractC21671a.m69419d(this, AbstractC17635c.f50894s);
            int iM69419d4 = AbstractC21671a.m69419d(this, AbstractC17635c.f50886o);
            iArr2[0] = AbstractC21671a.m69426k(iM69419d3, iM69419d2, 1.0f);
            iArr2[1] = AbstractC21671a.m69426k(iM69419d3, iM69419d, 1.0f);
            iArr2[2] = AbstractC21671a.m69426k(iM69419d3, iM69419d4, 0.54f);
            iArr2[3] = AbstractC21671a.m69426k(iM69419d3, iM69419d4, 0.38f);
            iArr2[4] = AbstractC21671a.m69426k(iM69419d3, iM69419d4, 0.38f);
            this.f33115g = new ColorStateList(iArr, iArr2);
        }
        return this.f33115g;
    }

    @Nullable
    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f33123o;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* renamed from: c */
    public final boolean m38455c(C0663o0 c0663o0) {
        return c0663o0.m2360n(AbstractC17645m.f51396K5, 0) == f33110C && c0663o0.m2360n(AbstractC17645m.f51410L5, 0) == 0;
    }

    /* renamed from: d */
    public boolean m38456d() {
        return this.f33118j;
    }

    /* renamed from: e */
    public final void m38457e() {
        this.f33120l = AbstractC22329c.m71219d(this.f33120l, this.f33123o, AbstractC1726c.m7873c(this));
        this.f33121m = AbstractC22329c.m71219d(this.f33121m, this.f33124p, this.f33125q);
        m38459g();
        m38460h();
        super.setButtonDrawable(AbstractC22329c.m71216a(this.f33120l, this.f33121m));
        refreshDrawableState();
    }

    /* renamed from: f */
    public final void m38458f() {
        if (Build.VERSION.SDK_INT < 30 || this.f33129u != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    /* renamed from: g */
    public final void m38459g() {
        C15034c c15034c;
        if (this.f33122n) {
            C15034c c15034c2 = this.f33131w;
            if (c15034c2 != null) {
                c15034c2.m52527g(this.f33132x);
                this.f33131w.m52524c(this.f33132x);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable = this.f33120l;
                if (!(drawable instanceof AnimatedStateListDrawable) || (c15034c = this.f33131w) == null) {
                    return;
                }
                ((AnimatedStateListDrawable) drawable).addTransition(AbstractC17639g.f51067b, AbstractC17639g.f51108v0, c15034c, false);
                ((AnimatedStateListDrawable) this.f33120l).addTransition(AbstractC17639g.f51083j, AbstractC17639g.f51108v0, this.f33131w, false);
            }
        }
    }

    @Override // android.widget.CompoundButton
    @Nullable
    public Drawable getButtonDrawable() {
        return this.f33120l;
    }

    @Nullable
    public Drawable getButtonIconDrawable() {
        return this.f33121m;
    }

    @Nullable
    public ColorStateList getButtonIconTintList() {
        return this.f33124p;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f33125q;
    }

    @Override // android.widget.CompoundButton
    @Nullable
    public ColorStateList getButtonTintList() {
        return this.f33123o;
    }

    public int getCheckedState() {
        return this.f33126r;
    }

    @Nullable
    public CharSequence getErrorAccessibilityLabel() {
        return this.f33119k;
    }

    /* renamed from: h */
    public final void m38460h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f33120l;
        if (drawable != null && (colorStateList2 = this.f33123o) != null) {
            AbstractC21672a.m69444o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f33121m;
        if (drawable2 == null || (colorStateList = this.f33124p) == null) {
            return;
        }
        AbstractC21672a.m69444o(drawable2, colorStateList);
    }

    /* renamed from: i */
    public final void m38461i() {
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f33126r == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f33116h && this.f33123o == null && this.f33124p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f33112z);
        }
        if (m38456d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f33108A);
        }
        this.f33127s = AbstractC22329c.m71221f(iArrOnCreateDrawableState);
        m38461i();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawableM7871a;
        if (!this.f33117i || !TextUtils.isEmpty(getText()) || (drawableM7871a = AbstractC1726c.m7871a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableM7871a.getIntrinsicWidth()) / 2) * (AbstractC10946e0.m39128o(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableM7871a.getBounds();
            AbstractC21672a.m69441l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && m38456d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + AVFSCacheConstants.COMMA_SEP + ((Object) this.f33119k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.f33133a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f33133a = getCheckedState();
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(@DrawableRes int i11) {
        setButtonDrawable(AbstractC19008a.m60966b(getContext(), i11));
    }

    public void setButtonIconDrawable(@Nullable Drawable drawable) {
        this.f33121m = drawable;
        m38457e();
    }

    public void setButtonIconDrawableResource(@DrawableRes int i11) {
        setButtonIconDrawable(AbstractC19008a.m60966b(getContext(), i11));
    }

    public void setButtonIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.f33124p == colorStateList) {
            return;
        }
        this.f33124p = colorStateList;
        m38457e();
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f33125q == mode) {
            return;
        }
        this.f33125q = mode;
        m38457e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(@Nullable ColorStateList colorStateList) {
        if (this.f33123o == colorStateList) {
            return;
        }
        this.f33123o = colorStateList;
        m38457e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m38457e();
    }

    public void setCenterIfNoTextEnabled(boolean z11) {
        this.f33117i = z11;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z11) {
        setCheckedState(z11 ? 1 : 0);
    }

    public void setCheckedState(int i11) {
        AutofillManager autofillManagerM38468a;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f33126r != i11) {
            this.f33126r = i11;
            super.setChecked(i11 == 1);
            refreshDrawableState();
            m38458f();
            if (this.f33128t) {
                return;
            }
            this.f33128t = true;
            LinkedHashSet linkedHashSet = this.f33114f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    AbstractC0272a.m854a(it.next());
                    throw null;
                }
            }
            if (this.f33126r != 2 && (onCheckedChangeListener = this.f33130v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26 && (autofillManagerM38468a = C10846b.m38468a(getContext().getSystemService(C10845a.m38467a()))) != null) {
                autofillManagerM38468a.notifyValueChanged(this);
            }
            this.f33128t = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        m38461i();
    }

    public void setErrorAccessibilityLabel(@Nullable CharSequence charSequence) {
        this.f33119k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(@StringRes int i11) {
        setErrorAccessibilityLabel(i11 != 0 ? getResources().getText(i11) : null);
    }

    public void setErrorShown(boolean z11) {
        if (this.f33118j == z11) {
            return;
        }
        this.f33118j = z11;
        refreshDrawableState();
        Iterator it = this.f33113e.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f33130v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    @RequiresApi
    public void setStateDescription(@Nullable CharSequence charSequence) {
        this.f33129u = charSequence;
        if (charSequence == null) {
            m38458f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z11) {
        this.f33116h = z11;
        if (z11) {
            AbstractC1726c.m7874d(this, getMaterialThemeColorsTintList());
        } else {
            AbstractC1726c.m7874d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCheckBox(Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f33111y;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f33113e = new LinkedHashSet();
        this.f33114f = new LinkedHashSet();
        this.f33131w = C15034c.m52520a(getContext(), AbstractC17638f.f51032g);
        this.f33132x = new C10844a();
        Context context2 = getContext();
        this.f33120l = AbstractC1726c.m7871a(this);
        this.f33123o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        C0663o0 c0663o0M39243j = AbstractC10968z.m39243j(context2, attributeSet, AbstractC17645m.f51382J5, i11, i12, new int[0]);
        this.f33121m = c0663o0M39243j.m2353g(AbstractC17645m.f51424M5);
        if (this.f33120l != null && AbstractC10968z.m39240g(context2) && m38455c(c0663o0M39243j)) {
            super.setButtonDrawable((Drawable) null);
            this.f33120l = AbstractC19008a.m60966b(context2, AbstractC17638f.f51031f);
            this.f33122n = true;
            if (this.f33121m == null) {
                this.f33121m = AbstractC19008a.m60966b(context2, AbstractC17638f.f51033h);
            }
        }
        this.f33124p = AbstractC13952c.m49398b(context2, c0663o0M39243j, AbstractC17645m.f51438N5);
        this.f33125q = AbstractC10946e0.m39129p(c0663o0M39243j.m2357k(AbstractC17645m.f51452O5, -1), PorterDuff.Mode.SRC_IN);
        this.f33116h = c0663o0M39243j.m2347a(AbstractC17645m.f51522T5, false);
        this.f33117i = c0663o0M39243j.m2347a(AbstractC17645m.f51466P5, true);
        this.f33118j = c0663o0M39243j.m2347a(AbstractC17645m.f51508S5, false);
        this.f33119k = c0663o0M39243j.m2362p(AbstractC17645m.f51494R5);
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51480Q5)) {
            setCheckedState(c0663o0M39243j.m2357k(AbstractC17645m.f51480Q5, 0));
        }
        c0663o0M39243j.m2367x();
        m38457e();
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(@Nullable Drawable drawable) {
        this.f33120l = drawable;
        this.f33122n = false;
        m38457e();
    }
}
