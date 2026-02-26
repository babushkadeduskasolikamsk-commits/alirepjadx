package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.ai */
/* loaded from: classes6.dex */
public final class C16135ai implements InterfaceC15513B3 {

    /* renamed from: a */
    @NonNull
    public final Object f47327a;

    /* renamed from: b */
    @NonNull
    public final InterfaceC15513B3 f47328b;

    public C16135ai(@NonNull Object obj, @NonNull InterfaceC15513B3 interfaceC15513B3) {
        this.f47327a = obj;
        this.f47328b = interfaceC15513B3;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15513B3
    public final int getBytesTruncated() {
        return this.f47328b.getBytesTruncated();
    }

    @NonNull
    public final String toString() {
        return "Result{result=" + this.f47327a + ", metaInfo=" + this.f47328b + '}';
    }
}
