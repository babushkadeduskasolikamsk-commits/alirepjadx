package m10;

import android.R;
import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.internal.AbstractC10968z;
import k10.AbstractC17635c;
import k10.AbstractC17640h;

/* renamed from: m10.g */
/* loaded from: classes5.dex */
public abstract class AbstractC19022g {

    /* renamed from: a */
    public static final int[] f55421a = {R.attr.stateListAnimator};

    /* renamed from: a */
    public static void m61000a(View view) {
        view.setOutlineProvider(ViewOutlineProvider.BOUNDS);
    }

    /* renamed from: b */
    public static void m61001b(View view, float f11) throws Resources.NotFoundException {
        int integer = view.getResources().getInteger(AbstractC17640h.f51114a);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j11 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, AbstractC17635c.f50879k0, -AbstractC17635c.f50881l0}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j11));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(view, "elevation", f11).setDuration(j11));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }

    /* renamed from: c */
    public static void m61002c(View view, AttributeSet attributeSet, int i11, int i12) {
        Context context = view.getContext();
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context, attributeSet, f55421a, i11, i12, new int[0]);
        try {
            if (typedArrayM39242i.hasValue(0)) {
                view.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, typedArrayM39242i.getResourceId(0, 0)));
            }
            typedArrayM39242i.recycle();
        } catch (Throwable th2) {
            typedArrayM39242i.recycle();
            throw th2;
        }
    }
}
