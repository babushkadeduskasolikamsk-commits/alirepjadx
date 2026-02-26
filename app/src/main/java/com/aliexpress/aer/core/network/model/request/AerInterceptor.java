package com.aliexpress.aer.core.network.model.request;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/AerInterceptor;", "Lokhttp3/u;", "<init>", "()V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public abstract class AerInterceptor implements InterfaceC19766u {
    public boolean equals(@Nullable Object other) {
        return Intrinsics.areEqual(getClass().getName(), other != null ? other.getClass().getName() : "null");
    }

    public int hashCode() {
        return getClass().getName().hashCode();
    }

    @Override // okhttp3.InterfaceC19766u
    @NotNull
    public abstract /* synthetic */ C19687a0 intercept(@NotNull InterfaceC19766u.a aVar) throws IOException;
}
