package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.t1 */
/* loaded from: classes6.dex */
public interface InterfaceC16594t1 {
    /* renamed from: a */
    /* synthetic */ void mo53761a(Intent intent);

    /* renamed from: a */
    /* synthetic */ void mo53762a(Intent intent, int i11);

    /* renamed from: a */
    /* synthetic */ void mo53763a(Intent intent, int i11, int i12);

    /* renamed from: a */
    void mo53764a(@NonNull InterfaceC16569s1 interfaceC16569s1);

    /* renamed from: b */
    /* synthetic */ void mo53765b(Intent intent);

    /* renamed from: c */
    /* synthetic */ void mo53766c(Intent intent);

    /* synthetic */ void onConfigurationChanged(Configuration configuration);

    /* synthetic */ void onCreate();

    /* synthetic */ void onDestroy();

    void pauseUserSession(@NonNull Bundle bundle);

    void reportData(int i11, Bundle bundle);

    void resumeUserSession(@NonNull Bundle bundle);
}
