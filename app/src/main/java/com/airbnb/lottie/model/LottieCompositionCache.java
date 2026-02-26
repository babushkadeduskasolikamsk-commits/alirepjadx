package com.airbnb.lottie.model;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.C1401o;
import com.airbnb.lottie.C3983i;

@RestrictTo
/* loaded from: classes3.dex */
public class LottieCompositionCache {
    private static final LottieCompositionCache INSTANCE = new LottieCompositionCache();
    private final C1401o cache = new C1401o(20);

    @VisibleForTesting
    public LottieCompositionCache() {
    }

    public static LottieCompositionCache getInstance() {
        return INSTANCE;
    }

    public void clear() {
        this.cache.evictAll();
    }

    @Nullable
    public C3983i get(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return (C3983i) this.cache.get(str);
    }

    public void put(@Nullable String str, C3983i c3983i) {
        if (str == null) {
            return;
        }
        this.cache.put(str, c3983i);
    }

    public void resize(int i11) {
        this.cache.resize(i11);
    }
}
