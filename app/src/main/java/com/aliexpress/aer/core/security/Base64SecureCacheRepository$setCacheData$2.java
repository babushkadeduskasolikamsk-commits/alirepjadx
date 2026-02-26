package com.aliexpress.aer.core.security;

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
@DebugMetadata(m58028c = "com.aliexpress.aer.core.security.Base64SecureCacheRepository$setCacheData$2", m58029f = "Base64SecureCacheRepository.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class Base64SecureCacheRepository$setCacheData$2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $ivKey;
    final /* synthetic */ String $key;
    final /* synthetic */ String $value;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ Base64SecureCacheRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Base64SecureCacheRepository$setCacheData$2(Base64SecureCacheRepository base64SecureCacheRepository, String str, String str2, String str3, Continuation<? super Base64SecureCacheRepository$setCacheData$2> continuation) {
        super(2, continuation);
        this.this$0 = base64SecureCacheRepository;
        this.$key = str;
        this.$value = str2;
        this.$ivKey = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Base64SecureCacheRepository$setCacheData$2 base64SecureCacheRepository$setCacheData$2 = new Base64SecureCacheRepository$setCacheData$2(this.this$0, this.$key, this.$value, this.$ivKey, continuation);
        base64SecureCacheRepository$setCacheData$2.L$0 = obj;
        return base64SecureCacheRepository$setCacheData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
        return ((Base64SecureCacheRepository$setCacheData$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.m21449j((MutablePreferences) this.L$0, this.$key, this.$value, this.$ivKey);
        return Unit.INSTANCE;
    }
}
