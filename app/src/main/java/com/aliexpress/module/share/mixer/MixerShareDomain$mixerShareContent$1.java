package com.aliexpress.module.share.mixer;

import com.taobao.process.interaction.ipc.IpcMessageConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.module.share.mixer.MixerShareDomain", m58029f = "MixerShareDomain.kt", m58030i = {0, 0, 0, 0, 1, 1, 1}, m58031l = {39, 40}, m58032m = "mixerShareContent", m58033n = {"shareUnit", "callback", "targetMessage", IpcMessageConstants.EXTRA_START_TIME, "shareUnit", "targetMessage", IpcMessageConstants.EXTRA_START_TIME}, m58034s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0"})
/* loaded from: classes4.dex */
public final class MixerShareDomain$mixerShareContent$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MixerShareDomain this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerShareDomain$mixerShareContent$1(MixerShareDomain mixerShareDomain, Continuation<? super MixerShareDomain$mixerShareContent$1> continuation) {
        super(continuation);
        this.this$0 = mixerShareDomain;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m30317k(null, null, null, null, this);
    }
}
