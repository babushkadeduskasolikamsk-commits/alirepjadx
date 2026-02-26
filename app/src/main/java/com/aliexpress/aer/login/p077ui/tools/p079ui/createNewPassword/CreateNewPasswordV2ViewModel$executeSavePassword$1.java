package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword;

import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2ViewModel$executeSavePassword$1", m58029f = "CreateNewPasswordV2ViewModel.kt", m58030i = {}, m58031l = {93}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class CreateNewPasswordV2ViewModel$executeSavePassword$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $pass;
    int label;
    final /* synthetic */ CreateNewPasswordV2ViewModel this$0;

    @Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2ViewModel$executeSavePassword$1$1", m58029f = "CreateNewPasswordV2ViewModel.kt", m58030i = {}, m58031l = {95, 105}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2ViewModel$executeSavePassword$1$1 */
    public static final class C68641 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $pass;
        int label;
        final /* synthetic */ CreateNewPasswordV2ViewModel this$0;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2ViewModel$executeSavePassword$1$1$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f21792a;

            static {
                int[] iArr = new int[Type.values().length];
                try {
                    iArr[Type.RECOVERY_PASSWORD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Type.CHANGE_PASSWORD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f21792a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C68641(CreateNewPasswordV2ViewModel createNewPasswordV2ViewModel, String str, Continuation<? super C68641> continuation) {
            super(1, continuation);
            this.this$0 = createNewPasswordV2ViewModel;
            this.$pass = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C68641(this.this$0, this.$pass, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
        
            if (r7 == r0) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ae, code lost:
        
            if (r7 == r0) goto L44;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instructions count: 229
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordV2ViewModel$executeSavePassword$1.C68641.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C68641) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateNewPasswordV2ViewModel$executeSavePassword$1(CreateNewPasswordV2ViewModel createNewPasswordV2ViewModel, String str, Continuation<? super CreateNewPasswordV2ViewModel$executeSavePassword$1> continuation) {
        super(2, continuation);
        this.this$0 = createNewPasswordV2ViewModel;
        this.$pass = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreateNewPasswordV2ViewModel$executeSavePassword$1(this.this$0, this.$pass, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            CreateNewPasswordV2ViewModel createNewPasswordV2ViewModel = this.this$0;
            C68641 c68641 = new C68641(createNewPasswordV2ViewModel, this.$pass, null);
            this.label = 1;
            if (LoadingViewKt.m21587e(createNewPasswordV2ViewModel, c68641, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((CreateNewPasswordV2ViewModel$executeSavePassword$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
