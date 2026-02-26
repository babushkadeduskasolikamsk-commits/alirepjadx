package com.p130vk.api.sdk.chain;

import com.p130vk.api.sdk.VKApiManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.chain.g */
/* loaded from: classes5.dex */
public abstract class AbstractC13313g extends AbstractC13308b {

    /* renamed from: b */
    public final int f39665b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC13313g(VKApiManager manager, int i11) {
        super(manager);
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.f39665b = i11;
        if (i11 < 0) {
            throw new IllegalArgumentException("retryLimit must be >= 0");
        }
    }

    /* renamed from: e */
    public final int m47537e() {
        return this.f39665b;
    }
}
