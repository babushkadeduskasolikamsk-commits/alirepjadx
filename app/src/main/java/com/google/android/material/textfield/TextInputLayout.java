package com.google.android.material.textfield;

import a20.AbstractC0078i;
import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AbstractC0684z;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0646g;
import androidx.appcompat.widget.C0663o0;
import androidx.core.content.ContextCompat;
import androidx.core.view.AbstractC1682i;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.transition.AbstractC2835e;
import androidx.transition.C2832b;
import com.google.android.material.internal.AbstractC10943d;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.internal.C10939b;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import d20.AbstractC13952c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k10.AbstractC17635c;
import k10.AbstractC17636d;
import k10.AbstractC17637e;
import k10.AbstractC17639g;
import k10.AbstractC17643k;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import l10.AbstractC18834a;
import p007a3.C0105y;
import p404m0.AbstractC19008a;
import p613t2.AbstractC21672a;
import p802z2.C23299a;
import t10.AbstractC21671a;

/* loaded from: classes5.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: Q0 */
    public static final int f34463Q0 = AbstractC17644l.f51241r;

    /* renamed from: R0 */
    public static final int[][] f34464R0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* renamed from: A */
    public ColorStateList f34465A;

    /* renamed from: A0 */
    public int f34466A0;

    /* renamed from: B */
    public ColorStateList f34467B;

    /* renamed from: B0 */
    public int f34468B0;

    /* renamed from: C */
    public boolean f34469C;

    /* renamed from: C0 */
    public ColorStateList f34470C0;

    /* renamed from: D */
    public CharSequence f34471D;

    /* renamed from: D0 */
    public int f34472D0;

    /* renamed from: E */
    public boolean f34473E;

    /* renamed from: E0 */
    public int f34474E0;

    /* renamed from: F */
    public MaterialShapeDrawable f34475F;

    /* renamed from: F0 */
    public int f34476F0;

    /* renamed from: G */
    public MaterialShapeDrawable f34477G;

    /* renamed from: G0 */
    public int f34478G0;

    /* renamed from: H */
    public StateListDrawable f34479H;

    /* renamed from: H0 */
    public int f34480H0;

    /* renamed from: I */
    public boolean f34481I;

    /* renamed from: I0 */
    public boolean f34482I0;

    /* renamed from: J */
    public MaterialShapeDrawable f34483J;

    /* renamed from: J0 */
    public final C10939b f34484J0;

    /* renamed from: K */
    public MaterialShapeDrawable f34485K;

    /* renamed from: K0 */
    public boolean f34486K0;

    /* renamed from: L */
    public C11020a f34487L;

    /* renamed from: L0 */
    public boolean f34488L0;

    /* renamed from: M */
    public boolean f34489M;

    /* renamed from: M0 */
    public ValueAnimator f34490M0;

    /* renamed from: N */
    public final int f34491N;

    /* renamed from: N0 */
    public boolean f34492N0;

    /* renamed from: O */
    public int f34493O;

    /* renamed from: O0 */
    public boolean f34494O0;

    /* renamed from: P */
    public int f34495P;

    /* renamed from: P0 */
    public boolean f34496P0;

    /* renamed from: Q */
    public int f34497Q;

    /* renamed from: R */
    public int f34498R;

    /* renamed from: S */
    public int f34499S;

    /* renamed from: V */
    public int f34500V;

    /* renamed from: W */
    public int f34501W;

    /* renamed from: a */
    public final FrameLayout f34502a;

    /* renamed from: b */
    public final C11101y f34503b;

    /* renamed from: c */
    public final C11094r f34504c;

    /* renamed from: c0 */
    public final Rect f34505c0;

    /* renamed from: d */
    public EditText f34506d;

    /* renamed from: e */
    public CharSequence f34507e;

    /* renamed from: f */
    public int f34508f;

    /* renamed from: g */
    public int f34509g;

    /* renamed from: h */
    public int f34510h;

    /* renamed from: i */
    public int f34511i;

    /* renamed from: j */
    public final C11097u f34512j;

    /* renamed from: k */
    public boolean f34513k;

    /* renamed from: k0 */
    public final Rect f34514k0;

    /* renamed from: l */
    public int f34515l;

    /* renamed from: m */
    public boolean f34516m;

    /* renamed from: n */
    public InterfaceC11074e f34517n;

    /* renamed from: o */
    public TextView f34518o;

    /* renamed from: p */
    public int f34519p;

    /* renamed from: p0 */
    public final RectF f34520p0;

    /* renamed from: q */
    public int f34521q;

    /* renamed from: q0 */
    public Typeface f34522q0;

    /* renamed from: r */
    public CharSequence f34523r;

    /* renamed from: r0 */
    public Drawable f34524r0;

    /* renamed from: s */
    public boolean f34525s;

    /* renamed from: s0 */
    public int f34526s0;

    /* renamed from: t */
    public TextView f34527t;

    /* renamed from: t0 */
    public final LinkedHashSet f34528t0;

    /* renamed from: u */
    public ColorStateList f34529u;

    /* renamed from: u0 */
    public Drawable f34530u0;

    /* renamed from: v */
    public int f34531v;

    /* renamed from: v0 */
    public int f34532v0;

    /* renamed from: w */
    public C2832b f34533w;

    /* renamed from: w0 */
    public Drawable f34534w0;

    /* renamed from: x */
    public C2832b f34535x;

    /* renamed from: x0 */
    public ColorStateList f34536x0;

    /* renamed from: y */
    public ColorStateList f34537y;

    /* renamed from: y0 */
    public ColorStateList f34538y0;

    /* renamed from: z */
    public ColorStateList f34539z;

    /* renamed from: z0 */
    public int f34540z0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BoxBackgroundMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface EndIconMode {
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C11069a();

        /* renamed from: c */
        public CharSequence f34541c;

        /* renamed from: d */
        public boolean f34542d;

        /* renamed from: com.google.android.material.textfield.TextInputLayout$SavedState$a */
        public class C11069a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f34541c) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            TextUtils.writeToParcel(this.f34541c, parcel, i11);
            parcel.writeInt(this.f34542d ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f34541c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f34542d = parcel.readInt() == 1;
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$a */
    public class C11070a implements TextWatcher {
        public C11070a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout.this.m40062s0(!r0.f34494O0);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.f34513k) {
                textInputLayout.m40043i0(editable);
            }
            if (TextInputLayout.this.f34525s) {
                TextInputLayout.this.m40070w0(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$b */
    public class RunnableC11071b implements Runnable {
        public RunnableC11071b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f34504c.m40175h();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$c */
    public class C11072c implements ValueAnimator.AnimatorUpdateListener {
        public C11072c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f34484J0.m39098y0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$d */
    public static class C11073d extends C1665a {

        /* renamed from: d */
        public final TextInputLayout f34546d;

        public C11073d(TextInputLayout textInputLayout) {
            this.f34546d = textInputLayout;
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            EditText editText = this.f34546d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f34546d.getHint();
            CharSequence error = this.f34546d.getError();
            CharSequence placeholderText = this.f34546d.getPlaceholderText();
            int counterMaxLength = this.f34546d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f34546d.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zM40024P = this.f34546d.m40024P();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z11 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.f34546d.f34503b.m40275A(c0105y);
            if (!zIsEmpty) {
                c0105y.m293R0(text);
            } else if (!TextUtils.isEmpty(string)) {
                c0105y.m293R0(string);
                if (!zM40024P && placeholderText != null) {
                    c0105y.m293R0(string + AVFSCacheConstants.COMMA_SEP + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                c0105y.m293R0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    c0105y.m352z0(string);
                } else {
                    if (!zIsEmpty) {
                        string = ((Object) text) + AVFSCacheConstants.COMMA_SEP + string;
                    }
                    c0105y.m293R0(string);
                }
                c0105y.m285N0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            c0105y.m263C0(counterMaxLength);
            if (z11) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                c0105y.m344v0(error);
            }
            View viewM40265t = this.f34546d.f34512j.m40265t();
            if (viewM40265t != null) {
                c0105y.m259A0(viewM40265t);
            }
            this.f34546d.f34504c.m40185m().mo40131o(view, c0105y);
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: h */
        public void mo7532h(View view, AccessibilityEvent accessibilityEvent) {
            super.mo7532h(view, accessibilityEvent);
            this.f34546d.f34504c.m40185m().mo40132p(view, accessibilityEvent);
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$e */
    public interface InterfaceC11074e {
        /* renamed from: a */
        int mo40079a(Editable editable);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$f */
    public interface InterfaceC11075f {
        /* renamed from: a */
        void mo40080a(TextInputLayout textInputLayout);
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50893r0);
    }

    /* renamed from: H */
    public static Drawable m39999H(MaterialShapeDrawable materialShapeDrawable, int i11, int i12, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{AbstractC21671a.m69426k(i12, i11, 0.1f), i11}), materialShapeDrawable, materialShapeDrawable);
    }

    /* renamed from: K */
    public static Drawable m40000K(Context context, MaterialShapeDrawable materialShapeDrawable, int i11, int[][] iArr) {
        int iM69418c = AbstractC21671a.m69418c(context, AbstractC17635c.f50894s, "TextInputLayout");
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(materialShapeDrawable.getShapeAppearanceModel());
        int iM69426k = AbstractC21671a.m69426k(i11, iM69418c, 0.1f);
        materialShapeDrawable2.setFillColor(new ColorStateList(iArr, new int[]{iM69426k, 0}));
        materialShapeDrawable2.setTint(iM69418c);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM69426k, iM69418c});
        MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(materialShapeDrawable.getShapeAppearanceModel());
        materialShapeDrawable3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, materialShapeDrawable2, materialShapeDrawable3), materialShapeDrawable});
    }

    /* renamed from: W */
    public static void m40001W(ViewGroup viewGroup, boolean z11) {
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            childAt.setEnabled(z11);
            if (childAt instanceof ViewGroup) {
                m40001W((ViewGroup) childAt, z11);
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ int m40003b(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    @Nullable
    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f34506d;
        if (!(editText instanceof AutoCompleteTextView) || AbstractC11093q.m40134a(editText)) {
            return this.f34475F;
        }
        int iM69419d = AbstractC21671a.m69419d(this.f34506d, AbstractC17635c.f50880l);
        int i11 = this.f34493O;
        if (i11 == 2) {
            return m40000K(getContext(), this.f34475F, iM69419d, f34464R0);
        }
        if (i11 == 1) {
            return m39999H(this.f34475F, this.f34501W, iM69419d, f34464R0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f34479H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f34479H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f34479H.addState(new int[0], m40017G(false));
        }
        return this.f34479H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f34477G == null) {
            this.f34477G = m40017G(true);
        }
        return this.f34477G;
    }

    /* renamed from: j0 */
    public static void m40010j0(Context context, TextView textView, int i11, int i12, boolean z11) {
        textView.setContentDescription(context.getString(z11 ? AbstractC17643k.f51184f : AbstractC17643k.f51183e, Integer.valueOf(i11), Integer.valueOf(i12)));
    }

    private void setEditText(EditText editText) {
        if (this.f34506d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        getEndIconMode();
        this.f34506d = editText;
        int i11 = this.f34508f;
        if (i11 != -1) {
            setMinEms(i11);
        } else {
            setMinWidth(this.f34510h);
        }
        int i12 = this.f34509g;
        if (i12 != -1) {
            setMaxEms(i12);
        } else {
            setMaxWidth(this.f34511i);
        }
        this.f34481I = false;
        m40028T();
        setTextInputAccessibilityDelegate(new C11073d(this));
        this.f34484J0.m39039N0(this.f34506d.getTypeface());
        this.f34484J0.m39092v0(this.f34506d.getTextSize());
        int i13 = Build.VERSION.SDK_INT;
        this.f34484J0.m39082q0(this.f34506d.getLetterSpacing());
        int gravity = this.f34506d.getGravity();
        this.f34484J0.m39068j0((gravity & (-113)) | 48);
        this.f34484J0.m39090u0(gravity);
        this.f34506d.addTextChangedListener(new C11070a());
        if (this.f34536x0 == null) {
            this.f34536x0 = this.f34506d.getHintTextColors();
        }
        if (this.f34469C) {
            if (TextUtils.isEmpty(this.f34471D)) {
                CharSequence hint = this.f34506d.getHint();
                this.f34507e = hint;
                setHint(hint);
                this.f34506d.setHint((CharSequence) null);
            }
            this.f34473E = true;
        }
        if (i13 >= 29) {
            m40048l0();
        }
        if (this.f34518o != null) {
            m40043i0(this.f34506d.getText());
        }
        m40052n0();
        this.f34512j.m40251f();
        this.f34503b.bringToFront();
        this.f34504c.bringToFront();
        m40013C();
        this.f34504c.m40208x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m40064t0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f34471D)) {
            return;
        }
        this.f34471D = charSequence;
        this.f34484J0.m39033K0(charSequence);
        if (this.f34482I0) {
            return;
        }
        m40029U();
    }

    private void setPlaceholderTextEnabled(boolean z11) {
        if (this.f34525s == z11) {
            return;
        }
        if (z11) {
            m40044j();
        } else {
            m40032Y();
            this.f34527t = null;
        }
        this.f34525s = z11;
    }

    /* renamed from: A */
    public final C2832b m40011A() {
        C2832b c2832b = new C2832b();
        c2832b.mo13297Y(AbstractC0078i.m217f(getContext(), AbstractC17635c.f50848Q, 87));
        c2832b.mo13300a0(AbstractC0078i.m218g(getContext(), AbstractC17635c.f50854W, AbstractC18834a.f54913a));
        return c2832b;
    }

    /* renamed from: B */
    public final boolean m40012B() {
        return this.f34469C && !TextUtils.isEmpty(this.f34471D) && (this.f34475F instanceof AbstractC11084h);
    }

    /* renamed from: C */
    public final void m40013C() {
        Iterator it = this.f34528t0.iterator();
        while (it.hasNext()) {
            ((InterfaceC11075f) it.next()).mo40080a(this);
        }
    }

    /* renamed from: D */
    public final void m40014D(Canvas canvas) {
        MaterialShapeDrawable materialShapeDrawable;
        if (this.f34485K == null || (materialShapeDrawable = this.f34483J) == null) {
            return;
        }
        materialShapeDrawable.draw(canvas);
        if (this.f34506d.isFocused()) {
            Rect bounds = this.f34485K.getBounds();
            Rect bounds2 = this.f34483J.getBounds();
            float fM39022F = this.f34484J0.m39022F();
            int iCenterX = bounds2.centerX();
            bounds.left = AbstractC18834a.m60536c(iCenterX, bounds2.left, fM39022F);
            bounds.right = AbstractC18834a.m60536c(iCenterX, bounds2.right, fM39022F);
            this.f34485K.draw(canvas);
        }
    }

    /* renamed from: E */
    public final void m40015E(Canvas canvas) {
        if (this.f34469C) {
            this.f34484J0.m39071l(canvas);
        }
    }

    /* renamed from: F */
    public final void m40016F(boolean z11) {
        ValueAnimator valueAnimator = this.f34490M0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f34490M0.cancel();
        }
        if (z11 && this.f34488L0) {
            m40047l(0.0f);
        } else {
            this.f34484J0.m39098y0(0.0f);
        }
        if (m40012B() && ((AbstractC11084h) this.f34475F).m40104M()) {
            m40073y();
        }
        this.f34482I0 = true;
        m40020L();
        this.f34503b.m40289l(true);
        this.f34504c.m40148H(true);
    }

    /* renamed from: G */
    public final MaterialShapeDrawable m40017G(boolean z11) throws Resources.NotFoundException {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(AbstractC17637e.f50948N0);
        float f11 = z11 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f34506d;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(AbstractC17637e.f50933G);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(AbstractC17637e.f50928D0);
        C11020a c11020aM39541m = C11020a.m39493a().m39535E(f11).m39539I(f11).m39549v(dimensionPixelOffset).m39553z(dimensionPixelOffset).m39541m();
        EditText editText2 = this.f34506d;
        MaterialShapeDrawable materialShapeDrawableM39461m = MaterialShapeDrawable.m39461m(getContext(), popupElevation, editText2 instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText2).getDropDownBackgroundTintList() : null);
        materialShapeDrawableM39461m.setShapeAppearanceModel(c11020aM39541m);
        materialShapeDrawableM39461m.m39464D(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return materialShapeDrawableM39461m;
    }

    /* renamed from: I */
    public final int m40018I(int i11, boolean z11) {
        return i11 + ((z11 || getPrefixText() == null) ? (!z11 || getSuffixText() == null) ? this.f34506d.getCompoundPaddingLeft() : this.f34504c.m40209y() : this.f34503b.m40280c());
    }

    /* renamed from: J */
    public final int m40019J(int i11, boolean z11) {
        return i11 - ((z11 || getSuffixText() == null) ? (!z11 || getPrefixText() == null) ? this.f34506d.getCompoundPaddingRight() : this.f34503b.m40280c() : this.f34504c.m40209y());
    }

    /* renamed from: L */
    public final void m40020L() {
        TextView textView = this.f34527t;
        if (textView == null || !this.f34525s) {
            return;
        }
        textView.setText((CharSequence) null);
        AbstractC2835e.m13362b(this.f34502a, this.f34535x);
        this.f34527t.setVisibility(4);
    }

    /* renamed from: M */
    public boolean m40021M() {
        return this.f34504c.m40146F();
    }

    /* renamed from: N */
    public boolean m40022N() {
        return this.f34512j.m40231A();
    }

    /* renamed from: O */
    public boolean m40023O() {
        return this.f34512j.m40232B();
    }

    /* renamed from: P */
    public final boolean m40024P() {
        return this.f34482I0;
    }

    /* renamed from: Q */
    public final boolean m40025Q() {
        if (m40035b0()) {
            return true;
        }
        return this.f34518o != null && this.f34516m;
    }

    /* renamed from: R */
    public boolean m40026R() {
        return this.f34473E;
    }

    /* renamed from: S */
    public final boolean m40027S() {
        return this.f34493O == 1 && this.f34506d.getMinLines() <= 1;
    }

    /* renamed from: T */
    public final void m40028T() {
        m40055p();
        m40056p0();
        m40074y0();
        m40039f0();
        m40045k();
        if (this.f34493O != 0) {
            m40060r0();
        }
        m40033Z();
    }

    /* renamed from: U */
    public final void m40029U() {
        if (m40012B()) {
            RectF rectF = this.f34520p0;
            this.f34484J0.m39077o(rectF, this.f34506d.getWidth(), this.f34506d.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            m40053o(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f34497Q);
            ((AbstractC11084h) this.f34475F).m40107P(rectF);
        }
    }

    /* renamed from: V */
    public final void m40030V() {
        if (!m40012B() || this.f34482I0) {
            return;
        }
        m40073y();
        m40029U();
    }

    /* renamed from: X */
    public void m40031X() {
        this.f34503b.m40290m();
    }

    /* renamed from: Y */
    public final void m40032Y() {
        TextView textView = this.f34527t;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: Z */
    public final void m40033Z() {
        EditText editText = this.f34506d;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i11 = this.f34493O;
                if (i11 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i11 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* renamed from: a0 */
    public void m40034a0(TextView textView, int i11) {
        try {
            TextViewCompat.m7799q(textView, i11);
        } catch (Exception unused) {
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
            TextViewCompat.m7799q(textView, AbstractC17644l.f51226c);
            textView.setTextColor(ContextCompat.m6900d(getContext(), AbstractC17636d.f50906b));
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i11, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f34502a.addView(view, layoutParams2);
        this.f34502a.setLayoutParams(layoutParams);
        m40060r0();
        setEditText((EditText) view);
    }

    /* renamed from: b0 */
    public boolean m40035b0() {
        return this.f34512j.m40257l();
    }

    /* renamed from: c0 */
    public final boolean m40036c0() {
        return (this.f34504c.m40147G() || ((this.f34504c.m40141A() && m40021M()) || this.f34504c.m40205w() != null)) && this.f34504c.getMeasuredWidth() > 0;
    }

    /* renamed from: d0 */
    public final boolean m40037d0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f34503b.getMeasuredWidth() > 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i11) {
        EditText editText = this.f34506d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i11);
            return;
        }
        if (this.f34507e != null) {
            boolean z11 = this.f34473E;
            this.f34473E = false;
            CharSequence hint = editText.getHint();
            this.f34506d.setHint(this.f34507e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i11);
                return;
            } finally {
                this.f34506d.setHint(hint);
                this.f34473E = z11;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i11);
        onProvideAutofillVirtualStructure(viewStructure, i11);
        viewStructure.setChildCount(this.f34502a.getChildCount());
        for (int i12 = 0; i12 < this.f34502a.getChildCount(); i12++) {
            View childAt = this.f34502a.getChildAt(i12);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i12);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i11);
            if (childAt == this.f34506d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f34494O0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f34494O0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        m40015E(canvas);
        m40014D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f34492N0) {
            return;
        }
        this.f34492N0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C10939b c10939b = this.f34484J0;
        boolean zM39029I0 = c10939b != null ? c10939b.m39029I0(drawableState) : false;
        if (this.f34506d != null) {
            m40062s0(ViewCompat.m7257d0(this) && isEnabled());
        }
        m40052n0();
        m40074y0();
        if (zM39029I0) {
            invalidate();
        }
        this.f34492N0 = false;
    }

    /* renamed from: e0 */
    public final void m40038e0() {
        if (this.f34527t == null || !this.f34525s || TextUtils.isEmpty(this.f34523r)) {
            return;
        }
        this.f34527t.setText(this.f34523r);
        AbstractC2835e.m13362b(this.f34502a, this.f34533w);
        this.f34527t.setVisibility(0);
        this.f34527t.bringToFront();
        announceForAccessibility(this.f34523r);
    }

    /* renamed from: f0 */
    public final void m40039f0() {
        if (this.f34493O == 1) {
            if (AbstractC13952c.m49407k(getContext())) {
                this.f34495P = getResources().getDimensionPixelSize(AbstractC17637e.f50983e0);
            } else if (AbstractC13952c.m49406j(getContext())) {
                this.f34495P = getResources().getDimensionPixelSize(AbstractC17637e.f50981d0);
            }
        }
    }

    /* renamed from: g0 */
    public final void m40040g0(Rect rect) {
        MaterialShapeDrawable materialShapeDrawable = this.f34483J;
        if (materialShapeDrawable != null) {
            int i11 = rect.bottom;
            materialShapeDrawable.setBounds(rect.left, i11 - this.f34498R, rect.right, i11);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.f34485K;
        if (materialShapeDrawable2 != null) {
            int i12 = rect.bottom;
            materialShapeDrawable2.setBounds(rect.left, i12 - this.f34499S, rect.right, i12);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f34506d;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m40067v() : super.getBaseline();
    }

    @NonNull
    public MaterialShapeDrawable getBoxBackground() {
        int i11 = this.f34493O;
        if (i11 == 1 || i11 == 2) {
            return this.f34475F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f34501W;
    }

    public int getBoxBackgroundMode() {
        return this.f34493O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f34495P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return AbstractC10946e0.m39128o(this) ? this.f34487L.m39503j().mo51789a(this.f34520p0) : this.f34487L.m39505l().mo51789a(this.f34520p0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return AbstractC10946e0.m39128o(this) ? this.f34487L.m39505l().mo51789a(this.f34520p0) : this.f34487L.m39503j().mo51789a(this.f34520p0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return AbstractC10946e0.m39128o(this) ? this.f34487L.m39510r().mo51789a(this.f34520p0) : this.f34487L.m39512t().mo51789a(this.f34520p0);
    }

    public float getBoxCornerRadiusTopStart() {
        return AbstractC10946e0.m39128o(this) ? this.f34487L.m39512t().mo51789a(this.f34520p0) : this.f34487L.m39510r().mo51789a(this.f34520p0);
    }

    public int getBoxStrokeColor() {
        return this.f34468B0;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.f34470C0;
    }

    public int getBoxStrokeWidth() {
        return this.f34498R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f34499S;
    }

    public int getCounterMaxLength() {
        return this.f34515l;
    }

    @Nullable
    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f34513k && this.f34516m && (textView = this.f34518o) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.f34539z;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.f34537y;
    }

    @Nullable
    @RequiresApi
    public ColorStateList getCursorColor() {
        return this.f34465A;
    }

    @Nullable
    @RequiresApi
    public ColorStateList getCursorErrorColor() {
        return this.f34467B;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.f34536x0;
    }

    @Nullable
    public EditText getEditText() {
        return this.f34506d;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.f34504c.m40183l();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.f34504c.m40187n();
    }

    public int getEndIconMinSize() {
        return this.f34504c.m40189o();
    }

    public int getEndIconMode() {
        return this.f34504c.m40191p();
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.f34504c.m40193q();
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.f34504c.m40195r();
    }

    @Nullable
    public CharSequence getError() {
        if (this.f34512j.m40231A()) {
            return this.f34512j.m40261p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f34512j.m40259n();
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.f34512j.m40260o();
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        return this.f34512j.m40262q();
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.f34504c.m40197s();
    }

    @Nullable
    public CharSequence getHelperText() {
        if (this.f34512j.m40232B()) {
            return this.f34512j.m40264s();
        }
        return null;
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        return this.f34512j.m40266u();
    }

    @Nullable
    public CharSequence getHint() {
        if (this.f34469C) {
            return this.f34471D;
        }
        return null;
    }

    @VisibleForTesting
    public final float getHintCollapsedTextHeight() {
        return this.f34484J0.m39083r();
    }

    @VisibleForTesting
    public final int getHintCurrentCollapsedTextColor() {
        return this.f34484J0.m39093w();
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.f34538y0;
    }

    @NonNull
    public InterfaceC11074e getLengthCounter() {
        return this.f34517n;
    }

    public int getMaxEms() {
        return this.f34509g;
    }

    @Px
    public int getMaxWidth() {
        return this.f34511i;
    }

    public int getMinEms() {
        return this.f34508f;
    }

    @Px
    public int getMinWidth() {
        return this.f34510h;
    }

    @Nullable
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f34504c.m40201u();
    }

    @Nullable
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f34504c.m40203v();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.f34525s) {
            return this.f34523r;
        }
        return null;
    }

    @StyleRes
    public int getPlaceholderTextAppearance() {
        return this.f34531v;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.f34529u;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.f34503b.m40278a();
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.f34503b.m40279b();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.f34503b.m40281d();
    }

    @NonNull
    public C11020a getShapeAppearanceModel() {
        return this.f34487L;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.f34503b.m40282e();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.f34503b.m40283f();
    }

    public int getStartIconMinSize() {
        return this.f34503b.m40284g();
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.f34503b.m40285h();
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.f34504c.m40205w();
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.f34504c.m40207x();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.f34504c.m40211z();
    }

    @Nullable
    public Typeface getTypeface() {
        return this.f34522q0;
    }

    /* renamed from: h0 */
    public final void m40041h0() {
        if (this.f34518o != null) {
            EditText editText = this.f34506d;
            m40043i0(editText == null ? null : editText.getText());
        }
    }

    /* renamed from: i */
    public void m40042i(InterfaceC11075f interfaceC11075f) {
        this.f34528t0.add(interfaceC11075f);
        if (this.f34506d != null) {
            interfaceC11075f.mo40080a(this);
        }
    }

    /* renamed from: i0 */
    public void m40043i0(Editable editable) {
        int iMo40079a = this.f34517n.mo40079a(editable);
        boolean z11 = this.f34516m;
        int i11 = this.f34515l;
        if (i11 == -1) {
            this.f34518o.setText(String.valueOf(iMo40079a));
            this.f34518o.setContentDescription(null);
            this.f34516m = false;
        } else {
            this.f34516m = iMo40079a > i11;
            m40010j0(getContext(), this.f34518o, iMo40079a, this.f34515l, this.f34516m);
            if (z11 != this.f34516m) {
                m40046k0();
            }
            this.f34518o.setText(C23299a.m73697c().m73704j(getContext().getString(AbstractC17643k.f51185g, Integer.valueOf(iMo40079a), Integer.valueOf(this.f34515l))));
        }
        if (this.f34506d == null || z11 == this.f34516m) {
            return;
        }
        m40062s0(false);
        m40074y0();
        m40052n0();
    }

    /* renamed from: j */
    public final void m40044j() {
        TextView textView = this.f34527t;
        if (textView != null) {
            this.f34502a.addView(textView);
            this.f34527t.setVisibility(0);
        }
    }

    /* renamed from: k */
    public final void m40045k() {
        if (this.f34506d == null || this.f34493O != 1) {
            return;
        }
        if (AbstractC13952c.m49407k(getContext())) {
            EditText editText = this.f34506d;
            ViewCompat.m7234T0(editText, ViewCompat.m7221N(editText), getResources().getDimensionPixelSize(AbstractC17637e.f50979c0), ViewCompat.m7219M(this.f34506d), getResources().getDimensionPixelSize(AbstractC17637e.f50977b0));
        } else if (AbstractC13952c.m49406j(getContext())) {
            EditText editText2 = this.f34506d;
            ViewCompat.m7234T0(editText2, ViewCompat.m7221N(editText2), getResources().getDimensionPixelSize(AbstractC17637e.f50974a0), ViewCompat.m7219M(this.f34506d), getResources().getDimensionPixelSize(AbstractC17637e.f50971Z));
        }
    }

    /* renamed from: k0 */
    public final void m40046k0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f34518o;
        if (textView != null) {
            m40034a0(textView, this.f34516m ? this.f34519p : this.f34521q);
            if (!this.f34516m && (colorStateList2 = this.f34537y) != null) {
                this.f34518o.setTextColor(colorStateList2);
            }
            if (!this.f34516m || (colorStateList = this.f34539z) == null) {
                return;
            }
            this.f34518o.setTextColor(colorStateList);
        }
    }

    /* renamed from: l */
    public void m40047l(float f11) {
        if (this.f34484J0.m39022F() == f11) {
            return;
        }
        if (this.f34490M0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f34490M0 = valueAnimator;
            valueAnimator.setInterpolator(AbstractC0078i.m218g(getContext(), AbstractC17635c.f50853V, AbstractC18834a.f54914b));
            this.f34490M0.setDuration(AbstractC0078i.m217f(getContext(), AbstractC17635c.f50846O, 167));
            this.f34490M0.addUpdateListener(new C11072c());
        }
        this.f34490M0.setFloatValues(this.f34484J0.m39022F(), f11);
        this.f34490M0.start();
    }

    /* renamed from: l0 */
    public final void m40048l0() {
        ColorStateList colorStateList;
        ColorStateList colorStateListM69423h = this.f34465A;
        if (colorStateListM69423h == null) {
            colorStateListM69423h = AbstractC21671a.m69423h(getContext(), AbstractC17635c.f50878k);
        }
        EditText editText = this.f34506d;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = AbstractC21672a.m69447r(this.f34506d.getTextCursorDrawable()).mutate();
        if (m40025Q() && (colorStateList = this.f34467B) != null) {
            colorStateListM69423h = colorStateList;
        }
        AbstractC21672a.m69444o(drawableMutate, colorStateListM69423h);
    }

    /* renamed from: m */
    public final void m40049m() {
        MaterialShapeDrawable materialShapeDrawable = this.f34475F;
        if (materialShapeDrawable == null) {
            return;
        }
        C11020a shapeAppearanceModel = materialShapeDrawable.getShapeAppearanceModel();
        C11020a c11020a = this.f34487L;
        if (shapeAppearanceModel != c11020a) {
            this.f34475F.setShapeAppearanceModel(c11020a);
        }
        if (m40069w()) {
            this.f34475F.m39465E(this.f34497Q, this.f34500V);
        }
        int iM40057q = m40057q();
        this.f34501W = iM40057q;
        this.f34475F.setFillColor(ColorStateList.valueOf(iM40057q));
        m40051n();
        m40056p0();
    }

    /* renamed from: m0 */
    public boolean m40050m0() {
        boolean z11;
        if (this.f34506d == null) {
            return false;
        }
        boolean z12 = true;
        if (m40037d0()) {
            int measuredWidth = this.f34503b.getMeasuredWidth() - this.f34506d.getPaddingLeft();
            if (this.f34524r0 == null || this.f34526s0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f34524r0 = colorDrawable;
                this.f34526s0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrM7783a = TextViewCompat.m7783a(this.f34506d);
            Drawable drawable = drawableArrM7783a[0];
            Drawable drawable2 = this.f34524r0;
            if (drawable != drawable2) {
                TextViewCompat.m7792j(this.f34506d, drawable2, drawableArrM7783a[1], drawableArrM7783a[2], drawableArrM7783a[3]);
                z11 = true;
            }
            z11 = false;
        } else {
            if (this.f34524r0 != null) {
                Drawable[] drawableArrM7783a2 = TextViewCompat.m7783a(this.f34506d);
                TextViewCompat.m7792j(this.f34506d, null, drawableArrM7783a2[1], drawableArrM7783a2[2], drawableArrM7783a2[3]);
                this.f34524r0 = null;
                z11 = true;
            }
            z11 = false;
        }
        if (m40036c0()) {
            int measuredWidth2 = this.f34504c.m40211z().getMeasuredWidth() - this.f34506d.getPaddingRight();
            CheckableImageButton checkableImageButtonM40181k = this.f34504c.m40181k();
            if (checkableImageButtonM40181k != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonM40181k.getMeasuredWidth() + AbstractC1682i.m7612b((ViewGroup.MarginLayoutParams) checkableImageButtonM40181k.getLayoutParams());
            }
            Drawable[] drawableArrM7783a3 = TextViewCompat.m7783a(this.f34506d);
            Drawable drawable3 = this.f34530u0;
            if (drawable3 != null && this.f34532v0 != measuredWidth2) {
                this.f34532v0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                TextViewCompat.m7792j(this.f34506d, drawableArrM7783a3[0], drawableArrM7783a3[1], this.f34530u0, drawableArrM7783a3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f34530u0 = colorDrawable2;
                this.f34532v0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = drawableArrM7783a3[2];
            Drawable drawable5 = this.f34530u0;
            if (drawable4 != drawable5) {
                this.f34534w0 = drawable4;
                TextViewCompat.m7792j(this.f34506d, drawableArrM7783a3[0], drawableArrM7783a3[1], drawable5, drawableArrM7783a3[3]);
                return true;
            }
        } else if (this.f34530u0 != null) {
            Drawable[] drawableArrM7783a4 = TextViewCompat.m7783a(this.f34506d);
            if (drawableArrM7783a4[2] == this.f34530u0) {
                TextViewCompat.m7792j(this.f34506d, drawableArrM7783a4[0], drawableArrM7783a4[1], this.f34534w0, drawableArrM7783a4[3]);
            } else {
                z12 = z11;
            }
            this.f34530u0 = null;
            return z12;
        }
        return z11;
    }

    /* renamed from: n */
    public final void m40051n() {
        if (this.f34483J == null || this.f34485K == null) {
            return;
        }
        if (m40071x()) {
            this.f34483J.setFillColor(this.f34506d.isFocused() ? ColorStateList.valueOf(this.f34540z0) : ColorStateList.valueOf(this.f34500V));
            this.f34485K.setFillColor(ColorStateList.valueOf(this.f34500V));
        }
        invalidate();
    }

    /* renamed from: n0 */
    public void m40052n0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f34506d;
        if (editText == null || this.f34493O != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (AbstractC0684z.m2498a(background)) {
            background = background.mutate();
        }
        if (m40035b0()) {
            background.setColorFilter(C0646g.m2249e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f34516m && (textView = this.f34518o) != null) {
            background.setColorFilter(C0646g.m2249e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            AbstractC21672a.m69432c(background);
            this.f34506d.refreshDrawableState();
        }
    }

    /* renamed from: o */
    public final void m40053o(RectF rectF) {
        float f11 = rectF.left;
        int i11 = this.f34491N;
        rectF.left = f11 - i11;
        rectF.right += i11;
    }

    /* renamed from: o0 */
    public final void m40054o0() {
        ViewCompat.m7206F0(this.f34506d, getEditTextBoxBackground());
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f34484J0.m39049Y(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f34504c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f34496P0 = false;
        boolean zM40058q0 = m40058q0();
        boolean zM40050m0 = m40050m0();
        if (zM40058q0 || zM40050m0) {
            this.f34506d.post(new Runnable() { // from class: com.google.android.material.textfield.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34670a.f34506d.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        EditText editText = this.f34506d;
        if (editText != null) {
            Rect rect = this.f34505c0;
            AbstractC10943d.m39105a(this, editText, rect);
            m40040g0(rect);
            if (this.f34469C) {
                this.f34484J0.m39092v0(this.f34506d.getTextSize());
                int gravity = this.f34506d.getGravity();
                this.f34484J0.m39068j0((gravity & (-113)) | 48);
                this.f34484J0.m39090u0(gravity);
                this.f34484J0.m39060f0(m40059r(rect));
                this.f34484J0.m39080p0(m40065u(rect));
                this.f34484J0.m39051a0();
                if (!m40012B() || this.f34482I0) {
                    return;
                }
                m40029U();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (!this.f34496P0) {
            this.f34504c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f34496P0 = true;
        }
        m40066u0();
        this.f34504c.m40208x0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        setError(savedState.f34541c);
        if (savedState.f34542d) {
            post(new RunnableC11071b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i11) {
        super.onRtlPropertiesChanged(i11);
        boolean z11 = i11 == 1;
        if (z11 != this.f34489M) {
            float fMo51789a = this.f34487L.m39510r().mo51789a(this.f34520p0);
            float fMo51789a2 = this.f34487L.m39512t().mo51789a(this.f34520p0);
            C11020a c11020aM39541m = C11020a.m39493a().m39534D(this.f34487L.m39511s()).m39538H(this.f34487L.m39509q()).m39548u(this.f34487L.m39504k()).m39552y(this.f34487L.m39502i()).m39535E(fMo51789a2).m39539I(fMo51789a).m39549v(this.f34487L.m39505l().mo51789a(this.f34520p0)).m39553z(this.f34487L.m39503j().mo51789a(this.f34520p0)).m39541m();
            this.f34489M = z11;
            setShapeAppearanceModel(c11020aM39541m);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (m40035b0()) {
            savedState.f34541c = getError();
        }
        savedState.f34542d = this.f34504c.m40145E();
        return savedState;
    }

    /* renamed from: p */
    public final void m40055p() {
        int i11 = this.f34493O;
        if (i11 == 0) {
            this.f34475F = null;
            this.f34483J = null;
            this.f34485K = null;
            return;
        }
        if (i11 == 1) {
            this.f34475F = new MaterialShapeDrawable(this.f34487L);
            this.f34483J = new MaterialShapeDrawable();
            this.f34485K = new MaterialShapeDrawable();
        } else {
            if (i11 != 2) {
                throw new IllegalArgumentException(this.f34493O + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f34469C || (this.f34475F instanceof AbstractC11084h)) {
                this.f34475F = new MaterialShapeDrawable(this.f34487L);
            } else {
                this.f34475F = AbstractC11084h.m40102K(this.f34487L);
            }
            this.f34483J = null;
            this.f34485K = null;
        }
    }

    /* renamed from: p0 */
    public void m40056p0() {
        EditText editText = this.f34506d;
        if (editText == null || this.f34475F == null) {
            return;
        }
        if ((this.f34481I || editText.getBackground() == null) && this.f34493O != 0) {
            m40054o0();
            this.f34481I = true;
        }
    }

    /* renamed from: q */
    public final int m40057q() {
        return this.f34493O == 1 ? AbstractC21671a.m69425j(AbstractC21671a.m69420e(this, AbstractC17635c.f50894s, 0), this.f34501W) : this.f34501W;
    }

    /* renamed from: q0 */
    public final boolean m40058q0() {
        int iMax;
        if (this.f34506d == null || this.f34506d.getMeasuredHeight() >= (iMax = Math.max(this.f34504c.getMeasuredHeight(), this.f34503b.getMeasuredHeight()))) {
            return false;
        }
        this.f34506d.setMinimumHeight(iMax);
        return true;
    }

    /* renamed from: r */
    public final Rect m40059r(Rect rect) {
        if (this.f34506d == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f34514k0;
        boolean zM39128o = AbstractC10946e0.m39128o(this);
        rect2.bottom = rect.bottom;
        int i11 = this.f34493O;
        if (i11 == 1) {
            rect2.left = m40018I(rect.left, zM39128o);
            rect2.top = rect.top + this.f34495P;
            rect2.right = m40019J(rect.right, zM39128o);
            return rect2;
        }
        if (i11 != 2) {
            rect2.left = m40018I(rect.left, zM39128o);
            rect2.top = getPaddingTop();
            rect2.right = m40019J(rect.right, zM39128o);
            return rect2;
        }
        rect2.left = rect.left + this.f34506d.getPaddingLeft();
        rect2.top = rect.top - m40067v();
        rect2.right = rect.right - this.f34506d.getPaddingRight();
        return rect2;
    }

    /* renamed from: r0 */
    public final void m40060r0() {
        if (this.f34493O != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f34502a.getLayoutParams();
            int iM40067v = m40067v();
            if (iM40067v != layoutParams.topMargin) {
                layoutParams.topMargin = iM40067v;
                this.f34502a.requestLayout();
            }
        }
    }

    /* renamed from: s */
    public final int m40061s(Rect rect, Rect rect2, float f11) {
        return m40027S() ? (int) (rect2.top + f11) : rect.bottom - this.f34506d.getCompoundPaddingBottom();
    }

    /* renamed from: s0 */
    public void m40062s0(boolean z11) {
        m40064t0(z11, false);
    }

    public void setBoxBackgroundColor(@ColorInt int i11) {
        if (this.f34501W != i11) {
            this.f34501W = i11;
            this.f34472D0 = i11;
            this.f34476F0 = i11;
            this.f34478G0 = i11;
            m40049m();
        }
    }

    public void setBoxBackgroundColorResource(@ColorRes int i11) {
        setBoxBackgroundColor(ContextCompat.m6900d(getContext(), i11));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f34472D0 = defaultColor;
        this.f34501W = defaultColor;
        this.f34474E0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f34476F0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f34478G0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m40049m();
    }

    public void setBoxBackgroundMode(int i11) {
        if (i11 == this.f34493O) {
            return;
        }
        this.f34493O = i11;
        if (this.f34506d != null) {
            m40028T();
        }
    }

    public void setBoxCollapsedPaddingTop(int i11) {
        this.f34495P = i11;
    }

    public void setBoxCornerFamily(int i11) {
        this.f34487L = this.f34487L.m39514v().m39533C(i11, this.f34487L.m39510r()).m39537G(i11, this.f34487L.m39512t()).m39547t(i11, this.f34487L.m39503j()).m39551x(i11, this.f34487L.m39505l()).m39541m();
        m40049m();
    }

    public void setBoxStrokeColor(@ColorInt int i11) {
        if (this.f34468B0 != i11) {
            this.f34468B0 = i11;
            m40074y0();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f34540z0 = colorStateList.getDefaultColor();
            this.f34480H0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f34466A0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f34468B0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f34468B0 != colorStateList.getDefaultColor()) {
            this.f34468B0 = colorStateList.getDefaultColor();
        }
        m40074y0();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.f34470C0 != colorStateList) {
            this.f34470C0 = colorStateList;
            m40074y0();
        }
    }

    public void setBoxStrokeWidth(int i11) {
        this.f34498R = i11;
        m40074y0();
    }

    public void setBoxStrokeWidthFocused(int i11) {
        this.f34499S = i11;
        m40074y0();
    }

    public void setBoxStrokeWidthFocusedResource(@DimenRes int i11) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i11));
    }

    public void setBoxStrokeWidthResource(@DimenRes int i11) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i11));
    }

    public void setCounterEnabled(boolean z11) {
        if (this.f34513k != z11) {
            if (z11) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f34518o = appCompatTextView;
                appCompatTextView.setId(AbstractC17639g.f51094o0);
                Typeface typeface = this.f34522q0;
                if (typeface != null) {
                    this.f34518o.setTypeface(typeface);
                }
                this.f34518o.setMaxLines(1);
                this.f34512j.m40250e(this.f34518o, 2);
                AbstractC1682i.m7615e((ViewGroup.MarginLayoutParams) this.f34518o.getLayoutParams(), getResources().getDimensionPixelOffset(AbstractC17637e.f50972Z0));
                m40046k0();
                m40041h0();
            } else {
                this.f34512j.m40233C(this.f34518o, 2);
                this.f34518o = null;
            }
            this.f34513k = z11;
        }
    }

    public void setCounterMaxLength(int i11) {
        if (this.f34515l != i11) {
            if (i11 > 0) {
                this.f34515l = i11;
            } else {
                this.f34515l = -1;
            }
            if (this.f34513k) {
                m40041h0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i11) {
        if (this.f34519p != i11) {
            this.f34519p = i11;
            m40046k0();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f34539z != colorStateList) {
            this.f34539z = colorStateList;
            m40046k0();
        }
    }

    public void setCounterTextAppearance(int i11) {
        if (this.f34521q != i11) {
            this.f34521q = i11;
            m40046k0();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f34537y != colorStateList) {
            this.f34537y = colorStateList;
            m40046k0();
        }
    }

    @RequiresApi
    public void setCursorColor(@Nullable ColorStateList colorStateList) {
        if (this.f34465A != colorStateList) {
            this.f34465A = colorStateList;
            m40048l0();
        }
    }

    @RequiresApi
    public void setCursorErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.f34467B != colorStateList) {
            this.f34467B = colorStateList;
            if (m40025Q()) {
                m40048l0();
            }
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.f34536x0 = colorStateList;
        this.f34538y0 = colorStateList;
        if (this.f34506d != null) {
            m40062s0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        m40001W(this, z11);
        super.setEnabled(z11);
    }

    public void setEndIconActivated(boolean z11) {
        this.f34504c.m40154N(z11);
    }

    public void setEndIconCheckable(boolean z11) {
        this.f34504c.m40155O(z11);
    }

    public void setEndIconContentDescription(@StringRes int i11) {
        this.f34504c.m40156P(i11);
    }

    public void setEndIconDrawable(@DrawableRes int i11) {
        this.f34504c.m40158R(i11);
    }

    public void setEndIconMinSize(@IntRange int i11) {
        this.f34504c.m40160T(i11);
    }

    public void setEndIconMode(int i11) {
        this.f34504c.m40161U(i11);
    }

    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f34504c.m40162V(onClickListener);
    }

    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f34504c.m40163W(onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f34504c.m40164X(scaleType);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        this.f34504c.m40165Y(colorStateList);
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.f34504c.m40166Z(mode);
    }

    public void setEndIconVisible(boolean z11) {
        this.f34504c.m40167a0(z11);
    }

    public void setError(@Nullable CharSequence charSequence) {
        if (!this.f34512j.m40231A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f34512j.m40268w();
        } else {
            this.f34512j.m40247Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i11) {
        this.f34512j.m40235E(i11);
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        this.f34512j.m40236F(charSequence);
    }

    public void setErrorEnabled(boolean z11) {
        this.f34512j.m40237G(z11);
    }

    public void setErrorIconDrawable(@DrawableRes int i11) {
        this.f34504c.m40168b0(i11);
    }

    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f34504c.m40170d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f34504c.m40171e0(onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        this.f34504c.m40172f0(colorStateList);
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.f34504c.m40174g0(mode);
    }

    public void setErrorTextAppearance(@StyleRes int i11) {
        this.f34512j.m40238H(i11);
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        this.f34512j.m40239I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z11) {
        if (this.f34486K0 != z11) {
            this.f34486K0 = z11;
            m40062s0(false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (m40023O()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!m40023O()) {
                setHelperTextEnabled(true);
            }
            this.f34512j.m40248R(charSequence);
        }
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        this.f34512j.m40242L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z11) {
        this.f34512j.m40241K(z11);
    }

    public void setHelperTextTextAppearance(@StyleRes int i11) {
        this.f34512j.m40240J(i11);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.f34469C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z11) {
        this.f34488L0 = z11;
    }

    public void setHintEnabled(boolean z11) {
        if (z11 != this.f34469C) {
            this.f34469C = z11;
            if (z11) {
                CharSequence hint = this.f34506d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f34471D)) {
                        setHint(hint);
                    }
                    this.f34506d.setHint((CharSequence) null);
                }
                this.f34473E = true;
            } else {
                this.f34473E = false;
                if (!TextUtils.isEmpty(this.f34471D) && TextUtils.isEmpty(this.f34506d.getHint())) {
                    this.f34506d.setHint(this.f34471D);
                }
                setHintInternal(null);
            }
            if (this.f34506d != null) {
                m40060r0();
            }
        }
    }

    public void setHintTextAppearance(@StyleRes int i11) {
        this.f34484J0.m39062g0(i11);
        this.f34538y0 = this.f34484J0.m39079p();
        if (this.f34506d != null) {
            m40062s0(false);
            m40060r0();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f34538y0 != colorStateList) {
            if (this.f34536x0 == null) {
                this.f34484J0.m39066i0(colorStateList);
            }
            this.f34538y0 = colorStateList;
            if (this.f34506d != null) {
                m40062s0(false);
            }
        }
    }

    public void setLengthCounter(@NonNull InterfaceC11074e interfaceC11074e) {
        this.f34517n = interfaceC11074e;
    }

    public void setMaxEms(int i11) {
        this.f34509g = i11;
        EditText editText = this.f34506d;
        if (editText == null || i11 == -1) {
            return;
        }
        editText.setMaxEms(i11);
    }

    public void setMaxWidth(@Px int i11) {
        this.f34511i = i11;
        EditText editText = this.f34506d;
        if (editText == null || i11 == -1) {
            return;
        }
        editText.setMaxWidth(i11);
    }

    public void setMaxWidthResource(@DimenRes int i11) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i11));
    }

    public void setMinEms(int i11) {
        this.f34508f = i11;
        EditText editText = this.f34506d;
        if (editText == null || i11 == -1) {
            return;
        }
        editText.setMinEms(i11);
    }

    public void setMinWidth(@Px int i11) {
        this.f34510h = i11;
        EditText editText = this.f34506d;
        if (editText == null || i11 == -1) {
            return;
        }
        editText.setMinWidth(i11);
    }

    public void setMinWidthResource(@DimenRes int i11) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i11));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@StringRes int i11) {
        this.f34504c.m40178i0(i11);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i11) {
        this.f34504c.m40182k0(i11);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z11) {
        this.f34504c.m40186m0(z11);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.f34504c.m40188n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.f34504c.m40190o0(mode);
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        if (this.f34527t == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f34527t = appCompatTextView;
            appCompatTextView.setId(AbstractC17639g.f51100r0);
            ViewCompat.m7220M0(this.f34527t, 2);
            C2832b c2832bM40011A = m40011A();
            this.f34533w = c2832bM40011A;
            c2832bM40011A.mo13305e0(67L);
            this.f34535x = m40011A();
            setPlaceholderTextAppearance(this.f34531v);
            setPlaceholderTextColor(this.f34529u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f34525s) {
                setPlaceholderTextEnabled(true);
            }
            this.f34523r = charSequence;
        }
        m40068v0();
    }

    public void setPlaceholderTextAppearance(@StyleRes int i11) {
        this.f34531v = i11;
        TextView textView = this.f34527t;
        if (textView != null) {
            TextViewCompat.m7799q(textView, i11);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f34529u != colorStateList) {
            this.f34529u = colorStateList;
            TextView textView = this.f34527t;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        this.f34503b.m40291n(charSequence);
    }

    public void setPrefixTextAppearance(@StyleRes int i11) {
        this.f34503b.m40292o(i11);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.f34503b.m40293p(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull C11020a c11020a) {
        MaterialShapeDrawable materialShapeDrawable = this.f34475F;
        if (materialShapeDrawable == null || materialShapeDrawable.getShapeAppearanceModel() == c11020a) {
            return;
        }
        this.f34487L = c11020a;
        m40049m();
    }

    public void setStartIconCheckable(boolean z11) {
        this.f34503b.m40294q(z11);
    }

    public void setStartIconContentDescription(@StringRes int i11) {
        setStartIconContentDescription(i11 != 0 ? getResources().getText(i11) : null);
    }

    public void setStartIconDrawable(@DrawableRes int i11) {
        setStartIconDrawable(i11 != 0 ? AbstractC19008a.m60966b(getContext(), i11) : null);
    }

    public void setStartIconMinSize(@IntRange int i11) {
        this.f34503b.m40297t(i11);
    }

    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f34503b.m40298u(onClickListener);
    }

    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f34503b.m40299v(onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f34503b.m40300w(scaleType);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        this.f34503b.m40301x(colorStateList);
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.f34503b.m40302y(mode);
    }

    public void setStartIconVisible(boolean z11) {
        this.f34503b.m40303z(z11);
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        this.f34504c.m40192p0(charSequence);
    }

    public void setSuffixTextAppearance(@StyleRes int i11) {
        this.f34504c.m40194q0(i11);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.f34504c.m40196r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@Nullable C11073d c11073d) {
        EditText editText = this.f34506d;
        if (editText != null) {
            ViewCompat.m7196A0(editText, c11073d);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.f34522q0) {
            this.f34522q0 = typeface;
            this.f34484J0.m39039N0(typeface);
            this.f34512j.m40244N(typeface);
            TextView textView = this.f34518o;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* renamed from: t */
    public final int m40063t(Rect rect, float f11) {
        return m40027S() ? (int) (rect.centerY() - (f11 / 2.0f)) : rect.top + this.f34506d.getCompoundPaddingTop();
    }

    /* renamed from: t0 */
    public final void m40064t0(boolean z11, boolean z12) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f34506d;
        boolean z13 = false;
        boolean z14 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f34506d;
        if (editText2 != null && editText2.hasFocus()) {
            z13 = true;
        }
        ColorStateList colorStateList2 = this.f34536x0;
        if (colorStateList2 != null) {
            this.f34484J0.m39056d0(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f34536x0;
            this.f34484J0.m39056d0(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f34480H0) : this.f34480H0));
        } else if (m40035b0()) {
            this.f34484J0.m39056d0(this.f34512j.m40263r());
        } else if (this.f34516m && (textView = this.f34518o) != null) {
            this.f34484J0.m39056d0(textView.getTextColors());
        } else if (z13 && (colorStateList = this.f34538y0) != null) {
            this.f34484J0.m39066i0(colorStateList);
        }
        if (z14 || !this.f34486K0 || (isEnabled() && z13)) {
            if (z12 || this.f34482I0) {
                m40075z(z11);
                return;
            }
            return;
        }
        if (z12 || !this.f34482I0) {
            m40016F(z11);
        }
    }

    /* renamed from: u */
    public final Rect m40065u(Rect rect) {
        if (this.f34506d == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f34514k0;
        float fM39016C = this.f34484J0.m39016C();
        rect2.left = rect.left + this.f34506d.getCompoundPaddingLeft();
        rect2.top = m40063t(rect, fM39016C);
        rect2.right = rect.right - this.f34506d.getCompoundPaddingRight();
        rect2.bottom = m40061s(rect, rect2, fM39016C);
        return rect2;
    }

    /* renamed from: u0 */
    public final void m40066u0() {
        EditText editText;
        if (this.f34527t == null || (editText = this.f34506d) == null) {
            return;
        }
        this.f34527t.setGravity(editText.getGravity());
        this.f34527t.setPadding(this.f34506d.getCompoundPaddingLeft(), this.f34506d.getCompoundPaddingTop(), this.f34506d.getCompoundPaddingRight(), this.f34506d.getCompoundPaddingBottom());
    }

    /* renamed from: v */
    public final int m40067v() {
        float fM39083r;
        if (!this.f34469C) {
            return 0;
        }
        int i11 = this.f34493O;
        if (i11 == 0) {
            fM39083r = this.f34484J0.m39083r();
        } else {
            if (i11 != 2) {
                return 0;
            }
            fM39083r = this.f34484J0.m39083r() / 2.0f;
        }
        return (int) fM39083r;
    }

    /* renamed from: v0 */
    public final void m40068v0() {
        EditText editText = this.f34506d;
        m40070w0(editText == null ? null : editText.getText());
    }

    /* renamed from: w */
    public final boolean m40069w() {
        return this.f34493O == 2 && m40071x();
    }

    /* renamed from: w0 */
    public final void m40070w0(Editable editable) {
        if (this.f34517n.mo40079a(editable) != 0 || this.f34482I0) {
            m40020L();
        } else {
            m40038e0();
        }
    }

    /* renamed from: x */
    public final boolean m40071x() {
        return this.f34497Q > -1 && this.f34500V != 0;
    }

    /* renamed from: x0 */
    public final void m40072x0(boolean z11, boolean z12) {
        int defaultColor = this.f34470C0.getDefaultColor();
        int colorForState = this.f34470C0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f34470C0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z11) {
            this.f34500V = colorForState2;
        } else if (z12) {
            this.f34500V = colorForState;
        } else {
            this.f34500V = defaultColor;
        }
    }

    /* renamed from: y */
    public final void m40073y() {
        if (m40012B()) {
            ((AbstractC11084h) this.f34475F).m40105N();
        }
    }

    /* renamed from: y0 */
    public void m40074y0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f34475F == null || this.f34493O == 0) {
            return;
        }
        boolean z11 = false;
        boolean z12 = isFocused() || ((editText2 = this.f34506d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f34506d) != null && editText.isHovered())) {
            z11 = true;
        }
        if (!isEnabled()) {
            this.f34500V = this.f34480H0;
        } else if (m40035b0()) {
            if (this.f34470C0 != null) {
                m40072x0(z12, z11);
            } else {
                this.f34500V = getErrorCurrentTextColors();
            }
        } else if (!this.f34516m || (textView = this.f34518o) == null) {
            if (z12) {
                this.f34500V = this.f34468B0;
            } else if (z11) {
                this.f34500V = this.f34466A0;
            } else {
                this.f34500V = this.f34540z0;
            }
        } else if (this.f34470C0 != null) {
            m40072x0(z12, z11);
        } else {
            this.f34500V = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m40048l0();
        }
        this.f34504c.m40149I();
        m40031X();
        if (this.f34493O == 2) {
            int i11 = this.f34497Q;
            if (z12 && isEnabled()) {
                this.f34497Q = this.f34499S;
            } else {
                this.f34497Q = this.f34498R;
            }
            if (this.f34497Q != i11) {
                m40030V();
            }
        }
        if (this.f34493O == 1) {
            if (!isEnabled()) {
                this.f34501W = this.f34474E0;
            } else if (z11 && !z12) {
                this.f34501W = this.f34478G0;
            } else if (z12) {
                this.f34501W = this.f34476F0;
            } else {
                this.f34501W = this.f34472D0;
            }
        }
        m40049m();
    }

    /* renamed from: z */
    public final void m40075z(boolean z11) {
        ValueAnimator valueAnimator = this.f34490M0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f34490M0.cancel();
        }
        if (z11 && this.f34488L0) {
            m40047l(1.0f);
        } else {
            this.f34484J0.m39098y0(1.0f);
        }
        this.f34482I0 = false;
        if (m40012B()) {
            m40029U();
        }
        m40068v0();
        this.f34503b.m40289l(false);
        this.f34504c.m40148H(false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f34463Q0;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f34508f = -1;
        this.f34509g = -1;
        this.f34510h = -1;
        this.f34511i = -1;
        this.f34512j = new C11097u(this);
        this.f34517n = new InterfaceC11074e() { // from class: com.google.android.material.textfield.a0
            @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC11074e
            /* renamed from: a */
            public final int mo40079a(Editable editable) {
                return TextInputLayout.m40003b(editable);
            }
        };
        this.f34505c0 = new Rect();
        this.f34514k0 = new Rect();
        this.f34520p0 = new RectF();
        this.f34528t0 = new LinkedHashSet();
        C10939b c10939b = new C10939b(this);
        this.f34484J0 = c10939b;
        this.f34496P0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f34502a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = AbstractC18834a.f54913a;
        c10939b.m39035L0(timeInterpolator);
        c10939b.m39025G0(timeInterpolator);
        c10939b.m39068j0(8388659);
        C0663o0 c0663o0M39243j = AbstractC10968z.m39243j(context2, attributeSet, AbstractC17645m.f51676eb, i11, i12, AbstractC17645m.f51276Bb, AbstractC17645m.f51970zb, AbstractC17645m.f51528Tb, AbstractC17645m.f51594Yb, AbstractC17645m.f51649cc);
        C11101y c11101y = new C11101y(this, c0663o0M39243j);
        this.f34503b = c11101y;
        this.f34469C = c0663o0M39243j.m2347a(AbstractC17645m.f51635bc, true);
        setHint(c0663o0M39243j.m2362p(AbstractC17645m.f51746jb));
        this.f34488L0 = c0663o0M39243j.m2347a(AbstractC17645m.f51621ac, true);
        this.f34486K0 = c0663o0M39243j.m2347a(AbstractC17645m.f51555Vb, true);
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51774lb)) {
            setMinEms(c0663o0M39243j.m2357k(AbstractC17645m.f51774lb, -1));
        } else if (c0663o0M39243j.m2365s(AbstractC17645m.f51732ib)) {
            setMinWidth(c0663o0M39243j.m2352f(AbstractC17645m.f51732ib, -1));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51760kb)) {
            setMaxEms(c0663o0M39243j.m2357k(AbstractC17645m.f51760kb, -1));
        } else if (c0663o0M39243j.m2365s(AbstractC17645m.f51718hb)) {
            setMaxWidth(c0663o0M39243j.m2352f(AbstractC17645m.f51718hb, -1));
        }
        this.f34487L = C11020a.m39497e(context2, attributeSet, i11, i12).m39541m();
        this.f34491N = context2.getResources().getDimensionPixelOffset(AbstractC17637e.f50966W0);
        this.f34495P = c0663o0M39243j.m2351e(AbstractC17645m.f51816ob, 0);
        this.f34498R = c0663o0M39243j.m2352f(AbstractC17645m.f51914vb, context2.getResources().getDimensionPixelSize(AbstractC17637e.f50968X0));
        this.f34499S = c0663o0M39243j.m2352f(AbstractC17645m.f51928wb, context2.getResources().getDimensionPixelSize(AbstractC17637e.f50970Y0));
        this.f34497Q = this.f34498R;
        float fM2350d = c0663o0M39243j.m2350d(AbstractC17645m.f51872sb, -1.0f);
        float fM2350d2 = c0663o0M39243j.m2350d(AbstractC17645m.f51858rb, -1.0f);
        float fM2350d3 = c0663o0M39243j.m2350d(AbstractC17645m.f51830pb, -1.0f);
        float fM2350d4 = c0663o0M39243j.m2350d(AbstractC17645m.f51844qb, -1.0f);
        C11020a.b bVarM39514v = this.f34487L.m39514v();
        if (fM2350d >= 0.0f) {
            bVarM39514v.m39535E(fM2350d);
        }
        if (fM2350d2 >= 0.0f) {
            bVarM39514v.m39539I(fM2350d2);
        }
        if (fM2350d3 >= 0.0f) {
            bVarM39514v.m39553z(fM2350d3);
        }
        if (fM2350d4 >= 0.0f) {
            bVarM39514v.m39549v(fM2350d4);
        }
        this.f34487L = bVarM39514v.m39541m();
        ColorStateList colorStateListM49398b = AbstractC13952c.m49398b(context2, c0663o0M39243j, AbstractC17645m.f51788mb);
        if (colorStateListM49398b != null) {
            int defaultColor = colorStateListM49398b.getDefaultColor();
            this.f34472D0 = defaultColor;
            this.f34501W = defaultColor;
            if (colorStateListM49398b.isStateful()) {
                this.f34474E0 = colorStateListM49398b.getColorForState(new int[]{-16842910}, -1);
                this.f34476F0 = colorStateListM49398b.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f34478G0 = colorStateListM49398b.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f34476F0 = this.f34472D0;
                ColorStateList colorStateListM60965a = AbstractC19008a.m60965a(context2, AbstractC17636d.f50917m);
                this.f34474E0 = colorStateListM60965a.getColorForState(new int[]{-16842910}, -1);
                this.f34478G0 = colorStateListM60965a.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f34501W = 0;
            this.f34472D0 = 0;
            this.f34474E0 = 0;
            this.f34476F0 = 0;
            this.f34478G0 = 0;
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51704gb)) {
            ColorStateList colorStateListM2349c = c0663o0M39243j.m2349c(AbstractC17645m.f51704gb);
            this.f34538y0 = colorStateListM2349c;
            this.f34536x0 = colorStateListM2349c;
        }
        ColorStateList colorStateListM49398b2 = AbstractC13952c.m49398b(context2, c0663o0M39243j, AbstractC17645m.f51886tb);
        this.f34468B0 = c0663o0M39243j.m2348b(AbstractC17645m.f51886tb, 0);
        this.f34540z0 = ContextCompat.m6900d(context2, AbstractC17636d.f50918n);
        this.f34480H0 = ContextCompat.m6900d(context2, AbstractC17636d.f50919o);
        this.f34466A0 = ContextCompat.m6900d(context2, AbstractC17636d.f50920p);
        if (colorStateListM49398b2 != null) {
            setBoxStrokeColorStateList(colorStateListM49398b2);
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51900ub)) {
            setBoxStrokeErrorColor(AbstractC13952c.m49398b(context2, c0663o0M39243j, AbstractC17645m.f51900ub));
        }
        if (c0663o0M39243j.m2360n(AbstractC17645m.f51649cc, -1) != -1) {
            setHintTextAppearance(c0663o0M39243j.m2360n(AbstractC17645m.f51649cc, 0));
        }
        this.f34465A = c0663o0M39243j.m2349c(AbstractC17645m.f51304Db);
        this.f34467B = c0663o0M39243j.m2349c(AbstractC17645m.f51318Eb);
        int iM2360n = c0663o0M39243j.m2360n(AbstractC17645m.f51528Tb, 0);
        CharSequence charSequenceM2362p = c0663o0M39243j.m2362p(AbstractC17645m.f51458Ob);
        int iM2357k = c0663o0M39243j.m2357k(AbstractC17645m.f51444Nb, 1);
        boolean zM2347a = c0663o0M39243j.m2347a(AbstractC17645m.f51472Pb, false);
        int iM2360n2 = c0663o0M39243j.m2360n(AbstractC17645m.f51594Yb, 0);
        boolean zM2347a2 = c0663o0M39243j.m2347a(AbstractC17645m.f51581Xb, false);
        CharSequence charSequenceM2362p2 = c0663o0M39243j.m2362p(AbstractC17645m.f51568Wb);
        int iM2360n3 = c0663o0M39243j.m2360n(AbstractC17645m.f51761kc, 0);
        CharSequence charSequenceM2362p3 = c0663o0M39243j.m2362p(AbstractC17645m.f51747jc);
        boolean zM2347a3 = c0663o0M39243j.m2347a(AbstractC17645m.f51942xb, false);
        setCounterMaxLength(c0663o0M39243j.m2357k(AbstractC17645m.f51956yb, -1));
        this.f34521q = c0663o0M39243j.m2360n(AbstractC17645m.f51276Bb, 0);
        this.f34519p = c0663o0M39243j.m2360n(AbstractC17645m.f51970zb, 0);
        setBoxBackgroundMode(c0663o0M39243j.m2357k(AbstractC17645m.f51802nb, 0));
        setErrorContentDescription(charSequenceM2362p);
        setErrorAccessibilityLiveRegion(iM2357k);
        setCounterOverflowTextAppearance(this.f34519p);
        setHelperTextTextAppearance(iM2360n2);
        setErrorTextAppearance(iM2360n);
        setCounterTextAppearance(this.f34521q);
        setPlaceholderText(charSequenceM2362p3);
        setPlaceholderTextAppearance(iM2360n3);
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51542Ub)) {
            setErrorTextColor(c0663o0M39243j.m2349c(AbstractC17645m.f51542Ub));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51607Zb)) {
            setHelperTextColor(c0663o0M39243j.m2349c(AbstractC17645m.f51607Zb));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51663dc)) {
            setHintTextColor(c0663o0M39243j.m2349c(AbstractC17645m.f51663dc));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51290Cb)) {
            setCounterTextColor(c0663o0M39243j.m2349c(AbstractC17645m.f51290Cb));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51262Ab)) {
            setCounterOverflowTextColor(c0663o0M39243j.m2349c(AbstractC17645m.f51262Ab));
        }
        if (c0663o0M39243j.m2365s(AbstractC17645m.f51775lc)) {
            setPlaceholderTextColor(c0663o0M39243j.m2349c(AbstractC17645m.f51775lc));
        }
        C11094r c11094r = new C11094r(this, c0663o0M39243j);
        this.f34504c = c11094r;
        boolean zM2347a4 = c0663o0M39243j.m2347a(AbstractC17645m.f51690fb, true);
        c0663o0M39243j.m2367x();
        ViewCompat.m7220M0(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            ViewCompat.m7224O0(this, 1);
        }
        frameLayout.addView(c11101y);
        frameLayout.addView(c11094r);
        addView(frameLayout);
        setEnabled(zM2347a4);
        setHelperTextEnabled(zM2347a2);
        setErrorEnabled(zM2347a);
        setCounterEnabled(zM2347a3);
        setHelperText(charSequenceM2362p2);
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        this.f34504c.m40157Q(charSequence);
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        this.f34504c.m40159S(drawable);
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.f34504c.m40169c0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.f34504c.m40180j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.f34504c.m40184l0(drawable);
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        this.f34503b.m40295r(charSequence);
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.f34503b.m40296s(drawable);
    }

    public void setHint(@StringRes int i11) {
        setHint(i11 != 0 ? getResources().getText(i11) : null);
    }
}
