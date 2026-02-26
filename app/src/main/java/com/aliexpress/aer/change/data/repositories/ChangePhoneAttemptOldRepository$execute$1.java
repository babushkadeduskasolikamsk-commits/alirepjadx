package com.aliexpress.aer.change.data.repositories;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.change.data.repositories.ChangePhoneAttemptOldRepository", m58029f = "ChangePhoneAttemptOldRepository.kt", m58030i = {}, m58031l = {22}, m58032m = "execute", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ChangePhoneAttemptOldRepository$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChangePhoneAttemptOldRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangePhoneAttemptOldRepository$execute$1(ChangePhoneAttemptOldRepository changePhoneAttemptOldRepository, Continuation<? super ChangePhoneAttemptOldRepository$execute$1> continuation) {
        super(continuation);
        this.this$0 = changePhoneAttemptOldRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo19465a(null, null, null, null, this);
    }
}
