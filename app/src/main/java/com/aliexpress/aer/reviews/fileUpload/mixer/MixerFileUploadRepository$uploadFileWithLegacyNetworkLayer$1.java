package com.aliexpress.aer.reviews.fileUpload.mixer;

import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository", m58029f = "MixerFileUploadRepository.kt", m58030i = {}, m58031l = {UCCore.DELETE_CORE_POLICY_ALL}, m58032m = "uploadFileWithLegacyNetworkLayer", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MixerFileUploadRepository$uploadFileWithLegacyNetworkLayer$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MixerFileUploadRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerFileUploadRepository$uploadFileWithLegacyNetworkLayer$1(MixerFileUploadRepository mixerFileUploadRepository, Continuation<? super MixerFileUploadRepository$uploadFileWithLegacyNetworkLayer$1> continuation) {
        super(continuation);
        this.this$0 = mixerFileUploadRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m27575d(null, null, this);
    }
}
