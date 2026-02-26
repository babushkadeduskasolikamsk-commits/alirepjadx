package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.emoji2.text.EmojiCompat;
import com.alibaba.wireless.security.SecExceptionCode;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18822h;
import p378l0.AbstractC18824j;
import p404m0.AbstractC19008a;
import p480p0.C19997a;
import p613t2.AbstractC21672a;

/* loaded from: classes3.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: S */
    public static final Property f2171S = new C0622a(Float.class, "thumbPos");

    /* renamed from: V */
    public static final int[] f2172V = {R.attr.state_checked};

    /* renamed from: A */
    public int f2173A;

    /* renamed from: B */
    public int f2174B;

    /* renamed from: C */
    public int f2175C;

    /* renamed from: D */
    public int f2176D;

    /* renamed from: E */
    public int f2177E;

    /* renamed from: F */
    public int f2178F;

    /* renamed from: G */
    public int f2179G;

    /* renamed from: H */
    public boolean f2180H;

    /* renamed from: I */
    public final TextPaint f2181I;

    /* renamed from: J */
    public ColorStateList f2182J;

    /* renamed from: K */
    public Layout f2183K;

    /* renamed from: L */
    public Layout f2184L;

    /* renamed from: M */
    public TransformationMethod f2185M;

    /* renamed from: N */
    public ObjectAnimator f2186N;

    /* renamed from: O */
    public final C0668r f2187O;

    /* renamed from: P */
    public C0650i f2188P;

    /* renamed from: Q */
    public C0623b f2189Q;

    /* renamed from: R */
    public final Rect f2190R;

    /* renamed from: a */
    public Drawable f2191a;

    /* renamed from: b */
    public ColorStateList f2192b;

    /* renamed from: c */
    public PorterDuff.Mode f2193c;

    /* renamed from: d */
    public boolean f2194d;

    /* renamed from: e */
    public boolean f2195e;

    /* renamed from: f */
    public Drawable f2196f;

    /* renamed from: g */
    public ColorStateList f2197g;

    /* renamed from: h */
    public PorterDuff.Mode f2198h;

    /* renamed from: i */
    public boolean f2199i;

    /* renamed from: j */
    public boolean f2200j;

    /* renamed from: k */
    public int f2201k;

    /* renamed from: l */
    public int f2202l;

    /* renamed from: m */
    public int f2203m;

    /* renamed from: n */
    public boolean f2204n;

    /* renamed from: o */
    public CharSequence f2205o;

    /* renamed from: p */
    public CharSequence f2206p;

    /* renamed from: q */
    public CharSequence f2207q;

    /* renamed from: r */
    public CharSequence f2208r;

    /* renamed from: s */
    public boolean f2209s;

    /* renamed from: t */
    public int f2210t;

    /* renamed from: u */
    public int f2211u;

    /* renamed from: v */
    public float f2212v;

    /* renamed from: w */
    public float f2213w;

    /* renamed from: x */
    public VelocityTracker f2214x;

    /* renamed from: y */
    public int f2215y;

    /* renamed from: z */
    public float f2216z;

    /* renamed from: androidx.appcompat.widget.SwitchCompat$a */
    public class C0622a extends Property {
        public C0622a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f2216z);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f11) {
            switchCompat.setThumbPosition(f11.floatValue());
        }
    }

    /* renamed from: androidx.appcompat.widget.SwitchCompat$b */
    public static class C0623b extends EmojiCompat.AbstractC1955f {

        /* renamed from: a */
        public final Reference f2217a;

        public C0623b(SwitchCompat switchCompat) {
            this.f2217a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.EmojiCompat.AbstractC1955f
        /* renamed from: a */
        public void mo2087a(Throwable th2) {
            SwitchCompat switchCompat = (SwitchCompat) this.f2217a.get();
            if (switchCompat != null) {
                switchCompat.m2077j();
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.AbstractC1955f
        /* renamed from: b */
        public void mo2088b() {
            SwitchCompat switchCompat = (SwitchCompat) this.f2217a.get();
            if (switchCompat != null) {
                switchCompat.m2077j();
            }
        }
    }

    public SwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18815a.f54456K);
    }

    /* renamed from: f */
    public static float m2068f(float f11, float f12, float f13) {
        return f11 < f12 ? f12 : f11 > f13 ? f13 : f11;
    }

    @NonNull
    private C0650i getEmojiTextViewHelper() {
        if (this.f2188P == null) {
            this.f2188P = new C0650i(this);
        }
        return this.f2188P;
    }

    private boolean getTargetCheckedState() {
        return this.f2216z > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((AbstractC0685z0.m2506b(this) ? 1.0f - this.f2216z : this.f2216z) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f2196f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f2190R;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f2191a;
        Rect rectM2501d = drawable2 != null ? AbstractC0684z.m2501d(drawable2) : AbstractC0684z.f2518c;
        return ((((this.f2173A - this.f2175C) - rect.left) - rect.right) - rectM2501d.left) - rectM2501d.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f2207q = charSequence;
        this.f2208r = m2074g(charSequence);
        this.f2184L = null;
        if (this.f2209s) {
            m2083p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f2205o = charSequence;
        this.f2206p = m2074g(charSequence);
        this.f2183K = null;
        if (this.f2209s) {
            m2083p();
        }
    }

    /* renamed from: a */
    public final void m2069a(boolean z11) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<SwitchCompat, Float>) f2171S, z11 ? 1.0f : 0.0f);
        this.f2186N = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f2186N.setAutoCancel(true);
        this.f2186N.start();
    }

    /* renamed from: b */
    public final void m2070b() {
        Drawable drawable = this.f2191a;
        if (drawable != null) {
            if (this.f2194d || this.f2195e) {
                Drawable drawableMutate = AbstractC21672a.m69447r(drawable).mutate();
                this.f2191a = drawableMutate;
                if (this.f2194d) {
                    AbstractC21672a.m69444o(drawableMutate, this.f2192b);
                }
                if (this.f2195e) {
                    AbstractC21672a.m69445p(this.f2191a, this.f2193c);
                }
                if (this.f2191a.isStateful()) {
                    this.f2191a.setState(getDrawableState());
                }
            }
        }
    }

    /* renamed from: c */
    public final void m2071c() {
        Drawable drawable = this.f2196f;
        if (drawable != null) {
            if (this.f2199i || this.f2200j) {
                Drawable drawableMutate = AbstractC21672a.m69447r(drawable).mutate();
                this.f2196f = drawableMutate;
                if (this.f2199i) {
                    AbstractC21672a.m69444o(drawableMutate, this.f2197g);
                }
                if (this.f2200j) {
                    AbstractC21672a.m69445p(this.f2196f, this.f2198h);
                }
                if (this.f2196f.isStateful()) {
                    this.f2196f.setState(getDrawableState());
                }
            }
        }
    }

    /* renamed from: d */
    public final void m2072d() {
        ObjectAnimator objectAnimator = this.f2186N;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i11;
        int i12;
        Rect rect = this.f2190R;
        int i13 = this.f2176D;
        int i14 = this.f2177E;
        int i15 = this.f2178F;
        int i16 = this.f2179G;
        int thumbOffset = getThumbOffset() + i13;
        Drawable drawable = this.f2191a;
        Rect rectM2501d = drawable != null ? AbstractC0684z.m2501d(drawable) : AbstractC0684z.f2518c;
        Drawable drawable2 = this.f2196f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i17 = rect.left;
            thumbOffset += i17;
            if (rectM2501d != null) {
                int i18 = rectM2501d.left;
                if (i18 > i17) {
                    i13 += i18 - i17;
                }
                int i19 = rectM2501d.top;
                int i21 = rect.top;
                i11 = i19 > i21 ? (i19 - i21) + i14 : i14;
                int i22 = rectM2501d.right;
                int i23 = rect.right;
                if (i22 > i23) {
                    i15 -= i22 - i23;
                }
                int i24 = rectM2501d.bottom;
                int i25 = rect.bottom;
                if (i24 > i25) {
                    i12 = i16 - (i24 - i25);
                }
                this.f2196f.setBounds(i13, i11, i15, i12);
            } else {
                i11 = i14;
            }
            i12 = i16;
            this.f2196f.setBounds(i13, i11, i15, i12);
        }
        Drawable drawable3 = this.f2191a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i26 = thumbOffset - rect.left;
            int i27 = thumbOffset + this.f2175C + rect.right;
            this.f2191a.setBounds(i26, i14, i27, i16);
            Drawable background = getBackground();
            if (background != null) {
                AbstractC21672a.m69441l(background, i26, i14, i27, i16);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        Drawable drawable = this.f2191a;
        if (drawable != null) {
            AbstractC21672a.m69440k(drawable, f11, f12);
        }
        Drawable drawable2 = this.f2196f;
        if (drawable2 != null) {
            AbstractC21672a.m69440k(drawable2, f11, f12);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2191a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f2196f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m2073e(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* renamed from: g */
    public final CharSequence m2074g(CharSequence charSequence) {
        TransformationMethod transformationMethodM2282f = getEmojiTextViewHelper().m2282f(this.f2185M);
        return transformationMethodM2282f != null ? transformationMethodM2282f.getTransformation(charSequence, this) : charSequence;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!AbstractC0685z0.m2506b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f2173A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f2203m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (AbstractC0685z0.m2506b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f2173A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f2203m : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.m7801s(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f2209s;
    }

    public boolean getSplitTrack() {
        return this.f2204n;
    }

    public int getSwitchMinWidth() {
        return this.f2202l;
    }

    public int getSwitchPadding() {
        return this.f2203m;
    }

    public CharSequence getTextOff() {
        return this.f2207q;
    }

    public CharSequence getTextOn() {
        return this.f2205o;
    }

    public Drawable getThumbDrawable() {
        return this.f2191a;
    }

    @FloatRange
    public final float getThumbPosition() {
        return this.f2216z;
    }

    public int getThumbTextPadding() {
        return this.f2201k;
    }

    @Nullable
    public ColorStateList getThumbTintList() {
        return this.f2192b;
    }

    @Nullable
    public PorterDuff.Mode getThumbTintMode() {
        return this.f2193c;
    }

    public Drawable getTrackDrawable() {
        return this.f2196f;
    }

    @Nullable
    public ColorStateList getTrackTintList() {
        return this.f2197g;
    }

    @Nullable
    public PorterDuff.Mode getTrackTintMode() {
        return this.f2198h;
    }

    /* renamed from: h */
    public final boolean m2075h(float f11, float f12) {
        if (this.f2191a == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f2191a.getPadding(this.f2190R);
        int i11 = this.f2177E;
        int i12 = this.f2211u;
        int i13 = i11 - i12;
        int i14 = (this.f2176D + thumbOffset) - i12;
        int i15 = this.f2175C + i14;
        Rect rect = this.f2190R;
        return f11 > ((float) i14) && f11 < ((float) (((i15 + rect.left) + rect.right) + i12)) && f12 > ((float) i13) && f12 < ((float) (this.f2179G + i12));
    }

    /* renamed from: i */
    public final Layout m2076i(CharSequence charSequence) {
        return new StaticLayout(charSequence, this.f2181I, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* renamed from: j */
    public void m2077j() {
        setTextOnInternal(this.f2205o);
        setTextOffInternal(this.f2207q);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2191a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2196f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f2186N;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f2186N.end();
        this.f2186N = null;
    }

    /* renamed from: k */
    public final void m2078k() throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f2207q;
            if (string == null) {
                string = getResources().getString(AbstractC18822h.f54625c);
            }
            ViewCompat.m7242X0(this, string);
        }
    }

    /* renamed from: l */
    public final void m2079l() throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f2205o;
            if (string == null) {
                string = getResources().getString(AbstractC18822h.f54626d);
            }
            ViewCompat.m7242X0(this, string);
        }
    }

    /* renamed from: m */
    public void m2080m(Context context, int i11) {
        C0663o0 c0663o0M2344t = C0663o0.m2344t(context, i11, AbstractC18824j.f54790c3);
        ColorStateList colorStateListM2349c = c0663o0M2344t.m2349c(AbstractC18824j.f54812g3);
        if (colorStateListM2349c != null) {
            this.f2182J = colorStateListM2349c;
        } else {
            this.f2182J = getTextColors();
        }
        int iM2352f = c0663o0M2344t.m2352f(AbstractC18824j.f54796d3, 0);
        if (iM2352f != 0) {
            float f11 = iM2352f;
            if (f11 != this.f2181I.getTextSize()) {
                this.f2181I.setTextSize(f11);
                requestLayout();
            }
        }
        m2082o(c0663o0M2344t.m2357k(AbstractC18824j.f54802e3, -1), c0663o0M2344t.m2357k(AbstractC18824j.f54807f3, -1));
        if (c0663o0M2344t.m2347a(AbstractC18824j.f54847n3, false)) {
            this.f2185M = new C19997a(getContext());
        } else {
            this.f2185M = null;
        }
        setTextOnInternal(this.f2205o);
        setTextOffInternal(this.f2207q);
        c0663o0M2344t.m2367x();
    }

    /* renamed from: n */
    public void m2081n(Typeface typeface, int i11) {
        if (i11 <= 0) {
            this.f2181I.setFakeBoldText(false);
            this.f2181I.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i11) : Typeface.create(typeface, i11);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i12 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i11;
            this.f2181I.setFakeBoldText((i12 & 1) != 0);
            this.f2181I.setTextSkewX((i12 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    /* renamed from: o */
    public final void m2082o(int i11, int i12) {
        m2081n(i11 != 1 ? i11 != 2 ? i11 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, i12);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2172V);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f2190R;
        Drawable drawable = this.f2196f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i11 = this.f2177E;
        int i12 = this.f2179G;
        int i13 = i11 + rect.top;
        int i14 = i12 - rect.bottom;
        Drawable drawable2 = this.f2191a;
        if (drawable != null) {
            if (!this.f2204n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectM2501d = AbstractC0684z.m2501d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectM2501d.left;
                rect.right -= rectM2501d.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.f2183K : this.f2184L;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f2182J;
            if (colorStateList != null) {
                this.f2181I.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f2181I.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i13 + i14) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f2205o : this.f2207q;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(text);
            sb2.append(' ');
            sb2.append(charSequence);
            accessibilityNodeInfo.setText(sb2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int iMax;
        int width;
        int paddingLeft;
        int i15;
        int paddingTop;
        int height;
        super.onLayout(z11, i11, i12, i13, i14);
        int iMax2 = 0;
        if (this.f2191a != null) {
            Rect rect = this.f2190R;
            Drawable drawable = this.f2196f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectM2501d = AbstractC0684z.m2501d(this.f2191a);
            iMax = Math.max(0, rectM2501d.left - rect.left);
            iMax2 = Math.max(0, rectM2501d.right - rect.right);
        } else {
            iMax = 0;
        }
        if (AbstractC0685z0.m2506b(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f2173A + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f2173A) + iMax + iMax2;
        }
        int gravity = getGravity() & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
        if (gravity == 16) {
            int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i15 = this.f2174B;
            paddingTop = paddingTop2 - (i15 / 2);
        } else {
            if (gravity == 80) {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.f2174B;
                this.f2176D = paddingLeft;
                this.f2177E = paddingTop;
                this.f2179G = height;
                this.f2178F = width;
            }
            paddingTop = getPaddingTop();
            i15 = this.f2174B;
        }
        height = i15 + paddingTop;
        this.f2176D = paddingLeft;
        this.f2177E = paddingTop;
        this.f2179G = height;
        this.f2178F = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i11, int i12) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f2209s) {
            if (this.f2183K == null) {
                this.f2183K = m2076i(this.f2206p);
            }
            if (this.f2184L == null) {
                this.f2184L = m2076i(this.f2208r);
            }
        }
        Rect rect = this.f2190R;
        Drawable drawable = this.f2191a;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f2191a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f2191a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.f2175C = Math.max(this.f2209s ? Math.max(this.f2183K.getWidth(), this.f2184L.getWidth()) + (this.f2201k * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f2196f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f2196f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f2191a;
        if (drawable3 != null) {
            Rect rectM2501d = AbstractC0684z.m2501d(drawable3);
            iMax = Math.max(iMax, rectM2501d.left);
            iMax2 = Math.max(iMax2, rectM2501d.right);
        }
        int iMax3 = this.f2180H ? Math.max(this.f2202l, (this.f2175C * 2) + iMax + iMax2) : this.f2202l;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f2173A = iMax3;
        this.f2174B = iMax4;
        super.onMeasure(i11, i12);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f2205o : this.f2207q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            android.view.VelocityTracker r0 = r6.f2214x
            r0.addMovement(r7)
            int r0 = r7.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L9f
            r2 = 2
            if (r0 == r1) goto L8b
            if (r0 == r2) goto L16
            r3 = 3
            if (r0 == r3) goto L8b
            goto Lb9
        L16:
            int r0 = r6.f2210t
            if (r0 == r1) goto L57
            if (r0 == r2) goto L1e
            goto Lb9
        L1e:
            float r7 = r7.getX()
            int r0 = r6.getThumbScrollRange()
            float r2 = r6.f2212v
            float r2 = r7 - r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            if (r0 == 0) goto L32
            float r0 = (float) r0
            float r2 = r2 / r0
            goto L3d
        L32:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L39
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L3d
        L39:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
        L3d:
            boolean r0 = androidx.appcompat.widget.AbstractC0685z0.m2506b(r6)
            if (r0 == 0) goto L44
            float r2 = -r2
        L44:
            float r0 = r6.f2216z
            float r0 = r0 + r2
            float r0 = m2068f(r0, r4, r3)
            float r2 = r6.f2216z
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L56
            r6.f2212v = r7
            r6.setThumbPosition(r0)
        L56:
            return r1
        L57:
            float r0 = r7.getX()
            float r3 = r7.getY()
            float r4 = r6.f2212v
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f2211u
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L7d
            float r4 = r6.f2213w
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f2211u
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto Lb9
        L7d:
            r6.f2210t = r2
            android.view.ViewParent r7 = r6.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
            r6.f2212v = r0
            r6.f2213w = r3
            return r1
        L8b:
            int r0 = r6.f2210t
            if (r0 != r2) goto L96
            r6.m2084q(r7)
            super.onTouchEvent(r7)
            return r1
        L96:
            r0 = 0
            r6.f2210t = r0
            android.view.VelocityTracker r0 = r6.f2214x
            r0.clear()
            goto Lb9
        L9f:
            float r0 = r7.getX()
            float r2 = r7.getY()
            boolean r3 = r6.isEnabled()
            if (r3 == 0) goto Lb9
            boolean r3 = r6.m2075h(r0, r2)
            if (r3 == 0) goto Lb9
            r6.f2210t = r1
            r6.f2212v = r0
            r6.f2213w = r2
        Lb9:
            boolean r7 = super.onTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public final void m2083p() {
        if (this.f2189Q == null && this.f2188P.m2278b() && EmojiCompat.m9176i()) {
            EmojiCompat emojiCompatM9172c = EmojiCompat.m9172c();
            int iM9178e = emojiCompatM9172c.m9178e();
            if (iM9178e == 3 || iM9178e == 0) {
                C0623b c0623b = new C0623b(this);
                this.f2189Q = c0623b;
                emojiCompatM9172c.m9189t(c0623b);
            }
        }
    }

    /* renamed from: q */
    public final void m2084q(MotionEvent motionEvent) throws Resources.NotFoundException {
        this.f2210t = 0;
        boolean targetCheckedState = true;
        boolean z11 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z11) {
            this.f2214x.computeCurrentVelocity(1000);
            float xVelocity = this.f2214x.getXVelocity();
            if (Math.abs(xVelocity) <= this.f2215y) {
                targetCheckedState = getTargetCheckedState();
            } else if (!AbstractC0685z0.m2506b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        m2073e(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z11) {
        super.setAllCaps(z11);
        getEmojiTextViewHelper().m2280d(z11);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z11) throws Resources.NotFoundException {
        super.setChecked(z11);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            m2079l();
        } else {
            m2078k();
        }
        if (getWindowToken() != null && isLaidOut()) {
            m2069a(zIsChecked);
        } else {
            m2072d();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m7802t(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z11) {
        getEmojiTextViewHelper().m2281e(z11);
        setTextOnInternal(this.f2205o);
        setTextOffInternal(this.f2207q);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z11) {
        this.f2180H = z11;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m2277a(inputFilterArr));
    }

    public void setShowText(boolean z11) {
        if (this.f2209s != z11) {
            this.f2209s = z11;
            requestLayout();
            if (z11) {
                m2083p();
            }
        }
    }

    public void setSplitTrack(boolean z11) {
        this.f2204n = z11;
        invalidate();
    }

    public void setSwitchMinWidth(int i11) {
        this.f2202l = i11;
        requestLayout();
    }

    public void setSwitchPadding(int i11) {
        this.f2203m = i11;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f2181I.getTypeface() == null || this.f2181I.getTypeface().equals(typeface)) && (this.f2181I.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f2181I.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) throws Resources.NotFoundException {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        m2078k();
    }

    public void setTextOn(CharSequence charSequence) throws Resources.NotFoundException {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            m2079l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2191a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2191a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f11) {
        this.f2216z = f11;
        invalidate();
    }

    public void setThumbResource(int i11) {
        setThumbDrawable(AbstractC19008a.m60966b(getContext(), i11));
    }

    public void setThumbTextPadding(int i11) {
        this.f2201k = i11;
        requestLayout();
    }

    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        this.f2192b = colorStateList;
        this.f2194d = true;
        m2070b();
    }

    public void setThumbTintMode(@Nullable PorterDuff.Mode mode) {
        this.f2193c = mode;
        this.f2195e = true;
        m2070b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2196f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2196f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i11) {
        setTrackDrawable(AbstractC19008a.m60966b(getContext(), i11));
    }

    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        this.f2197g = colorStateList;
        this.f2199i = true;
        m2071c();
    }

    public void setTrackTintMode(@Nullable PorterDuff.Mode mode) {
        this.f2198h = mode;
        this.f2200j = true;
        m2071c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() throws Resources.NotFoundException {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2191a || drawable == this.f2196f;
    }

    public SwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        this.f2192b = null;
        this.f2193c = null;
        this.f2194d = false;
        this.f2195e = false;
        this.f2197g = null;
        this.f2198h = null;
        this.f2199i = false;
        this.f2200j = false;
        this.f2214x = VelocityTracker.obtain();
        this.f2180H = true;
        this.f2190R = new Rect();
        AbstractC0655k0.m2318a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f2181I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        C0663o0 c0663o0M2346v = C0663o0.m2346v(context, attributeSet, AbstractC18824j.f54712N2, i11, 0);
        ViewCompat.m7302y0(this, context, AbstractC18824j.f54712N2, attributeSet, c0663o0M2346v.m2364r(), i11, 0);
        Drawable drawableM2353g = c0663o0M2346v.m2353g(AbstractC18824j.f54727Q2);
        this.f2191a = drawableM2353g;
        if (drawableM2353g != null) {
            drawableM2353g.setCallback(this);
        }
        Drawable drawableM2353g2 = c0663o0M2346v.m2353g(AbstractC18824j.f54772Z2);
        this.f2196f = drawableM2353g2;
        if (drawableM2353g2 != null) {
            drawableM2353g2.setCallback(this);
        }
        setTextOnInternal(c0663o0M2346v.m2362p(AbstractC18824j.f54717O2));
        setTextOffInternal(c0663o0M2346v.m2362p(AbstractC18824j.f54722P2));
        this.f2209s = c0663o0M2346v.m2347a(AbstractC18824j.f54732R2, true);
        this.f2201k = c0663o0M2346v.m2352f(AbstractC18824j.f54757W2, 0);
        this.f2202l = c0663o0M2346v.m2352f(AbstractC18824j.f54742T2, 0);
        this.f2203m = c0663o0M2346v.m2352f(AbstractC18824j.f54747U2, 0);
        this.f2204n = c0663o0M2346v.m2347a(AbstractC18824j.f54737S2, false);
        ColorStateList colorStateListM2349c = c0663o0M2346v.m2349c(AbstractC18824j.f54762X2);
        if (colorStateListM2349c != null) {
            this.f2192b = colorStateListM2349c;
            this.f2194d = true;
        }
        PorterDuff.Mode modeM2502e = AbstractC0684z.m2502e(c0663o0M2346v.m2357k(AbstractC18824j.f54767Y2, -1), null);
        if (this.f2193c != modeM2502e) {
            this.f2193c = modeM2502e;
            this.f2195e = true;
        }
        if (this.f2194d || this.f2195e) {
            m2070b();
        }
        ColorStateList colorStateListM2349c2 = c0663o0M2346v.m2349c(AbstractC18824j.f54778a3);
        if (colorStateListM2349c2 != null) {
            this.f2197g = colorStateListM2349c2;
            this.f2199i = true;
        }
        PorterDuff.Mode modeM2502e2 = AbstractC0684z.m2502e(c0663o0M2346v.m2357k(AbstractC18824j.f54784b3, -1), null);
        if (this.f2198h != modeM2502e2) {
            this.f2198h = modeM2502e2;
            this.f2200j = true;
        }
        if (this.f2199i || this.f2200j) {
            m2071c();
        }
        int iM2360n = c0663o0M2346v.m2360n(AbstractC18824j.f54752V2, 0);
        if (iM2360n != 0) {
            m2080m(context, iM2360n);
        }
        C0668r c0668r = new C0668r(this);
        this.f2187O = c0668r;
        c0668r.m2387m(attributeSet, i11);
        c0663o0M2346v.m2367x();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f2211u = viewConfiguration.getScaledTouchSlop();
        this.f2215y = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().m2279c(attributeSet, i11);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
