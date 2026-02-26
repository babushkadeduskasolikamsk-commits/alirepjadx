package io.appmetrica.analytics.impl;

import android.content.ComponentName;
import android.content.Context;
import io.appmetrica.analytics.internal.PreloadInfoContentProvider;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.O3 */
/* loaded from: classes6.dex */
public final class C15833O3 implements InterfaceC15491A6 {
    @Override // io.appmetrica.analytics.impl.InterfaceC15491A6
    /* renamed from: a */
    public final void mo53630a(@NotNull Context context) throws InterruptedException {
        CountDownLatch countDownLatch = AbstractC15640G5.f46140a;
        if (countDownLatch != null) {
            countDownLatch.await(1L, TimeUnit.SECONDS);
            try {
                context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) PreloadInfoContentProvider.class), 2, 1);
                PreloadInfoContentProvider preloadInfoContentProvider = AbstractC15640G5.f46141b;
                if (preloadInfoContentProvider != null) {
                    preloadInfoContentProvider.disable();
                }
            } catch (Throwable unused) {
            }
            AbstractC15640G5.f46140a = null;
        }
    }
}
