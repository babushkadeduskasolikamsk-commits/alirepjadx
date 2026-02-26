package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.content.pm.FeatureInfo;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.I9 */
/* loaded from: classes6.dex */
public final class C15694I9 extends AbstractC15743K9 {
    @Override // io.appmetrica.analytics.impl.AbstractC15743K9
    @TargetApi(24)
    /* renamed from: b */
    public final C15767L9 mo53883b(@NonNull FeatureInfo featureInfo) {
        return new C15767L9(featureInfo.name, featureInfo.version, (featureInfo.flags & 1) != 0);
    }
}
