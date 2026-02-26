package com.fusion.engine.network;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {1, 9, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.fusion.engine.network.NetworkMoleculeDownloader", m58029f = "NetworkMoleculeDownloader.kt", m58030i = {0, 0}, m58031l = {47, 54}, m58032m = "download", m58033n = {"this", "url"}, m58034s = {"L$0", "L$1"})
/* loaded from: classes.dex */
public final class NetworkMoleculeDownloader$download$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NetworkMoleculeDownloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkMoleculeDownloader$download$1(NetworkMoleculeDownloader networkMoleculeDownloader, Continuation<? super NetworkMoleculeDownloader$download$1> continuation) {
        super(continuation);
        this.this$0 = networkMoleculeDownloader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo32755a(null, this);
    }
}
