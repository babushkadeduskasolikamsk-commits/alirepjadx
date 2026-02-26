package com.aliexpress.sky;

import kotlin.Metadata;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"com/aliexpress/sky/KillSkyFeatureHelper$RemovedSkyApiCalledException", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "<init>", "()V", "SkyAuth_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class KillSkyFeatureHelper$RemovedSkyApiCalledException extends IllegalStateException {
    public KillSkyFeatureHelper$RemovedSkyApiCalledException() {
        super("Calling API that should not be called, because we replace it");
    }
}
