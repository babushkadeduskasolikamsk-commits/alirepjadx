package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;

/* renamed from: io.appmetrica.analytics.impl.Ck */
/* loaded from: classes6.dex */
public final class C15555Ck implements PermissionExtractor {

    /* renamed from: b */
    public static final String f45970b = "[SimplePermissionExtractor]";

    /* renamed from: a */
    public final PermissionStrategy f45971a;

    public C15555Ck(@NonNull PermissionStrategy permissionStrategy) {
        this.f45971a = permissionStrategy;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final PermissionStrategy m53716a() {
        return this.f45971a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor
    public final boolean hasPermission(@NonNull Context context, @NonNull String str) {
        if (this.f45971a.forbidUsePermission(str)) {
            return false;
        }
        return context.checkCallingOrSelfPermission(str) == 0;
    }
}
