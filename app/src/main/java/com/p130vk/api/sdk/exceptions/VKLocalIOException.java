package com.p130vk.api.sdk.exceptions;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u0000 \u00062\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, m57991d2 = {"Lcom/vk/api/sdk/exceptions/VKLocalIOException;", "Ljava/io/IOException;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "Companion", "a", "core_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class VKLocalIOException extends IOException {
    public static final long serialVersionUID = 3940183432046758205L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VKLocalIOException(@NotNull Throwable throwable) {
        super(throwable);
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }
}
