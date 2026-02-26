package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.LocationListener;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.location.impl.y */
/* loaded from: classes6.dex */
public final class C16795y implements LastKnownLocationExtractorProvider {

    /* renamed from: a */
    public final String f49007a;

    /* renamed from: b */
    public final InterfaceC16791u f49008b;

    /* renamed from: c */
    public final String f49009c;

    public C16795y(@NotNull String str, @NotNull InterfaceC16791u interfaceC16791u, @NotNull String str2) {
        this.f49007a = str;
        this.f49008b = interfaceC16791u;
        this.f49009c = str2;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16794x getExtractor(@NotNull Context context, @NotNull PermissionExtractor permissionExtractor, @NotNull IHandlerExecutor iHandlerExecutor, @NotNull LocationListener locationListener) {
        return new C16794x(context, this.f49008b.mo55643a(permissionExtractor), locationListener, this.f49007a);
    }

    @Override // io.appmetrica.analytics.locationapi.internal.Identifiable
    @NotNull
    public final String getIdentifier() {
        return this.f49009c;
    }
}
