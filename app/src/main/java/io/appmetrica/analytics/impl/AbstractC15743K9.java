package io.appmetrica.analytics.impl;

import android.content.pm.FeatureInfo;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.K9 */
/* loaded from: classes6.dex */
public abstract class AbstractC15743K9 {
    /* renamed from: a */
    public final C15767L9 m53944a(@NonNull FeatureInfo featureInfo) {
        if (featureInfo.name != null) {
            return mo53883b(featureInfo);
        }
        int i11 = featureInfo.reqGlEsVersion;
        if (i11 == 0) {
            return mo53883b(featureInfo);
        }
        return new C15767L9("openGlFeature", i11, (featureInfo.flags & 1) != 0);
    }

    /* renamed from: b */
    public abstract C15767L9 mo53883b(FeatureInfo featureInfo);
}
