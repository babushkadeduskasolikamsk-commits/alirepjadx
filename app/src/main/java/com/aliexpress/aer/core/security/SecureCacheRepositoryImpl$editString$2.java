package com.aliexpress.aer.core.security;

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
import kotlin.jvm.internal.InlineMarker;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m57991d2 = {"<anonymous>", "", "store", "Landroidx/datastore/preferences/core/MutablePreferences;"}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.security.SecureCacheRepositoryImpl$editString$2", m58029f = "SecureCacheRepositoryImpl.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class SecureCacheRepositoryImpl$editString$2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<MutablePreferences, String, Unit> $editStore;
    final /* synthetic */ String $ivKey;
    final /* synthetic */ String $value;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SecureCacheRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SecureCacheRepositoryImpl$editString$2(SecureCacheRepositoryImpl secureCacheRepositoryImpl, String str, String str2, Function2<? super MutablePreferences, ? super String, Unit> function2, Continuation<? super SecureCacheRepositoryImpl$editString$2> continuation) {
        super(2, continuation);
        this.this$0 = secureCacheRepositoryImpl;
        this.$ivKey = str;
        this.$value = str2;
        this.$editStore = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SecureCacheRepositoryImpl$editString$2 secureCacheRepositoryImpl$editString$2 = new SecureCacheRepositoryImpl$editString$2(this.this$0, this.$ivKey, this.$value, this.$editStore, continuation);
        secureCacheRepositoryImpl$editString$2.L$0 = obj;
        return secureCacheRepositoryImpl$editString$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
        return ((SecureCacheRepositoryImpl$editString$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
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
            this.$editStore.invoke(mutablePreferences, ArraysKt.joinToString$default(bArrMo21463b, (CharSequence) this.this$0.f18229c, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new SecureCacheRepositoryImpl.EncryptLegacyException(th2));
        }
        return Unit.INSTANCE;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
        InlineMarker.mark(10);
        try {
            byte[] bArrMo21463b = this.this$0.f18228b.mo21463b("data-store", this.$ivKey, this.$value);
            if (this.$value.length() == 0 || bArrMo21463b.length == 0) {
                C21415i.m68740b().m68743e(new SecureCacheRepositoryImpl.TokenLegacyEncryptedAsEmptyString("token: " + this.$ivKey + " valueLength: " + this.$value.length() + " encryptedValueLength: " + bArrMo21463b.length));
            }
            this.$editStore.invoke(mutablePreferences, ArraysKt.joinToString$default(bArrMo21463b, (CharSequence) this.this$0.f18229c, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new SecureCacheRepositoryImpl.EncryptLegacyException(th2));
        }
        return Unit.INSTANCE;
    }
}
