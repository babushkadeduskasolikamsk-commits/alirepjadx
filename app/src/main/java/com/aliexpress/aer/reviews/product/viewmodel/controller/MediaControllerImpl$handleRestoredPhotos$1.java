package com.aliexpress.aer.reviews.product.viewmodel.controller;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.viewmodel.controller.MediaControllerImpl", m58029f = "MediaControllerImpl.kt", m58030i = {0, 1}, m58031l = {165, 169}, m58032m = "handleRestoredPhotos", m58033n = {"restoredPhotos", "restoredPhotos"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class MediaControllerImpl$handleRestoredPhotos$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MediaControllerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaControllerImpl$handleRestoredPhotos$1(MediaControllerImpl mediaControllerImpl, Continuation<? super MediaControllerImpl$handleRestoredPhotos$1> continuation) {
        super(continuation);
        this.this$0 = mediaControllerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m27991y(null, this);
    }
}
