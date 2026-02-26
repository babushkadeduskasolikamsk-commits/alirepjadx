package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.BoolRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.internal.C10937a;
import com.google.android.material.internal.FlowLayout;
import java.util.List;
import java.util.Set;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p007a3.C0105y;

/* loaded from: classes5.dex */
public class ChipGroup extends FlowLayout {

    /* renamed from: k */
    public static final int f33161k = AbstractC17644l.f51206B;

    /* renamed from: e */
    public int f33162e;

    /* renamed from: f */
    public int f33163f;

    /* renamed from: g */
    public InterfaceC10854e f33164g;

    /* renamed from: h */
    public final C10937a f33165h;

    /* renamed from: i */
    public final int f33166i;

    /* renamed from: j */
    public final ViewGroupOnHierarchyChangeListenerC10855f f33167j;

    /* renamed from: com.google.android.material.chip.ChipGroup$a */
    public class C10850a implements C10937a.b {
        public C10850a() {
        }

        @Override // com.google.android.material.internal.C10937a.b
        /* renamed from: a */
        public void mo38512a(Set set) {
            if (ChipGroup.this.f33164g != null) {
                InterfaceC10854e interfaceC10854e = ChipGroup.this.f33164g;
                ChipGroup chipGroup = ChipGroup.this;
                interfaceC10854e.mo38513a(chipGroup, chipGroup.f33165h.m38989j(ChipGroup.this));
            }
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$b */
    public class C10851b implements InterfaceC10854e {
        public C10851b(InterfaceC10853d interfaceC10853d) {
        }

        @Override // com.google.android.material.chip.ChipGroup.InterfaceC10854e
        /* renamed from: a */
        public void mo38513a(ChipGroup chipGroup, List list) {
            if (ChipGroup.this.f33165h.m38991l()) {
                ChipGroup.this.getCheckedChipId();
                throw null;
            }
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$c */
    public static class C10852c extends ViewGroup.MarginLayoutParams {
        public C10852c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C10852c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C10852c(int i11, int i12) {
            super(i11, i12);
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$d */
    public interface InterfaceC10853d {
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$e */
    public interface InterfaceC10854e {
        /* renamed from: a */
        void mo38513a(ChipGroup chipGroup, List list);
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$f */
    public class ViewGroupOnHierarchyChangeListenerC10855f implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: a */
        public ViewGroup.OnHierarchyChangeListener f33170a;

        public ViewGroupOnHierarchyChangeListenerC10855f() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    view2.setId(ViewCompat.m7283p());
                }
                ChipGroup.this.f33165h.m38984e((Chip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f33170a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            ChipGroup chipGroup = ChipGroup.this;
            if (view == chipGroup && (view2 instanceof Chip)) {
                chipGroup.f33165h.m38993n((Chip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f33170a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }

        public /* synthetic */ ViewGroupOnHierarchyChangeListenerC10855f(ChipGroup chipGroup, C10850a c10850a) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ChipGroup(Context context, AttributeSet attributeSet, int i11) {
        int i12 = f33161k;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        C10937a c10937a = new C10937a();
        this.f33165h = c10937a;
        ViewGroupOnHierarchyChangeListenerC10855f viewGroupOnHierarchyChangeListenerC10855f = new ViewGroupOnHierarchyChangeListenerC10855f(this, null);
        this.f33167j = viewGroupOnHierarchyChangeListenerC10855f;
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(getContext(), attributeSet, AbstractC17645m.f51709h2, i11, i12, new int[0]);
        int dimensionPixelOffset = typedArrayM39242i.getDimensionPixelOffset(AbstractC17645m.f51737j2, 0);
        setChipSpacingHorizontal(typedArrayM39242i.getDimensionPixelOffset(AbstractC17645m.f51751k2, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayM39242i.getDimensionPixelOffset(AbstractC17645m.f51765l2, dimensionPixelOffset));
        setSingleLine(typedArrayM39242i.getBoolean(AbstractC17645m.f51793n2, false));
        setSingleSelection(typedArrayM39242i.getBoolean(AbstractC17645m.f51807o2, false));
        setSelectionRequired(typedArrayM39242i.getBoolean(AbstractC17645m.f51779m2, false));
        this.f33166i = typedArrayM39242i.getResourceId(AbstractC17645m.f51723i2, -1);
        typedArrayM39242i.recycle();
        c10937a.m38994o(new C10850a());
        super.setOnHierarchyChangeListener(viewGroupOnHierarchyChangeListenerC10855f);
        ViewCompat.m7220M0(this, 1);
    }

    private int getVisibleChipCount() {
        int i11 = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if ((getChildAt(i12) instanceof Chip) && m38510h(i12)) {
                i11++;
            }
        }
        return i11;
    }

    @Override // com.google.android.material.internal.FlowLayout
    /* renamed from: c */
    public boolean mo38508c() {
        return super.mo38508c();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C10852c);
    }

    /* renamed from: g */
    public int m38509g(View view) {
        if (!(view instanceof Chip)) {
            return -1;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if ((childAt instanceof Chip) && m38510h(i12)) {
                if (((Chip) childAt) == view) {
                    return i11;
                }
                i11++;
            }
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C10852c(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C10852c(getContext(), attributeSet);
    }

    @IdRes
    public int getCheckedChipId() {
        return this.f33165h.m38990k();
    }

    @NonNull
    public List<Integer> getCheckedChipIds() {
        return this.f33165h.m38989j(this);
    }

    @Dimension
    public int getChipSpacingHorizontal() {
        return this.f33162e;
    }

    @Dimension
    public int getChipSpacingVertical() {
        return this.f33163f;
    }

    /* renamed from: h */
    public final boolean m38510h(int i11) {
        return getChildAt(i11).getVisibility() == 0;
    }

    /* renamed from: i */
    public boolean m38511i() {
        return this.f33165h.m38991l();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i11 = this.f33166i;
        if (i11 != -1) {
            this.f33165h.m38985f(i11);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C0105y.m252W0(accessibilityNodeInfo).m335q0(C0105y.f.m366b(getRowCount(), mo38508c() ? getVisibleChipCount() : -1, false, m38511i() ? 1 : 2));
    }

    public void setChipSpacing(@Dimension int i11) {
        setChipSpacingHorizontal(i11);
        setChipSpacingVertical(i11);
    }

    public void setChipSpacingHorizontal(@Dimension int i11) {
        if (this.f33162e != i11) {
            this.f33162e = i11;
            setItemSpacing(i11);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(@DimenRes int i11) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i11));
    }

    public void setChipSpacingResource(@DimenRes int i11) {
        setChipSpacing(getResources().getDimensionPixelOffset(i11));
    }

    public void setChipSpacingVertical(@Dimension int i11) {
        if (this.f33163f != i11) {
            this.f33163f = i11;
            setLineSpacing(i11);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(@DimenRes int i11) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i11));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i11) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(@Nullable InterfaceC10853d interfaceC10853d) {
        if (interfaceC10853d == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new C10851b(interfaceC10853d));
        }
    }

    public void setOnCheckedStateChangeListener(@Nullable InterfaceC10854e interfaceC10854e) {
        this.f33164g = interfaceC10854e;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f33167j.f33170a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z11) {
        this.f33165h.m38995p(z11);
    }

    @Deprecated
    public void setShowDividerHorizontal(int i11) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i11) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // com.google.android.material.internal.FlowLayout
    public void setSingleLine(boolean z11) {
        super.setSingleLine(z11);
    }

    public void setSingleSelection(boolean z11) {
        this.f33165h.m38996q(z11);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C10852c(layoutParams);
    }

    public void setSingleLine(@BoolRes int i11) {
        setSingleLine(getResources().getBoolean(i11));
    }

    public void setSingleSelection(@BoolRes int i11) {
        setSingleSelection(getResources().getBoolean(i11));
    }
}
