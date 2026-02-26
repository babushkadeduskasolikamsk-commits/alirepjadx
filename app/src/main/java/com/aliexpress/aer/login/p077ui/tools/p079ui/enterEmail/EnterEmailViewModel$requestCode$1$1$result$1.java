package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail;

import com.aliexpress.aer.login.tools.dto.Credential;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import uk.InterfaceC22258c;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Luk/c$a;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Luk/c$a;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailViewModel$requestCode$1$1$result$1", m58029f = "EnterEmailViewModel.kt", m58030i = {}, m58031l = {93}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class EnterEmailViewModel$requestCode$1$1$result$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super InterfaceC22258c.a>, Object> {
    final /* synthetic */ String $email;
    final /* synthetic */ String $flowSessionId;
    int label;
    final /* synthetic */ EnterEmailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterEmailViewModel$requestCode$1$1$result$1(EnterEmailViewModel enterEmailViewModel, String str, String str2, Continuation<? super EnterEmailViewModel$requestCode$1$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = enterEmailViewModel;
        this.$flowSessionId = str;
        this.$email = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterEmailViewModel$requestCode$1$1$result$1(this.this$0, this.$flowSessionId, this.$email, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        InterfaceC22258c interfaceC22258c = this.this$0.f21908i;
        String str = this.$flowSessionId;
        Credential.Email email = new Credential.Email(this.$email, "");
        this.label = 1;
        Object objMo19405a = interfaceC22258c.mo19405a(str, email, this);
        return objMo19405a == coroutine_suspended ? coroutine_suspended : objMo19405a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super InterfaceC22258c.a> continuation) {
        return ((EnterEmailViewModel$requestCode$1$1$result$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
