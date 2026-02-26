package com.aliexpress.aer.aernetwork.core.compatibility;

import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.C4603d;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.a */
/* loaded from: classes.dex */
public abstract class AbstractC4595a {
    /* renamed from: a */
    public static final ClientCompat m19235a(AERNetworkClient aERNetworkClient) {
        Intrinsics.checkNotNullParameter(aERNetworkClient, "<this>");
        return new ClientCompat(C4603d.f16735t.m19293p(), aERNetworkClient);
    }
}
