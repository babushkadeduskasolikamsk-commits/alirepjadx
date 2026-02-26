package com.aliexpress.app;

import com.aliexpress.app.TaskExecutor;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import p502q.InterfaceC20330q;
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.app.TaskExecutor$launchAsyncTask$1", m58029f = "TaskExecutor.kt", m58030i = {0, 1, 1}, m58031l = {InterfaceC20330q.FROM_UC_WEBVIEW_E, C23082f.MEDIUM_LIMITED_MAX_APP_NUM}, m58032m = "invokeSuspend", m58033n = {"completion", "completion", IpcMessageConstants.EXTRA_START_TIME}, m58034s = {"L$0", "L$0", "J$0"})
@SourceDebugExtension({"SMAP\nTaskExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskExecutor.kt\ncom/aliexpress/app/TaskExecutor$launchAsyncTask$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1869#2,2:86\n*S KotlinDebug\n*F\n+ 1 TaskExecutor.kt\ncom/aliexpress/app/TaskExecutor$launchAsyncTask$1\n*L\n70#1:86,2\n*E\n"})
/* loaded from: classes.dex */
public final class TaskExecutor$launchAsyncTask$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TaskExecutor.AbstractC7672a $task;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TaskExecutor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskExecutor$launchAsyncTask$1(TaskExecutor.AbstractC7672a abstractC7672a, TaskExecutor taskExecutor, Continuation<? super TaskExecutor$launchAsyncTask$1> continuation) {
        super(2, continuation);
        this.$task = abstractC7672a;
        this.this$0 = taskExecutor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskExecutor$launchAsyncTask$1(this.$task, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        r8.L$0 = r9;
        r8.L$1 = r4;
        r8.L$2 = r1;
        r8.label = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        if (r5.mo59218k(r8) != r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0082, code lost:
    
        r3 = android.os.SystemClock.elapsedRealtime();
        r1 = r8.$task;
        r8.L$0 = r9;
        r8.L$1 = null;
        r8.L$2 = null;
        r8.J$0 = r3;
        r8.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0097, code lost:
    
        if (r1.mo29122a(r8) != r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009a, code lost:
    
        r0 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:20:0x004d, B:22:0x0053, B:24:0x0065, B:26:0x006b, B:33:0x0082, B:19:0x003f), top: B:42:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082 A[EDGE_INSN: B:48:0x0082->B:33:0x0082 BREAK  A[LOOP:0: B:20:0x004d->B:51:0x004d], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007a -> B:30:0x007b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L36
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.w r0 = (kotlinx.coroutines.InterfaceC18514w) r0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L17
            goto L9b
        L17:
            r9 = move-exception
            goto Lb1
        L1a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L22:
            java.lang.Object r1 = r8.L$2
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r4 = r8.L$1
            com.aliexpress.app.TaskExecutor r4 = (com.aliexpress.app.TaskExecutor) r4
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.w r5 = (kotlinx.coroutines.InterfaceC18514w) r5
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L32
            goto L7b
        L32:
            r9 = move-exception
            r0 = r5
            goto Lb1
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            com.aliexpress.app.TaskExecutor$a r9 = r8.$task
            kotlinx.coroutines.w r9 = r9.m29123b()
            com.aliexpress.app.TaskExecutor$a r1 = r8.$task     // Catch: java.lang.Exception -> L7d
            java.util.List r1 = r1.m29124c()     // Catch: java.lang.Exception -> L7d
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Exception -> L7d
            com.aliexpress.app.TaskExecutor r4 = r8.this$0     // Catch: java.lang.Exception -> L7d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L7d
        L4d:
            boolean r5 = r1.hasNext()     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L82
            java.lang.Object r5 = r1.next()     // Catch: java.lang.Exception -> L7d
            kotlin.reflect.KClass r5 = (kotlin.reflect.KClass) r5     // Catch: java.lang.Exception -> L7d
            j$.util.concurrent.ConcurrentHashMap r6 = com.aliexpress.app.TaskExecutor.m29116a(r4)     // Catch: java.lang.Exception -> L7d
            java.lang.Object r5 = r6.get(r5)     // Catch: java.lang.Exception -> L7d
            com.aliexpress.app.TaskExecutor$a r5 = (com.aliexpress.app.TaskExecutor.AbstractC7672a) r5     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L4d
            kotlinx.coroutines.w r5 = r5.m29123b()     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L4d
            r8.L$0 = r9     // Catch: java.lang.Exception -> L7d
            r8.L$1 = r4     // Catch: java.lang.Exception -> L7d
            r8.L$2 = r1     // Catch: java.lang.Exception -> L7d
            r8.label = r3     // Catch: java.lang.Exception -> L7d
            java.lang.Object r5 = r5.mo59218k(r8)     // Catch: java.lang.Exception -> L7d
            if (r5 != r0) goto L7a
            goto L99
        L7a:
            r5 = r9
        L7b:
            r9 = r5
            goto L4d
        L7d:
            r0 = move-exception
            r7 = r0
            r0 = r9
            r9 = r7
            goto Lb1
        L82:
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L7d
            com.aliexpress.app.TaskExecutor$a r1 = r8.$task     // Catch: java.lang.Exception -> L7d
            r8.L$0 = r9     // Catch: java.lang.Exception -> L7d
            r5 = 0
            r8.L$1 = r5     // Catch: java.lang.Exception -> L7d
            r8.L$2 = r5     // Catch: java.lang.Exception -> L7d
            r8.J$0 = r3     // Catch: java.lang.Exception -> L7d
            r8.label = r2     // Catch: java.lang.Exception -> L7d
            java.lang.Object r1 = r1.mo29122a(r8)     // Catch: java.lang.Exception -> L7d
            if (r1 != r0) goto L9a
        L99:
            return r0
        L9a:
            r0 = r9
        L9b:
            android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L17
            com.aliexpress.app.TaskExecutor$a r9 = r8.$task     // Catch: java.lang.Exception -> L17
            java.lang.Class r9 = r9.getClass()     // Catch: java.lang.Exception -> L17
            kotlin.reflect.KClass r9 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r9)     // Catch: java.lang.Exception -> L17
            p315j$.util.Objects.toString(r9)     // Catch: java.lang.Exception -> L17
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L17
            r0.mo59406I(r9)     // Catch: java.lang.Exception -> L17
            goto Lb4
        Lb1:
            r0.mo59405G(r9)
        Lb4:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.app.TaskExecutor$launchAsyncTask$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((TaskExecutor$launchAsyncTask$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
