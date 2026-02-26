package com.aliexpress.aer.core.network.pojo;

import androidx.annotation.VisibleForTesting;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/Response;", "T", "", IWaStat.KEY_VERIFY_RESULT, "Lcom/aliexpress/aer/core/network/pojo/Result;", "raw", "Lcom/aliexpress/aer/core/network/pojo/Raw;", "<init>", "(Lcom/aliexpress/aer/core/network/pojo/Result;Lcom/aliexpress/aer/core/network/pojo/Raw;)V", "getResult", "()Lcom/aliexpress/aer/core/network/pojo/Result;", "getRaw", "()Lcom/aliexpress/aer/core/network/pojo/Raw;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final /* data */ class Response<T> {

    @NotNull
    private final Raw raw;

    @NotNull
    private final Result<T> result;

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting
    public Response(@NotNull Result<? extends T> result, @NotNull Raw raw) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(raw, "raw");
        this.result = result;
        this.raw = raw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Response copy$default(Response response, Result result, Raw raw, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            result = response.result;
        }
        if ((i11 & 2) != 0) {
            raw = response.raw;
        }
        return response.copy(result, raw);
    }

    @NotNull
    public final Result<T> component1() {
        return this.result;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Raw getRaw() {
        return this.raw;
    }

    @NotNull
    public final Response<T> copy(@NotNull Result<? extends T> result, @NotNull Raw raw) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(raw, "raw");
        return new Response<>(result, raw);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Response)) {
            return false;
        }
        Response response = (Response) other;
        return Intrinsics.areEqual(this.result, response.result) && Intrinsics.areEqual(this.raw, response.raw);
    }

    @NotNull
    public final Raw getRaw() {
        return this.raw;
    }

    @NotNull
    public final Result<T> getResult() {
        return this.result;
    }

    public int hashCode() {
        return (this.result.hashCode() * 31) + this.raw.hashCode();
    }

    @NotNull
    public String toString() {
        return "Response(result=" + this.result + ", raw=" + this.raw + ")";
    }
}
