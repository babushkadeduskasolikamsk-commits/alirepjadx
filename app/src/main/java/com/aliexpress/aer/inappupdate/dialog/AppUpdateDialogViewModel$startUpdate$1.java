package com.aliexpress.aer.inappupdate.dialog;

import com.aliexpress.aer.install.source.service.InstallSource;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel$startUpdate$1", m58029f = "AppUpdateDialogViewModel.kt", m58030i = {}, m58031l = {32, 33, 34, C16177c9.f47435L}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AppUpdateDialogViewModel$startUpdate$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AppUpdateDialogViewModel this$0;

    /* renamed from: com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel$startUpdate$1$a */
    public /* synthetic */ class C5560a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19008a;

        static {
            int[] iArr = new int[InstallSource.values().length];
            try {
                iArr[InstallSource.GOOGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstallSource.HUAWEI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InstallSource.XIAOMI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InstallSource.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f19008a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppUpdateDialogViewModel$startUpdate$1(AppUpdateDialogViewModel appUpdateDialogViewModel, Continuation<? super AppUpdateDialogViewModel$startUpdate$1> continuation) {
        super(2, continuation);
        this.this$0 = appUpdateDialogViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppUpdateDialogViewModel$startUpdate$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r7.mo11151B(r3, r6) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        if (r7.mo11151B(r2, r6) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        if (r7.mo11151B(r2, r6) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        if (r7.m22402V(r6) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 4
            r3 = 2
            r4 = 1
            r5 = 3
            if (r1 == 0) goto L21
            if (r1 == r4) goto L14
            if (r1 == r3) goto L14
            if (r1 == r5) goto L14
            if (r1 != r2) goto L19
        L14:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L8c
        L19:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L21:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel r7 = r6.this$0
            ij.b r7 = com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel.m22398R(r7)
            com.aliexpress.aer.install.source.service.InstallSource r7 = r7.mo22415a()
            int[] r1 = com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel$startUpdate$1.C5560a.f19008a
            int r7 = r7.ordinal()
            r7 = r1[r7]
            if (r7 == r4) goto L81
            r1 = 0
            if (r7 == r3) goto L6d
            if (r7 == r5) goto L59
            if (r7 != r2) goto L53
            com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel r7 = r6.this$0
            kotlinx.coroutines.channels.g r7 = com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel.m22399S(r7)
            com.aliexpress.aer.inappupdate.dialog.k$d r3 = new com.aliexpress.aer.inappupdate.dialog.k$d
            r3.<init>(r1, r1, r5, r1)
            r6.label = r2
            java.lang.Object r7 = r7.mo11151B(r3, r6)
            if (r7 != r0) goto L8c
            goto L8b
        L53:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        L59:
            com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel r7 = r6.this$0
            kotlinx.coroutines.channels.g r7 = com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel.m22399S(r7)
            com.aliexpress.aer.inappupdate.dialog.k$b r2 = new com.aliexpress.aer.inappupdate.dialog.k$b
            r2.<init>(r1, r1, r5, r1)
            r6.label = r5
            java.lang.Object r7 = r7.mo11151B(r2, r6)
            if (r7 != r0) goto L8c
            goto L8b
        L6d:
            com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel r7 = r6.this$0
            kotlinx.coroutines.channels.g r7 = com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel.m22399S(r7)
            com.aliexpress.aer.inappupdate.dialog.k$a r2 = new com.aliexpress.aer.inappupdate.dialog.k$a
            r2.<init>(r1, r1, r5, r1)
            r6.label = r3
            java.lang.Object r7 = r7.mo11151B(r2, r6)
            if (r7 != r0) goto L8c
            goto L8b
        L81:
            com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel r7 = r6.this$0
            r6.label = r4
            java.lang.Object r7 = com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel.m22400T(r7, r6)
            if (r7 != r0) goto L8c
        L8b:
            return r0
        L8c:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.inappupdate.dialog.AppUpdateDialogViewModel$startUpdate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AppUpdateDialogViewModel$startUpdate$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
