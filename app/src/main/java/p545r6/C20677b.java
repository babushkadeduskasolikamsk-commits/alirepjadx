package p545r6;

import android.content.Context;
import com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode;
import p669v6.AbstractC22418k;

/* renamed from: r6.b */
/* loaded from: classes3.dex */
public class C20677b implements InterfaceC20676a {
    @Override // p545r6.InterfaceC20676a
    /* renamed from: a */
    public ReducedMotionMode mo66165a(Context context) {
        return (context == null || AbstractC22418k.m71525f(context) != 0.0f) ? ReducedMotionMode.STANDARD_MOTION : ReducedMotionMode.REDUCED_MOTION;
    }
}
