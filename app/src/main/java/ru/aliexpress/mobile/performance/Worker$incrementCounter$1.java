package ru.aliexpress.mobile.performance;

import java.util.HashMap;
import java.util.List;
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

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "ru.aliexpress.mobile.performance.Worker$incrementCounter$1", m58029f = "Worker.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Worker.kt\nru/aliexpress/mobile/performance/Worker$incrementCounter$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,179:1\n384#2,7:180\n*S KotlinDebug\n*F\n+ 1 Worker.kt\nru/aliexpress/mobile/performance/Worker$incrementCounter$1\n*L\n86#1:180,7\n*E\n"})
/* loaded from: classes3.dex */
public final class Worker$incrementCounter$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $inc;
    final /* synthetic */ List<C21009q> $labels;
    final /* synthetic */ String $name;
    final /* synthetic */ String $pageName;
    int label;
    final /* synthetic */ Worker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker$incrementCounter$1(String str, String str2, List<C21009q> list, Worker worker, int i11, Continuation<? super Worker$incrementCounter$1> continuation) {
        super(2, continuation);
        this.$name = str;
        this.$pageName = str2;
        this.$labels = list;
        this.this$0 = worker;
        this.$inc = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Worker$incrementCounter$1(this.$name, this.$pageName, this.$labels, this.this$0, this.$inc, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        C21000j c21000j = new C21000j(this.$name, this.$pageName, this.$labels);
        HashMap map = this.this$0.f62300i;
        String str = this.$name;
        String str2 = this.$pageName;
        Object c20992f = map.get(c21000j);
        if (c20992f == null) {
            c20992f = new C20992f(str, str2);
            map.put(c21000j, c20992f);
        }
        ((C20992f) c20992f).m67299b(this.$inc);
        this.this$0.m67280s(this.$name, this.$pageName, this.$labels, null, this.$inc);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((Worker$incrementCounter$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
