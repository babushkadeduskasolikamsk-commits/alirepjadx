package com.alibaba.aliexpresshd.firebase.repositories;

import androidx.work.AbstractC2994l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.p369io.encoding.Base64;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Landroidx/work/l$a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Landroidx/work/l$a;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenWorker$doWork$2", m58029f = "SaveLastOpenWorker.kt", m58030i = {}, m58031l = {52, Base64.mimeLineLength}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class SaveLastOpenWorker$doWork$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super AbstractC2994l.a>, Object> {
    final /* synthetic */ String $token;
    int label;
    final /* synthetic */ SaveLastOpenWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveLastOpenWorker$doWork$2(SaveLastOpenWorker saveLastOpenWorker, String str, Continuation<? super SaveLastOpenWorker$doWork$2> continuation) {
        super(2, continuation);
        this.this$0 = saveLastOpenWorker;
        this.$token = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SaveLastOpenWorker$doWork$2(this.this$0, this.$token, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00db, code lost:
    
        if (r12 == r0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:6:0x000e, B:30:0x00de, B:32:0x00e6, B:34:0x00f5, B:12:0x001f, B:21:0x0072, B:23:0x007c, B:25:0x008b, B:15:0x0026, B:18:0x002e, B:27:0x009a), top: B:38:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:6:0x000e, B:30:0x00de, B:32:0x00e6, B:34:0x00f5, B:12:0x001f, B:21:0x0072, B:23:0x007c, B:25:0x008b, B:15:0x0026, B:18:0x002e, B:27:0x009a), top: B:38:0x0008 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpresshd.firebase.repositories.SaveLastOpenWorker$doWork$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super AbstractC2994l.a> continuation) {
        return ((SaveLastOpenWorker$doWork$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
