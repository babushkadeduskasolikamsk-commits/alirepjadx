package io.appmetrica.analytics.location.impl;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;

/* renamed from: io.appmetrica.analytics.location.impl.h */
/* loaded from: classes6.dex */
public final class C16778h implements Consumer {

    /* renamed from: a */
    public final C16783m f48963a;

    public C16778h(@NonNull C16783m c16783m) {
        this.f48963a = c16783m;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void consume(@Nullable Location location) {
        if (location != null) {
            this.f48963a.updateData(location);
        }
    }
}
