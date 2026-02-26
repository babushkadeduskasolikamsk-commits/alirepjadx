package l10;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* renamed from: l10.h */
/* loaded from: classes5.dex */
public class C18841h {

    /* renamed from: a */
    public long f54926a;

    /* renamed from: b */
    public long f54927b;

    /* renamed from: c */
    public TimeInterpolator f54928c;

    /* renamed from: d */
    public int f54929d;

    /* renamed from: e */
    public int f54930e;

    public C18841h(long j11, long j12) {
        this.f54928c = null;
        this.f54929d = 0;
        this.f54930e = 1;
        this.f54926a = j11;
        this.f54927b = j12;
    }

    /* renamed from: b */
    public static C18841h m60556b(ValueAnimator valueAnimator) {
        C18841h c18841h = new C18841h(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m60557f(valueAnimator));
        c18841h.f54929d = valueAnimator.getRepeatCount();
        c18841h.f54930e = valueAnimator.getRepeatMode();
        return c18841h;
    }

    /* renamed from: f */
    public static TimeInterpolator m60557f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) ? AbstractC18834a.f54914b : interpolator instanceof AccelerateInterpolator ? AbstractC18834a.f54915c : interpolator instanceof DecelerateInterpolator ? AbstractC18834a.f54916d : interpolator;
    }

    /* renamed from: a */
    public void m60558a(Animator animator) {
        animator.setStartDelay(m60559c());
        animator.setDuration(m60560d());
        animator.setInterpolator(m60561e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m60562g());
            valueAnimator.setRepeatMode(m60563h());
        }
    }

    /* renamed from: c */
    public long m60559c() {
        return this.f54926a;
    }

    /* renamed from: d */
    public long m60560d() {
        return this.f54927b;
    }

    /* renamed from: e */
    public TimeInterpolator m60561e() {
        TimeInterpolator timeInterpolator = this.f54928c;
        return timeInterpolator != null ? timeInterpolator : AbstractC18834a.f54914b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18841h)) {
            return false;
        }
        C18841h c18841h = (C18841h) obj;
        if (m60559c() == c18841h.m60559c() && m60560d() == c18841h.m60560d() && m60562g() == c18841h.m60562g() && m60563h() == c18841h.m60563h()) {
            return m60561e().getClass().equals(c18841h.m60561e().getClass());
        }
        return false;
    }

    /* renamed from: g */
    public int m60562g() {
        return this.f54929d;
    }

    /* renamed from: h */
    public int m60563h() {
        return this.f54930e;
    }

    public int hashCode() {
        return (((((((((int) (m60559c() ^ (m60559c() >>> 32))) * 31) + ((int) (m60560d() ^ (m60560d() >>> 32)))) * 31) + m60561e().getClass().hashCode()) * 31) + m60562g()) * 31) + m60563h();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m60559c() + " duration: " + m60560d() + " interpolator: " + m60561e().getClass() + " repeatCount: " + m60562g() + " repeatMode: " + m60563h() + "}\n";
    }

    public C18841h(long j11, long j12, TimeInterpolator timeInterpolator) {
        this.f54929d = 0;
        this.f54930e = 1;
        this.f54926a = j11;
        this.f54927b = j12;
        this.f54928c = timeInterpolator;
    }
}
