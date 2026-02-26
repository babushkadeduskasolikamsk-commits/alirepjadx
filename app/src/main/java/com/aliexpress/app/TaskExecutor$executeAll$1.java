package com.aliexpress.app;

import android.os.SystemClock;
import com.aliexpress.app.TaskExecutor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.app.TaskExecutor$executeAll$1", m58029f = "TaskExecutor.kt", m58030i = {0, 0}, m58031l = {48}, m58032m = "invokeSuspend", m58033n = {"tag$iv", "startTime$iv"}, m58034s = {"L$0", "J$0"})
@SourceDebugExtension({"SMAP\nTaskExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskExecutor.kt\ncom/aliexpress/app/TaskExecutor$executeAll$1\n+ 2 TaskExecutor.kt\ncom/aliexpress/app/TaskExecutor\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n59#2,3:86\n62#2,3:93\n1563#3:89\n1634#3,3:90\n*S KotlinDebug\n*F\n+ 1 TaskExecutor.kt\ncom/aliexpress/app/TaskExecutor$executeAll$1\n*L\n47#1:86,3\n47#1:93,3\n48#1:89\n48#1:90,3\n*E\n"})
/* loaded from: classes.dex */
public final class TaskExecutor$executeAll$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ TaskExecutor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskExecutor$executeAll$1(TaskExecutor taskExecutor, Continuation<? super TaskExecutor$executeAll$1> continuation) {
        super(2, continuation);
        this.this$0 = taskExecutor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskExecutor$executeAll$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.f23725a) {
                this.this$0.f23726b.clear();
                return Unit.INSTANCE;
            }
            TaskExecutor taskExecutor = this.this$0;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Collection collectionValues = taskExecutor.f23726b.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Collection collection = collectionValues;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(((TaskExecutor.AbstractC7672a) it.next()).m29123b());
            }
            this.L$0 = "all tasks";
            this.J$0 = jElapsedRealtime;
            this.label = 1;
            if (AwaitKt.m58186a(arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SystemClock.elapsedRealtime();
        this.this$0.f23726b.clear();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((TaskExecutor$executeAll$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
