package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC1710x;
import p353k3.AbstractC17652a;
import p353k3.AbstractC17653b;

/* renamed from: androidx.fragment.app.q */
/* loaded from: classes3.dex */
public abstract class AbstractC2078q {
    /* renamed from: a */
    public static int m10033a(Fragment fragment, boolean z11, boolean z12) {
        return z12 ? z11 ? fragment.m9508C2() : fragment.m9511D2() : z11 ? fragment.m9597k2() : fragment.m9606n2();
    }

    /* renamed from: b */
    public static a m10034b(Context context, Fragment fragment, boolean z11, boolean z12) throws Resources.NotFoundException {
        int iM9637y2 = fragment.m9637y2();
        int iM10033a = m10033a(fragment, z11, z12);
        fragment.m9639y4(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.f7234I;
        if (viewGroup != null && viewGroup.getTag(AbstractC17653b.f52416c) != null) {
            fragment.f7234I.setTag(AbstractC17653b.f52416c, null);
        }
        ViewGroup viewGroup2 = fragment.f7234I;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationMo9612p3 = fragment.mo9612p3(iM9637y2, z11, iM10033a);
        if (animationMo9612p3 != null) {
            return new a(animationMo9612p3);
        }
        Animator animatorM9615q3 = fragment.m9615q3(iM9637y2, z11, iM10033a);
        if (animatorM9615q3 != null) {
            return new a(animatorM9615q3);
        }
        if (iM10033a == 0 && iM9637y2 != 0) {
            iM10033a = m10036d(context, iM9637y2, z11);
        }
        if (iM10033a != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iM10033a));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iM10033a);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e11) {
                    throw e11;
                } catch (RuntimeException unused) {
                }
            } else {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM10033a);
                    if (animatorLoadAnimator != null) {
                        return new a(animatorLoadAnimator);
                    }
                } catch (RuntimeException e12) {
                    if (zEquals) {
                        throw e12;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iM10033a);
                    if (animationLoadAnimation2 != null) {
                        return new a(animationLoadAnimation2);
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public static int m10035c(Context context, int i11) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i11});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: d */
    public static int m10036d(Context context, int i11, boolean z11) {
        if (i11 == 4097) {
            return z11 ? AbstractC17652a.f52412e : AbstractC17652a.f52413f;
        }
        if (i11 == 8194) {
            return z11 ? AbstractC17652a.f52408a : AbstractC17652a.f52409b;
        }
        if (i11 == 8197) {
            return z11 ? m10035c(context, R.attr.activityCloseEnterAnimation) : m10035c(context, R.attr.activityCloseExitAnimation);
        }
        if (i11 == 4099) {
            return z11 ? AbstractC17652a.f52410c : AbstractC17652a.f52411d;
        }
        if (i11 != 4100) {
            return -1;
        }
        return z11 ? m10035c(context, R.attr.activityOpenEnterAnimation) : m10035c(context, R.attr.activityOpenExitAnimation);
    }

    /* renamed from: androidx.fragment.app.q$a */
    public static class a {

        /* renamed from: a */
        public final Animation f7559a;

        /* renamed from: b */
        public final AnimatorSet f7560b;

        public a(Animation animation) {
            this.f7559a = animation;
            this.f7560b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        public a(Animator animator) {
            this.f7559a = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.f7560b = animatorSet;
            animatorSet.play(animator);
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* renamed from: androidx.fragment.app.q$b */
    public static class b extends AnimationSet implements Runnable {

        /* renamed from: a */
        public final ViewGroup f7561a;

        /* renamed from: b */
        public final View f7562b;

        /* renamed from: c */
        public boolean f7563c;

        /* renamed from: d */
        public boolean f7564d;

        /* renamed from: e */
        public boolean f7565e;

        public b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f7565e = true;
            this.f7561a = viewGroup;
            this.f7562b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j11, Transformation transformation) {
            this.f7565e = true;
            if (this.f7563c) {
                return !this.f7564d;
            }
            if (!super.getTransformation(j11, transformation)) {
                this.f7563c = true;
                ViewTreeObserverOnPreDrawListenerC1710x.m7729a(this.f7561a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7563c || !this.f7565e) {
                this.f7561a.endViewTransition(this.f7562b);
                this.f7564d = true;
            } else {
                this.f7565e = false;
                this.f7561a.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j11, Transformation transformation, float f11) {
            this.f7565e = true;
            if (this.f7563c) {
                return !this.f7564d;
            }
            if (!super.getTransformation(j11, transformation, f11)) {
                this.f7563c = true;
                ViewTreeObserverOnPreDrawListenerC1710x.m7729a(this.f7561a, this);
            }
            return true;
        }
    }
}
