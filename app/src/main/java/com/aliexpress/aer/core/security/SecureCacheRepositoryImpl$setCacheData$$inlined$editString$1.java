package com.aliexpress.aer.core.security;

import androidx.datastore.preferences.core.AbstractC1796e;
import androidx.datastore.preferences.core.MutablePreferences;
import com.aliexpress.aer.core.security.SecureCacheRepositoryImpl;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¨\u0006\u0004"}, m57991d2 = {"<anonymous>", "", "store", "Landroidx/datastore/preferences/core/MutablePreferences;", "com/aliexpress/aer/core/security/SecureCacheRepositoryImpl$editString$2"}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$setCacheData$$inlined$editString$1", m58029f = "SecureCacheRepositoryImpl.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nSecureCacheRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecureCacheRepositoryImpl.kt\ncom/aliexpress/aer/core/security/SecureCacheRepositoryImpl$editString$2\n+ 2 SecureCacheRepositoryImpl.kt\ncom/aliexpress/aer/core/security/SecureCacheRepositoryImpl\n*L\n1#1,106:1\n24#2,2:107\n*E\n"})
/* loaded from: classes4.dex */
public final class SecureCacheRepositoryImpl$setCacheData$$inlined$editString$1 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $ivKey;
    final /* synthetic */ String $key$inlined;
    final /* synthetic */ String $value;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SecureCacheRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureCacheRepositoryImpl$setCacheData$$inlined$editString$1(SecureCacheRepositoryImpl secureCacheRepositoryImpl, String str, String str2, Continuation continuation, String str3) {
        super(2, continuation);
        this.this$0 = secureCacheRepositoryImpl;
        this.$ivKey = str;
        this.$value = str2;
        this.$key$inlined = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SecureCacheRepositoryImpl$setCacheData$$inlined$editString$1 secureCacheRepositoryImpl$setCacheData$$inlined$editString$1 = new SecureCacheRepositoryImpl$setCacheData$$inlined$editString$1(this.this$0, this.$ivKey, this.$value, continuation, this.$key$inlined);
        secureCacheRepositoryImpl$setCacheData$$inlined$editString$1.L$0 = obj;
        return secureCacheRepositoryImpl$setCacheData$$inlined$editString$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
        return ((SecureCacheRepositoryImpl$setCacheData$$inlined$editString$1) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
        try {
            byte[] bArrMo21463b = this.this$0.f18228b.mo21463b("data-store", this.$ivKey, this.$value);
            if (this.$value.length() == 0 || bArrMo21463b.length == 0) {
                C21415i.m68740b().m68743e(new SecureCacheRepositoryImpl.TokenLegacyEncryptedAsEmptyString("token: " + this.$ivKey + " valueLength: " + this.$value.length() + " encryptedValueLength: " + bArrMo21463b.length));
            }
            mutablePreferences.m8097j(AbstractC1796e.m8118g(this.$key$inlined), ArraysKt.joinToString$default(bArrMo21463b, (CharSequence) this.this$0.f18229c, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new SecureCacheRepositoryImpl.EncryptLegacyException(th2));
        }
        return Unit.INSTANCE;
    }
}
