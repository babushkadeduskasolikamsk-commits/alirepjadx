package io.appmetrica.analytics.impl;

import android.app.usage.UsageStatsManager;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;

/* renamed from: io.appmetrica.analytics.impl.I2 */
/* loaded from: classes6.dex */
public final class C15687I2 implements FunctionWithThrowable {

    /* renamed from: a */
    public final /* synthetic */ C16320i2 f46229a;

    public C15687I2(C16320i2 c16320i2) {
        this.f46229a = c16320i2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
    public final Object apply(Object obj) {
        C16320i2 c16320i2 = this.f46229a;
        int appStandbyBucket = ((UsageStatsManager) obj).getAppStandbyBucket();
        c16320i2.getClass();
        if (!AndroidUtils.isApiAchieved(28)) {
            return null;
        }
        if (AndroidUtils.isApiAchieved(30) && appStandbyBucket == 45) {
            return EnumC15784M2.RESTRICTED;
        }
        if (appStandbyBucket == 10) {
            return EnumC15784M2.ACTIVE;
        }
        if (appStandbyBucket == 20) {
            return EnumC15784M2.WORKING_SET;
        }
        if (appStandbyBucket == 30) {
            return EnumC15784M2.FREQUENT;
        }
        if (appStandbyBucket != 40) {
            return null;
        }
        return EnumC15784M2.RARE;
    }
}
