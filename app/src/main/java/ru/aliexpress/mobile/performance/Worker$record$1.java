package ru.aliexpress.mobile.performance;

import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "ru.aliexpress.mobile.performance.Worker$record$1", m58029f = "Worker.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Worker.kt\nru/aliexpress/mobile/performance/Worker$record$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,179:1\n384#2,7:180\n*S KotlinDebug\n*F\n+ 1 Worker.kt\nru/aliexpress/mobile/performance/Worker$record$1\n*L\n69#1:180,7\n*E\n"})
/* loaded from: classes3.dex */
public final class Worker$record$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $count;
    final /* synthetic */ List<C21009q> $labels;
    final /* synthetic */ String $name;
    final /* synthetic */ String $pageName;
    final /* synthetic */ double $value;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ Worker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker$record$1(String str, String str2, List<C21009q> list, Worker worker, double d11, int i11, Continuation<? super Worker$record$1> continuation) {
        super(2, continuation);
        this.$name = str;
        this.$pageName = str2;
        this.$labels = list;
        this.this$0 = worker;
        this.$value = d11;
        this.$count = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Worker$record$1 worker$record$1 = new Worker$record$1(this.$name, this.$pageName, this.$labels, this.this$0, this.$value, this.$count, continuation);
        worker$record$1.L$0 = obj;
        return worker$record$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM74317constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        C21000j c21000j = new C21000j(this.$name, this.$pageName, this.$labels);
        HashMap map = this.this$0.f62299h;
        String str = this.$name;
        String str2 = this.$pageName;
        Object c20998i = map.get(c21000j);
        if (c20998i == null) {
            c20998i = new C20998i(str, str2);
            map.put(c21000j, c20998i);
        }
        C20998i c20998i2 = (C20998i) c20998i;
        double d11 = this.$value;
        int i11 = this.$count;
        try {
            Result.Companion companion = Result.INSTANCE;
            c20998i2.m67307b(d11, i11);
            objM74317constructorimpl = Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        String str3 = this.$name;
        double d12 = this.$value;
        List<C21009q> list = this.$labels;
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
        if (thM74320exceptionOrNullimpl == null) {
            this.this$0.m67280s(this.$name, this.$pageName, this.$labels, Boxing.boxDouble(this.$value), this.$count);
            return Unit.INSTANCE;
        }
        InterfaceC20983a0 interfaceC20983a0M67290a = AbstractC20985b0.m67290a();
        if (interfaceC20983a0M67290a != null) {
            interfaceC20983a0M67290a.mo57274a(str3, d12, list, thM74320exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((Worker$record$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
