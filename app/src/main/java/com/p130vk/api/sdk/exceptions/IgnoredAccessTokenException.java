package com.p130vk.api.sdk.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/vk/api/sdk/exceptions/IgnoredAccessTokenException;", "Lcom/vk/api/sdk/exceptions/VKApiExecutionException;", "method", "", "(Ljava/lang/String;)V", "core_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class IgnoredAccessTokenException extends VKApiExecutionException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IgnoredAccessTokenException(@NotNull String method) {
        super(-2, method, false, "Ignored Access Token", null, null, null, null, 0, 496, null);
        Intrinsics.checkNotNullParameter(method, "method");
    }
}
