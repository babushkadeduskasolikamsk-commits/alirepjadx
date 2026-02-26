package com.p130vk.api.sdk.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m57991d2 = {"Lcom/vk/api/sdk/exceptions/VKAuthException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "webViewError", "", "authError", "", "(ILjava/lang/String;)V", "getAuthError", "()Ljava/lang/String;", "isCanceled", "", "()Z", "getWebViewError", "()I", "core_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class VKAuthException extends Exception {

    @Nullable
    private final String authError;
    private final int webViewError;

    public VKAuthException() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    public final String getAuthError() {
        return this.authError;
    }

    public final int getWebViewError() {
        return this.webViewError;
    }

    public final boolean isCanceled() {
        if (this.webViewError != 0) {
            return false;
        }
        String str = this.authError;
        return str == null || str.length() == 0;
    }

    public /* synthetic */ VKAuthException(int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11, (i12 & 2) != 0 ? null : str);
    }

    public VKAuthException(int i11, @Nullable String str) {
        super("Auth canceled");
        this.webViewError = i11;
        this.authError = str;
    }
}
