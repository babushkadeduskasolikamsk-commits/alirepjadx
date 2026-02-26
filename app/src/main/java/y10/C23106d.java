package y10;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.util.AbstractC1614i;
import com.google.android.material.floatingactionbutton.AbstractC10927a;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import e20.AbstractC14121b;
import f20.InterfaceC14406b;
import java.util.ArrayList;
import k10.AbstractC17636d;

/* renamed from: y10.d */
/* loaded from: classes5.dex */
public class C23106d extends AbstractC10927a {

    /* renamed from: O */
    public StateListAnimator f68522O;

    /* renamed from: y10.d$a */
    public static class a extends MaterialShapeDrawable {
        public a(C11020a c11020a) {
            super(c11020a);
        }

        @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    public C23106d(FloatingActionButton floatingActionButton, InterfaceC14406b interfaceC14406b) {
        super(floatingActionButton, interfaceC14406b);
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC10927a
    /* renamed from: C */
    public void mo38874C() {
        m38905f0();
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC10927a
    /* renamed from: E */
    public void mo38876E(int[] iArr) {
        if (Build.VERSION.SDK_INT == 21) {
            if (!this.f33545w.isEnabled()) {
                this.f33545w.setElevation(0.0f);
                this.f33545w.setTranslationZ(0.0f);
                return;
            }
            this.f33545w.setElevation(this.f33530h);
            if (this.f33545w.isPressed()) {
                this.f33545w.setTranslationZ(this.f33532j);
            } else if (this.f33545w.isFocused() || this.f33545w.isHovered()) {
                this.f33545w.setTranslationZ(this.f33531i);
            } else {
                this.f33545w.setTranslationZ(0.0f);
            }
        }
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC10927a
    /* renamed from: F */
    public void mo38877F(float f11, float f12, float f13) {
        if (Build.VERSION.SDK_INT == 21) {
            this.f33545w.refreshDrawableState();
        } else if (this.f33545w.getStateListAnimator() == this.f68522O) {
            StateListAnimator stateListAnimatorM73098j0 = m73098j0(f11, f12, f13);
            this.f68522O = stateListAnimatorM73098j0;
            this.f33545w.setStateListAnimator(stateListAnimatorM73098j0);
        }
        if (mo38897Z()) {
            m38905f0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC10927a
    /* renamed from: K */
    public boolean mo38882K() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC10927a
    /* renamed from: V */
    public void mo38893V(ColorStateList colorStateList) {
        Drawable drawable = this.f33525c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(AbstractC14121b.m49897e(colorStateList));
        } else {
            super.mo38893V(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC10927a
    /* renamed from: Z */
    public boolean mo38897Z() {
        return this.f33546x.mo38865c() || !m38899b0();
    }

    /* renamed from: i0 */
    public C23105c m73097i0(int i11, ColorStateList colorStateList) {
        Context context = this.f33545w.getContext();
        C23105c c23105c = new C23105c((C11020a) AbstractC1614i.m7168g(this.f33523a));
        c23105c.m73095e(ContextCompat.m6900d(context, AbstractC17636d.f50910f), ContextCompat.m6900d(context, AbstractC17636d.f50909e), ContextCompat.m6900d(context, AbstractC17636d.f50907c), ContextCompat.m6900d(context, AbstractC17636d.f50908d));
        c23105c.m73094d(i11);
        c23105c.m73093c(colorStateList);
        return c23105c;
    }

    /* renamed from: j0 */
    public final StateListAnimator m73098j0(float f11, float f12, float f13) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(AbstractC10927a.f33514I, m73099k0(f11, f13));
        stateListAnimator.addState(AbstractC10927a.f33515J, m73099k0(f11, f12));
        stateListAnimator.addState(AbstractC10927a.f33516K, m73099k0(f11, f12));
        stateListAnimator.addState(AbstractC10927a.f33517L, m73099k0(f11, f12));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f33545w, "elevation", f11).setDuration(0L));
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 22 && i11 <= 24) {
            FloatingActionButton floatingActionButton = this.f33545w;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.f33545w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(AbstractC10927a.f33509D);
        stateListAnimator.addState(AbstractC10927a.f33518M, animatorSet);
        stateListAnimator.addState(AbstractC10927a.f33519N, m73099k0(0.0f, 0.0f));
        return stateListAnimator;
    }

    /* renamed from: k0 */
    public final Animator m73099k0(float f11, float f12) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f33545w, "elevation", f11).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f33545w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f12).setDuration(100L));
        animatorSet.setInterpolator(AbstractC10927a.f33509D);
        return animatorSet;
    }

    /* renamed from: l0 */
    public MaterialShapeDrawable m73100l0() {
        return new a((C11020a) AbstractC1614i.m7168g(this.f33523a));
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC10927a
    /* renamed from: m */
    public float mo38914m() {
        return this.f33545w.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC10927a
    /* renamed from: r */
    public void mo38919r(Rect rect) {
        if (this.f33546x.mo38865c()) {
            super.mo38919r(rect);
        } else if (m38899b0()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.f33533k - this.f33545w.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC10927a
    /* renamed from: x */
    public void mo38925x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i11) {
        Drawable layerDrawable;
        MaterialShapeDrawable materialShapeDrawableM73100l0 = m73100l0();
        this.f33524b = materialShapeDrawableM73100l0;
        materialShapeDrawableM73100l0.setTintList(colorStateList);
        if (mode != null) {
            this.f33524b.setTintMode(mode);
        }
        this.f33524b.m39485v(this.f33545w.getContext());
        if (i11 > 0) {
            this.f33526d = m73097i0(i11, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) AbstractC1614i.m7168g(this.f33526d), (Drawable) AbstractC1614i.m7168g(this.f33524b)});
        } else {
            this.f33526d = null;
            layerDrawable = this.f33524b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(AbstractC14121b.m49897e(colorStateList2), layerDrawable, null);
        this.f33525c = rippleDrawable;
        this.f33527e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC10927a
    /* renamed from: A */
    public void mo38872A() {
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC10927a
    /* renamed from: d0 */
    public void mo38901d0() {
    }
}
