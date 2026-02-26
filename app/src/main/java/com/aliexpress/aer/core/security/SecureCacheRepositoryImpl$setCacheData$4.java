package com.aliexpress.aer.core.security;

import androidx.datastore.preferences.core.AbstractC1796e;
import androidx.datastore.preferences.core.MutablePreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m57991d2 = {"<anonymous>", "", "store", "Landroidx/datastore/preferences/core/MutablePreferences;"}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$setCacheData$4", m58029f = "SecureCacheRepositoryImpl.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class SecureCacheRepositoryImpl$setCacheData$4 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $key;
    final /* synthetic */ boolean $value;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureCacheRepositoryImpl$setCacheData$4(String str, boolean z11, Continuation<? super SecureCacheRepositoryImpl$setCacheData$4> continuation) {
        super(2, continuation);
        this.$key = str;
        this.$value = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SecureCacheRepositoryImpl$setCacheData$4 secureCacheRepositoryImpl$setCacheData$4 = new SecureCacheRepositoryImpl$setCacheData$4(this.$key, this.$value, continuation);
        secureCacheRepositoryImpl$setCacheData$4.L$0 = obj;
        return secureCacheRepositoryImpl$setCacheData$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
        return ((SecureCacheRepositoryImpl$setCacheData$4) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ((MutablePreferences) this.L$0).m8097j(AbstractC1796e.m8118g(this.$key), String.valueOf(this.$value));
        return Unit.INSTANCE;
    }
}
