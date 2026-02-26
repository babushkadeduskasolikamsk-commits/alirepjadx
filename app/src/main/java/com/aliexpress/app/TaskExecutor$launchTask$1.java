package com.aliexpress.app;

import android.os.SystemClock;
import com.aliexpress.app.TaskExecutor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.app.TaskExecutor$launchTask$1", m58029f = "TaskExecutor.kt", m58030i = {0, 0}, m58031l = {55}, m58032m = "invokeSuspend", m58033n = {"tag$iv", "startTime$iv"}, m58034s = {"L$0", "J$0"})
@SourceDebugExtension({"SMAP\nTaskExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskExecutor.kt\ncom/aliexpress/app/TaskExecutor$launchTask$1\n+ 2 TaskExecutor.kt\ncom/aliexpress/app/TaskExecutor\n*L\n1#1,85:1\n59#2,6:86\n*S KotlinDebug\n*F\n+ 1 TaskExecutor.kt\ncom/aliexpress/app/TaskExecutor$launchTask$1\n*L\n55#1:86,6\n*E\n"})
/* loaded from: classes.dex */
public final class TaskExecutor$launchTask$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TaskExecutor.AbstractC7672a $task;
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ TaskExecutor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskExecutor$launchTask$1(TaskExecutor taskExecutor, TaskExecutor.AbstractC7672a abstractC7672a, Continuation<? super TaskExecutor$launchTask$1> continuation) {
        super(2, continuation);
        this.this$0 = taskExecutor;
        this.$task = abstractC7672a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskExecutor$launchTask$1(this.this$0, this.$task, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            String string = Reflection.getOrCreateKotlinClass(this.$task.getClass()).toString();
            TaskExecutor.AbstractC7672a abstractC7672a = this.$task;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.L$0 = string;
            this.J$0 = jElapsedRealtime;
            this.label = 1;
            if (abstractC7672a.mo29122a(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SystemClock.elapsedRealtime();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((TaskExecutor$launchTask$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
