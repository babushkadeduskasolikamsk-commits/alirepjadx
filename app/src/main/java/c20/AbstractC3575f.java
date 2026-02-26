package c20;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinVersion;
import l10.AbstractC18834a;
import p257h4.AbstractC15033b;

/* renamed from: c20.f */
/* loaded from: classes5.dex */
public abstract class AbstractC3575f extends Drawable implements Animatable {

    /* renamed from: o */
    public static final Property f12286o = new c(Float.class, "growFraction");

    /* renamed from: a */
    public final Context f12287a;

    /* renamed from: b */
    public final AbstractC3571b f12288b;

    /* renamed from: d */
    public ValueAnimator f12290d;

    /* renamed from: e */
    public ValueAnimator f12291e;

    /* renamed from: f */
    public boolean f12292f;

    /* renamed from: g */
    public boolean f12293g;

    /* renamed from: h */
    public float f12294h;

    /* renamed from: i */
    public List f12295i;

    /* renamed from: j */
    public AbstractC15033b f12296j;

    /* renamed from: k */
    public boolean f12297k;

    /* renamed from: l */
    public float f12298l;

    /* renamed from: n */
    public int f12300n;

    /* renamed from: m */
    public final Paint f12299m = new Paint();

    /* renamed from: c */
    public C3570a f12289c = new C3570a();

    /* renamed from: c20.f$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            AbstractC3575f.this.m15590f();
        }
    }

    /* renamed from: c20.f$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            AbstractC3575f.super.setVisible(false, false);
            AbstractC3575f.this.m15589e();
        }
    }

    /* renamed from: c20.f$c */
    public class c extends Property {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(AbstractC3575f abstractC3575f) {
            return Float.valueOf(abstractC3575f.getGrowFraction());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(AbstractC3575f abstractC3575f, Float f11) {
            abstractC3575f.setGrowFraction(f11.floatValue());
        }
    }

    public AbstractC3575f(Context context, AbstractC3571b abstractC3571b) {
        this.f12287a = context;
        this.f12288b = abstractC3571b;
        setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
    }

    /* renamed from: d */
    public final void m15588d(ValueAnimator... valueAnimatorArr) {
        boolean z11 = this.f12297k;
        this.f12297k = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.cancel();
        }
        this.f12297k = z11;
    }

    /* renamed from: e */
    public final void m15589e() {
        AbstractC15033b abstractC15033b = this.f12296j;
        if (abstractC15033b != null) {
            abstractC15033b.mo38465b(this);
        }
        List list = this.f12295i;
        if (list == null || this.f12297k) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AbstractC15033b) it.next()).mo38465b(this);
        }
    }

    /* renamed from: f */
    public final void m15590f() {
        AbstractC15033b abstractC15033b = this.f12296j;
        if (abstractC15033b != null) {
            abstractC15033b.mo38466c(this);
        }
        List list = this.f12295i;
        if (list == null || this.f12297k) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AbstractC15033b) it.next()).mo38466c(this);
        }
    }

    /* renamed from: g */
    public final void m15591g(ValueAnimator... valueAnimatorArr) {
        boolean z11 = this.f12297k;
        this.f12297k = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f12297k = z11;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f12300n;
    }

    public float getGrowFraction() {
        if (this.f12288b.m15535b() || this.f12288b.m15534a()) {
            return (this.f12293g || this.f12292f) ? this.f12294h : this.f12298l;
        }
        return 1.0f;
    }

    @NonNull
    public ValueAnimator getHideAnimator() {
        return this.f12291e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public boolean mo15574h() {
        return mo15578o(false, false, false);
    }

    /* renamed from: i */
    public boolean mo15575i() {
        ValueAnimator valueAnimator = this.f12291e;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f12293g;
    }

    public boolean isRunning() {
        return mo15576j() || mo15575i();
    }

    /* renamed from: j */
    public boolean mo15576j() {
        ValueAnimator valueAnimator = this.f12290d;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f12292f;
    }

    /* renamed from: k */
    public final void m15592k() {
        if (this.f12290d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<AbstractC3575f, Float>) f12286o, 0.0f, 1.0f);
            this.f12290d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f12290d.setInterpolator(AbstractC18834a.f54914b);
            m15594n(this.f12290d);
        }
        if (this.f12291e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<AbstractC3575f, Float>) f12286o, 1.0f, 0.0f);
            this.f12291e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f12291e.setInterpolator(AbstractC18834a.f54914b);
            m15593m(this.f12291e);
        }
    }

    /* renamed from: l */
    public void mo15577l(AbstractC15033b abstractC15033b) {
        if (this.f12295i == null) {
            this.f12295i = new ArrayList();
        }
        if (this.f12295i.contains(abstractC15033b)) {
            return;
        }
        this.f12295i.add(abstractC15033b);
    }

    /* renamed from: m */
    public final void m15593m(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f12291e;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.f12291e = valueAnimator;
        valueAnimator.addListener(new b());
    }

    /* renamed from: n */
    public final void m15594n(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f12290d;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.f12290d = valueAnimator;
        valueAnimator.addListener(new a());
    }

    /* renamed from: o */
    public boolean mo15578o(boolean z11, boolean z12, boolean z13) {
        return mo15579p(z11, z12, z13 && this.f12289c.m15533a(this.f12287a.getContentResolver()) > 0.0f);
    }

    /* renamed from: p */
    public boolean mo15579p(boolean z11, boolean z12, boolean z13) {
        m15592k();
        if (!isVisible() && !z11) {
            return false;
        }
        ValueAnimator valueAnimator = z11 ? this.f12290d : this.f12291e;
        ValueAnimator valueAnimator2 = z11 ? this.f12291e : this.f12290d;
        if (!z13) {
            if (valueAnimator2.isRunning()) {
                m15588d(valueAnimator2);
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                m15591g(valueAnimator);
            }
            return super.setVisible(z11, false);
        }
        if (z13 && valueAnimator.isRunning()) {
            return false;
        }
        boolean z14 = !z11 || super.setVisible(z11, false);
        if (!(z11 ? this.f12288b.m15535b() : this.f12288b.m15534a())) {
            m15591g(valueAnimator);
            return z14;
        }
        if (z12 || !valueAnimator.isPaused()) {
            valueAnimator.start();
            return z14;
        }
        valueAnimator.resume();
        return z14;
    }

    /* renamed from: q */
    public boolean mo15580q(AbstractC15033b abstractC15033b) {
        List list = this.f12295i;
        if (list == null || !list.contains(abstractC15033b)) {
            return false;
        }
        this.f12295i.remove(abstractC15033b);
        if (!this.f12295i.isEmpty()) {
            return true;
        }
        this.f12295i = null;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f12300n = i11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f12299m.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setGrowFraction(@FloatRange float f11) {
        if (this.f12298l != f11) {
            this.f12298l = f11;
            invalidateSelf();
        }
    }

    public void setInternalAnimationCallback(@NonNull AbstractC15033b abstractC15033b) {
        this.f12296j = abstractC15033b;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        return mo15578o(z11, z12, true);
    }

    public void start() {
        mo15579p(true, true, false);
    }

    public void stop() {
        mo15579p(false, true, false);
    }
}
