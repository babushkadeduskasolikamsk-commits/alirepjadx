package com.aliexpress.aer.webview.presentation.fragment;

import android.util.Base64;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.webview.presentation.fragment.InterfaceC7582a;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.p369io.CloseableKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.channels.InterfaceC18210g;
import p194eo.C14283h;
import p194eo.C14284i;
import p519qh.AbstractC20480c;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Z"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$onShareFileEventHandler$2", m58029f = "AerInAppBrowserViewModel.kt", m58030i = {}, m58031l = {531}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AerInAppBrowserViewModel$onShareFileEventHandler$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Boolean>, Object> {
    final /* synthetic */ C14284i $shareFile;
    int label;
    final /* synthetic */ AerInAppBrowserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerInAppBrowserViewModel$onShareFileEventHandler$2(C14284i c14284i, AerInAppBrowserViewModel aerInAppBrowserViewModel, Continuation<? super AerInAppBrowserViewModel$onShareFileEventHandler$2> continuation) {
        super(2, continuation);
        this.$shareFile = c14284i;
        this.this$0 = aerInAppBrowserViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AerInAppBrowserViewModel$onShareFileEventHandler$2(this.$shareFile, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        boolean z11 = false;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                byte[] bArrDecode = Base64.decode(this.$shareFile.m50425a(), 0);
                File fileM28865w0 = this.this$0.m28865w0(this.this$0.m28827I0(this.$shareFile.m50426b()), StringsKt.substringBeforeLast$default(this.$shareFile.m50426b(), ".", (String) null, 2, (Object) null));
                FileOutputStream fileOutputStream = new FileOutputStream(fileM28865w0);
                try {
                    fileOutputStream.write(bArrDecode);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    InterfaceC18210g interfaceC18210gM28823F0 = this.this$0.m28823F0();
                    String strM50427c = this.$shareFile.m50427c();
                    if (strM50427c == null) {
                        strM50427c = "";
                    }
                    C14283h c14283h = new C14283h(strM50427c, null, null, null);
                    String strM65481a = AbstractC20480c.m65481a(fileM28865w0);
                    if (strM65481a == null) {
                        strM65481a = MimeType.TEXT;
                    }
                    InterfaceC7582a.t tVar = new InterfaceC7582a.t(c14283h, fileM28865w0, strM65481a);
                    this.label = 1;
                    if (interfaceC18210gM28823F0.mo11151B(tVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } finally {
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            z11 = true;
        } catch (Exception unused) {
        }
        return Boxing.boxBoolean(z11);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Boolean> continuation) {
        return ((AerInAppBrowserViewModel$onShareFileEventHandler$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
