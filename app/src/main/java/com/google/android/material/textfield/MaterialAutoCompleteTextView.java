package com.google.android.material.textfield;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.ArrayRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.AbstractC10951i;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.MaterialShapeDrawable;
import d20.AbstractC13952c;
import java.lang.reflect.InvocationTargetException;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17641i;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p613t2.AbstractC21672a;
import t10.AbstractC21671a;

/* loaded from: classes5.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {

    /* renamed from: e */
    public final ListPopupWindow f34449e;

    /* renamed from: f */
    public final AccessibilityManager f34450f;

    /* renamed from: g */
    public final Rect f34451g;

    /* renamed from: h */
    public final int f34452h;

    /* renamed from: i */
    public final float f34453i;

    /* renamed from: j */
    public ColorStateList f34454j;

    /* renamed from: k */
    public int f34455k;

    /* renamed from: l */
    public ColorStateList f34456l;

    /* renamed from: com.google.android.material.textfield.MaterialAutoCompleteTextView$a */
    public class C11067a implements AdapterView.OnItemClickListener {
        public C11067a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
            MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
            MaterialAutoCompleteTextView.this.m39990j(i11 < 0 ? materialAutoCompleteTextView.f34449e.m2010v() : materialAutoCompleteTextView.getAdapter().getItem(i11));
            AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i11 < 0) {
                    view = MaterialAutoCompleteTextView.this.f34449e.m2013y();
                    i11 = MaterialAutoCompleteTextView.this.f34449e.m2012x();
                    j11 = MaterialAutoCompleteTextView.this.f34449e.m2011w();
                }
                onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f34449e.mo1658p(), view, i11, j11);
            }
            MaterialAutoCompleteTextView.this.f34449e.dismiss();
        }
    }

    /* renamed from: com.google.android.material.textfield.MaterialAutoCompleteTextView$b */
    public class C11068b extends ArrayAdapter {

        /* renamed from: a */
        public ColorStateList f34458a;

        /* renamed from: b */
        public ColorStateList f34459b;

        public C11068b(Context context, int i11, String[] strArr) {
            super(context, i11, strArr);
            m39996f();
        }

        /* renamed from: a */
        public final ColorStateList m39991a() {
            if (!m39993c() || !m39994d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{AbstractC21671a.m69425j(MaterialAutoCompleteTextView.this.f34455k, MaterialAutoCompleteTextView.this.f34456l.getColorForState(iArr2, 0)), AbstractC21671a.m69425j(MaterialAutoCompleteTextView.this.f34455k, MaterialAutoCompleteTextView.this.f34456l.getColorForState(iArr, 0)), MaterialAutoCompleteTextView.this.f34455k});
        }

        /* renamed from: b */
        public final Drawable m39992b() {
            if (!m39993c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(MaterialAutoCompleteTextView.this.f34455k);
            if (this.f34459b == null) {
                return colorDrawable;
            }
            AbstractC21672a.m69444o(colorDrawable, this.f34458a);
            return new RippleDrawable(this.f34459b, colorDrawable, null);
        }

        /* renamed from: c */
        public final boolean m39993c() {
            return MaterialAutoCompleteTextView.this.f34455k != 0;
        }

        /* renamed from: d */
        public final boolean m39994d() {
            return MaterialAutoCompleteTextView.this.f34456l != null;
        }

        /* renamed from: e */
        public final ColorStateList m39995e() {
            if (!m39994d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{MaterialAutoCompleteTextView.this.f34456l.getColorForState(iArr, 0), 0});
        }

        /* renamed from: f */
        public void m39996f() {
            this.f34459b = m39995e();
            this.f34458a = m39991a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i11, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                ViewCompat.m7206F0(textView, MaterialAutoCompleteTextView.this.getText().toString().contentEquals(textView.getText()) ? m39992b() : null);
            }
            return view2;
        }
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50860b);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (m39987g()) {
            this.f34449e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    /* renamed from: f */
    public final TextInputLayout m39986f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final boolean m39987g() {
        AccessibilityManager accessibilityManager = this.f34450f;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    @Nullable
    public ColorStateList getDropDownBackgroundTintList() {
        return this.f34454j;
    }

    @Override // android.widget.TextView
    @Nullable
    public CharSequence getHint() {
        TextInputLayout textInputLayoutM39986f = m39986f();
        return (textInputLayoutM39986f == null || !textInputLayoutM39986f.m40026R()) ? super.getHint() : textInputLayoutM39986f.getHint();
    }

    public float getPopupElevation() {
        return this.f34453i;
    }

    public int getSimpleItemSelectedColor() {
        return this.f34455k;
    }

    @Nullable
    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f34456l;
    }

    /* renamed from: h */
    public final int m39988h() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutM39986f = m39986f();
        int i11 = 0;
        if (adapter == null || textInputLayoutM39986f == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f34449e.m2012x()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i11) {
                view = null;
                i11 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutM39986f);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableM2000c = this.f34449e.m2000c();
        if (drawableM2000c != null) {
            drawableM2000c.getPadding(this.f34451g);
            Rect rect = this.f34451g;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutM39986f.getEndIconView().getMeasuredWidth();
    }

    /* renamed from: i */
    public final void m39989i() {
        TextInputLayout textInputLayoutM39986f = m39986f();
        if (textInputLayoutM39986f != null) {
            textInputLayoutM39986f.m40056p0();
        }
    }

    /* renamed from: j */
    public final void m39990j(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutM39986f = m39986f();
        if (textInputLayoutM39986f != null && textInputLayoutM39986f.m40026R() && super.getHint() == null && AbstractC10951i.m39141d()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f34449e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m39988h()), View.MeasureSpec.getSize(i11)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z11) {
        if (m39987g()) {
            return;
        }
        super.onWindowFocusChanged(z11);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(@Nullable T t11) {
        super.setAdapter(t11);
        this.f34449e.mo1928n(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        ListPopupWindow listPopupWindow = this.f34449e;
        if (listPopupWindow != null) {
            listPopupWindow.m1999a(drawable);
        }
    }

    public void setDropDownBackgroundTint(@ColorInt int i11) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i11));
    }

    public void setDropDownBackgroundTintList(@Nullable ColorStateList colorStateList) {
        this.f34454j = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) dropDownBackground).setFillColor(this.f34454j);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(@Nullable AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f34449e.m1993M(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i11) {
        super.setRawInputType(i11);
        m39989i();
    }

    public void setSimpleItemSelectedColor(int i11) {
        this.f34455k = i11;
        if (getAdapter() instanceof C11068b) {
            ((C11068b) getAdapter()).m39996f();
        }
    }

    public void setSimpleItemSelectedRippleColor(@Nullable ColorStateList colorStateList) {
        this.f34456l = colorStateList;
        if (getAdapter() instanceof C11068b) {
            ((C11068b) getAdapter()).m39996f();
        }
    }

    public void setSimpleItems(@ArrayRes int i11) {
        setSimpleItems(getResources().getStringArray(i11));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (m39987g()) {
            this.f34449e.mo1649d();
        } else {
            super.showDropDown();
        }
    }

    public MaterialAutoCompleteTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(AbstractC17651a.m57529c(context, attributeSet, i11, 0), attributeSet, i11);
        this.f34451g = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51907v4, i11, AbstractC17644l.f51231h, new int[0]);
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51921w4) && typedArrayM39242i.getInt(AbstractC17645m.f51921w4, 0) == 0) {
            setKeyListener(null);
        }
        this.f34452h = typedArrayM39242i.getResourceId(AbstractC17645m.f51963z4, AbstractC17641i.f51147u);
        this.f34453i = typedArrayM39242i.getDimensionPixelOffset(AbstractC17645m.f51935x4, AbstractC17637e.f50926C0);
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51949y4)) {
            this.f34454j = ColorStateList.valueOf(typedArrayM39242i.getColor(AbstractC17645m.f51949y4, 0));
        }
        this.f34455k = typedArrayM39242i.getColor(AbstractC17645m.f51255A4, 0);
        this.f34456l = AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51269B4);
        this.f34450f = (AccessibilityManager) context2.getSystemService("accessibility");
        ListPopupWindow listPopupWindow = new ListPopupWindow(context2);
        this.f34449e = listPopupWindow;
        listPopupWindow.m1990J(true);
        listPopupWindow.m1984D(this);
        listPopupWindow.m1989I(2);
        listPopupWindow.mo1928n(getAdapter());
        listPopupWindow.m1992L(new C11067a());
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51283C4)) {
            setSimpleItems(typedArrayM39242i.getResourceId(AbstractC17645m.f51283C4, 0));
        }
        typedArrayM39242i.recycle();
    }

    public void setSimpleItems(@NonNull String[] strArr) {
        setAdapter(new C11068b(getContext(), this.f34452h, strArr));
    }
}
