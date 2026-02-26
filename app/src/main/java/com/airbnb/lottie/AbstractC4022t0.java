package com.airbnb.lottie;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.airbnb.lottie.t0 */
/* loaded from: classes3.dex */
public abstract class AbstractC4022t0 {

    /* renamed from: b */
    public final LottieAnimationView f13618b;

    /* renamed from: a */
    public final Map f13617a = new HashMap();

    /* renamed from: d */
    public boolean f13620d = true;

    /* renamed from: c */
    public final LottieDrawable f13619c = null;

    public AbstractC4022t0(LottieAnimationView lottieAnimationView) {
        this.f13618b = lottieAnimationView;
    }

    /* renamed from: a */
    public String m16814a(String str) {
        return str;
    }

    /* renamed from: b */
    public abstract String mo16815b(String str, String str2);

    /* renamed from: c */
    public final String m16816c(String str, String str2) {
        if (this.f13620d && this.f13617a.containsKey(str2)) {
            return (String) this.f13617a.get(str2);
        }
        String strMo16815b = mo16815b(str, str2);
        if (this.f13620d) {
            this.f13617a.put(str2, strMo16815b);
        }
        return strMo16815b;
    }
}
