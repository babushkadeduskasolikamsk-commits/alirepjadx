package com.aliexpress.aer.reviews.product.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl", m58029f = "MediaUploadUseCaseImpl.kt", m58030i = {0}, m58031l = {41, 43}, m58032m = "uploadPhotosAsync", m58033n = {"jobs"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class MediaUploadUseCaseImpl$uploadPhotosAsync$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MediaUploadUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaUploadUseCaseImpl$uploadPhotosAsync$1(MediaUploadUseCaseImpl mediaUploadUseCaseImpl, Continuation<? super MediaUploadUseCaseImpl$uploadPhotosAsync$1> continuation) {
        super(continuation);
        this.this$0 = mediaUploadUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo27887a(null, this);
    }
}
