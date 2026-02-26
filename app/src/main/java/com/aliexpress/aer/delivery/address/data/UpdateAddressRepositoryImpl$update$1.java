package com.aliexpress.aer.delivery.address.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p764y.C23082f;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.data.UpdateAddressRepositoryImpl", m58029f = "UpdateAddressRepositoryImpl.kt", m58030i = {}, m58031l = {C23082f.HIGH_LIMITED_APP_NUM, 33}, m58032m = "update", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class UpdateAddressRepositoryImpl$update$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UpdateAddressRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateAddressRepositoryImpl$update$1(UpdateAddressRepositoryImpl updateAddressRepositoryImpl, Continuation<? super UpdateAddressRepositoryImpl$update$1> continuation) {
        super(continuation);
        this.this$0 = updateAddressRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo21746a(0L, null, this);
    }
}
