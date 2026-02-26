package com.p130vk.api.sdk.okhttp;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.vk.api.sdk.okhttp.a */
/* loaded from: classes3.dex */
public final class C13343a implements InterfaceC13345c {

    /* renamed from: a */
    public final AtomicInteger f39745a = new AtomicInteger(0);

    @Override // com.p130vk.api.sdk.okhttp.InterfaceC13345c
    public String getPrefix() {
        return String.valueOf(this.f39745a.getAndIncrement());
    }
}
