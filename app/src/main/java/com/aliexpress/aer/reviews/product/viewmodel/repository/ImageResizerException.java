package com.aliexpress.aer.reviews.product.viewmodel.repository;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/repository/ImageResizerException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
final class ImageResizerException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageResizerException(@NotNull Exception cause) {
        super(cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
    }
}
