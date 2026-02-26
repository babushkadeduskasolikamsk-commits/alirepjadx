package com.aliexpress.aer.reviews.fileUpload.filebroker;

import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/fileUpload/filebroker/UploadResultUserException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", UCCore.EVENT_EXCEPTION, "<init>", "(Ljava/lang/Exception;)V", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class UploadResultUserException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadResultUserException(@NotNull Exception exception) {
        super("UserNetworkConditionError", exception);
        Intrinsics.checkNotNullParameter(exception, "exception");
    }
}
