package io.appmetrica.analytics.networktasks.impl;

import io.appmetrica.analytics.networktasks.internal.NetworkTask;

/* renamed from: io.appmetrica.analytics.networktasks.impl.d */
/* loaded from: classes6.dex */
public final class C16810d {

    /* renamed from: a */
    public final NetworkTask f49069a;

    /* renamed from: b */
    public final String f49070b;

    public C16810d(NetworkTask networkTask) {
        this.f49069a = networkTask;
        this.f49070b = networkTask.description();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C16810d.class != obj.getClass()) {
            return false;
        }
        return this.f49070b.equals(((C16810d) obj).f49070b);
    }

    public final int hashCode() {
        return this.f49070b.hashCode();
    }
}
