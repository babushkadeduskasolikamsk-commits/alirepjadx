package com.aliexpress.aer.core.mixer.feature.storage;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mixer.feature.storage.g */
/* loaded from: classes4.dex */
public final class C5118g extends AbstractC5112a {

    /* renamed from: b */
    public final InterfaceC5115d f17875b;

    /* renamed from: c */
    public volatile Map f17876c;

    public C5118g(InterfaceC5115d delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f17875b = delegate;
    }

    @Override // com.aliexpress.aer.core.mixer.feature.storage.InterfaceC5115d
    /* renamed from: a */
    public void mo20939a(Map featureValues) {
        Intrinsics.checkNotNullParameter(featureValues, "featureValues");
        synchronized (this) {
            this.f17876c = featureValues;
            this.f17875b.mo20939a(featureValues);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.aliexpress.aer.core.mixer.feature.storage.InterfaceC5115d
    public Map get() {
        Map map;
        Map map2 = this.f17876c;
        if (map2 != null) {
            return map2;
        }
        synchronized (this) {
            map = this.f17876c;
            if (map == null) {
                map = this.f17875b.get();
                this.f17876c = map;
            }
        }
        return map;
    }
}
