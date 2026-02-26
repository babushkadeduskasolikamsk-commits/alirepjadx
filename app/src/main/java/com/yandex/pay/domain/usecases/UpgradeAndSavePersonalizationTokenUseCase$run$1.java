package com.yandex.pay.domain.usecases;

import android.content.SharedPreferences;
import com.yandex.pay.core.network.models.UpgradeTokenRequestDto;
import com.yandex.pay.core.network.models.UpgradeTokenResponseDto;
import com.yandex.pay.data.network.pay.PayApi;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.domain.usecases.UpgradeAndSavePersonalizationTokenUseCase$run$1", m58029f = "UpgradeAndSavePersonalizationTokenUseCase.kt", m58030i = {}, m58031l = {34}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nUpgradeAndSavePersonalizationTokenUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpgradeAndSavePersonalizationTokenUseCase.kt\ncom/yandex/pay/domain/usecases/UpgradeAndSavePersonalizationTokenUseCase$run$1\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,49:1\n43#2,8:50\n*S KotlinDebug\n*F\n+ 1 UpgradeAndSavePersonalizationTokenUseCase.kt\ncom/yandex/pay/domain/usecases/UpgradeAndSavePersonalizationTokenUseCase$run$1\n*L\n39#1:50,8\n*E\n"})
/* loaded from: classes4.dex */
public final class UpgradeAndSavePersonalizationTokenUseCase$run$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $params;
    int label;
    final /* synthetic */ UpgradeAndSavePersonalizationTokenUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpgradeAndSavePersonalizationTokenUseCase$run$1(UpgradeAndSavePersonalizationTokenUseCase upgradeAndSavePersonalizationTokenUseCase, String str, Continuation<? super UpgradeAndSavePersonalizationTokenUseCase$run$1> continuation) {
        super(2, continuation);
        this.this$0 = upgradeAndSavePersonalizationTokenUseCase;
        this.$params = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpgradeAndSavePersonalizationTokenUseCase$run$1(this.this$0, this.$params, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            PayApi payApi = this.this$0.f40997c;
            UpgradeTokenRequestDto upgradeTokenRequestDto = new UpgradeTokenRequestDto(this.$params);
            this.label = 1;
            obj = payApi.m48807n(upgradeTokenRequestDto, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        UpgradeTokenResponseDto upgradeTokenResponseDto = (UpgradeTokenResponseDto) obj;
        String token = upgradeTokenResponseDto != null ? upgradeTokenResponseDto.getToken() : null;
        if (token != null) {
            SharedPreferences.Editor editorEdit = this.this$0.f40998d.edit();
            editorEdit.putString("UserToken", token);
            editorEdit.commit();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((UpgradeAndSavePersonalizationTokenUseCase$run$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
