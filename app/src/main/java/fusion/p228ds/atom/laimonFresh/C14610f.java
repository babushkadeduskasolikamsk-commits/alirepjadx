package fusion.p228ds.atom.laimonFresh;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fusion.ds.atom.laimonFresh.f */
/* loaded from: classes4.dex */
public final class C14610f extends AppCompatTextView {

    /* renamed from: h */
    public AnimatorSet f43163h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14610f(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: q */
    public final void m51353q(boolean z11, String str) {
        AnimatorSet animatorSet = this.f43163h;
        if (animatorSet != null) {
            Intrinsics.checkNotNull(animatorSet);
            if (animatorSet.isRunning()) {
                AnimatorSet animatorSet2 = this.f43163h;
                Intrinsics.checkNotNull(animatorSet2);
                animatorSet2.cancel();
            }
        }
        float f11 = ((str == null || str.length() == 0) && !z11) ? 0.0f : (-getHeight()) / 2;
        float f12 = 0.85f;
        float f13 = ((str == null || str.length() == 0) && !z11) ? 1.0f : 0.85f;
        if ((str == null || str.length() == 0) && !z11) {
            f12 = 1.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", f11);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleX", f13);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "scaleY", f12);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat2.setDuration(100L);
        objectAnimatorOfFloat3.setDuration(100L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet3.start();
        this.f43163h = animatorSet3;
    }
}
