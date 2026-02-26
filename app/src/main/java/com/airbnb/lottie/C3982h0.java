package com.airbnb.lottie;

import android.os.Build;
import java.util.HashSet;
import p669v6.AbstractC22411d;

/* renamed from: com.airbnb.lottie.h0 */
/* loaded from: classes3.dex */
public class C3982h0 {

    /* renamed from: a */
    public final HashSet f13442a = new HashSet();

    /* renamed from: a */
    public boolean m16682a(LottieFeatureFlag lottieFeatureFlag, boolean z11) {
        if (!z11) {
            return this.f13442a.remove(lottieFeatureFlag);
        }
        if (Build.VERSION.SDK_INT >= lottieFeatureFlag.minRequiredSdkVersion) {
            return this.f13442a.add(lottieFeatureFlag);
        }
        AbstractC22411d.m71478c(String.format("%s is not supported pre SDK %d", lottieFeatureFlag.name(), Integer.valueOf(lottieFeatureFlag.minRequiredSdkVersion)));
        return false;
    }

    /* renamed from: b */
    public boolean m16683b(LottieFeatureFlag lottieFeatureFlag) {
        return this.f13442a.contains(lottieFeatureFlag);
    }
}
