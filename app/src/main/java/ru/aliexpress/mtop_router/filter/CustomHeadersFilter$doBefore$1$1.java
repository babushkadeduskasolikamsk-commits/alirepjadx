package ru.aliexpress.mtop_router.filter;

import ab0.C0172a;
import com.aliexpress.aer.core.network.shared.headers.HostType;
import com.aliexpress.aer.core.network.shared.headers.InterfaceC5195a;
import com.aliexpress.aer.core.network.shared.headers.NetworkHeader;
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
import yb0.C23175a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "ru.aliexpress.mtop_router.filter.CustomHeadersFilter$doBefore$1$1", m58029f = "CustomHeadersFilter.kt", m58030i = {}, m58031l = {18}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nCustomHeadersFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomHeadersFilter.kt\nru/aliexpress/mtop_router/filter/CustomHeadersFilter$doBefore$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,29:1\n1869#2,2:30\n*S KotlinDebug\n*F\n+ 1 CustomHeadersFilter.kt\nru/aliexpress/mtop_router/filter/CustomHeadersFilter$doBefore$1$1\n*L\n20#1:30,2\n*E\n"})
/* loaded from: classes6.dex */
public final class CustomHeadersFilter$doBefore$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C0172a $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomHeadersFilter$doBefore$1$1(C0172a c0172a, Continuation<? super CustomHeadersFilter$doBefore$1$1> continuation) {
        super(2, continuation);
        this.$context = c0172a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomHeadersFilter$doBefore$1$1(this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC5195a interfaceC5195a = CustomHeadersFilter.f62354c;
            HostType hostType = HostType.MTOP;
            this.label = 1;
            obj = interfaceC5195a.mo21169b(hostType, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        C23175a c23175a = this.$context.f439k;
        for (NetworkHeader networkHeader : (List) obj) {
            c23175a.m73462b(networkHeader.getName(), networkHeader.getValue());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((CustomHeadersFilter$doBefore$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
