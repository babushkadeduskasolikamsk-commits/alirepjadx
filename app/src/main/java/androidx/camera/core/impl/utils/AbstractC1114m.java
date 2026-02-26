package androidx.camera.core.impl.utils;

import androidx.camera.core.resolutionselector.ResolutionSelector;

/* renamed from: androidx.camera.core.impl.utils.m */
/* loaded from: classes3.dex */
public abstract class AbstractC1114m {
    /* renamed from: a */
    public static ResolutionSelector m4398a(ResolutionSelector resolutionSelector, ResolutionSelector resolutionSelector2) {
        if (resolutionSelector2 == null) {
            return resolutionSelector;
        }
        if (resolutionSelector == null) {
            return resolutionSelector2;
        }
        ResolutionSelector.C1180a c1180aM4696b = ResolutionSelector.C1180a.m4696b(resolutionSelector);
        if (resolutionSelector2.m4693b() != null) {
            c1180aM4696b.m4699d(resolutionSelector2.m4693b());
        }
        if (resolutionSelector2.m4695d() != null) {
            c1180aM4696b.m4701f(resolutionSelector2.m4695d());
        }
        if (resolutionSelector2.m4694c() != null) {
            c1180aM4696b.m4700e(resolutionSelector2.m4694c());
        }
        if (resolutionSelector2.m4692a() != 0) {
            c1180aM4696b.m4698c(resolutionSelector2.m4692a());
        }
        return c1180aM4696b.m4697a();
    }
}
