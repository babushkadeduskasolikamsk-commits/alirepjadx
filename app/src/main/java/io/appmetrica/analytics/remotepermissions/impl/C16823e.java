package io.appmetrica.analytics.remotepermissions.impl;

import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import java.util.Set;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.remotepermissions.impl.e */
/* loaded from: classes6.dex */
public final class C16823e implements PermissionStrategy {

    /* renamed from: a */
    public Set f49171a = SetsKt.emptySet();

    /* renamed from: a */
    public final synchronized void m55690a(@NotNull Set<String> set) {
        this.f49171a = set;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy
    public final synchronized boolean forbidUsePermission(@NotNull String str) {
        return !this.f49171a.contains(str);
    }
}
