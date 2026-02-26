package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordFreshViewModel$executeSavePassword$1", m58029f = "CreateNewPasswordFreshViewModel.kt", m58030i = {}, m58031l = {79, 86}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nCreateNewPasswordFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateNewPasswordFreshViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordFreshViewModel$executeSavePassword$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,120:1\n230#2,5:121\n*S KotlinDebug\n*F\n+ 1 CreateNewPasswordFreshViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/createNewPassword/CreateNewPasswordFreshViewModel$executeSavePassword$1\n*L\n77#1:121,5\n*E\n"})
/* loaded from: classes4.dex */
public final class CreateNewPasswordFreshViewModel$executeSavePassword$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $pass;
    int label;
    final /* synthetic */ CreateNewPasswordFreshViewModel this$0;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordFreshViewModel$executeSavePassword$1$a */
    public /* synthetic */ class C6856a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21756a;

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
            f21756a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateNewPasswordFreshViewModel$executeSavePassword$1(CreateNewPasswordFreshViewModel createNewPasswordFreshViewModel, String str, Continuation<? super CreateNewPasswordFreshViewModel$executeSavePassword$1> continuation) {
        super(2, continuation);
        this.this$0 = createNewPasswordFreshViewModel;
        this.$pass = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreateNewPasswordFreshViewModel$executeSavePassword$1(this.this$0, this.$pass, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
    
        if (r2 == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d6, code lost:
    
        if (r2 == r1) goto L47;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordFreshViewModel$executeSavePassword$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((CreateNewPasswordFreshViewModel$executeSavePassword$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
