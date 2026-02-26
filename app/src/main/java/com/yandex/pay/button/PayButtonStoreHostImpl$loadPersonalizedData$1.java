package com.yandex.pay.button;

import android.support.v4.media.AbstractC0272a;
import com.yandex.pay.core.mvi.components.C13492c;
import java.util.ArrayList;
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
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"Lcom/yandex/pay/core/mvi/components/c;", "Lcom/yandex/pay/wigets/button/YPayButtonState;", "", "", "<anonymous>", "(Lcom/yandex/pay/core/mvi/components/c;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.button.PayButtonStoreHostImpl$loadPersonalizedData$1", m58029f = "PayButtonStoreHostImpl.kt", m58030i = {0, 1, 1}, m58031l = {232, 106, 108}, m58032m = "invokeSuspend", m58033n = {"$this$intent", "$this$intent", "buttonCashback"}, m58034s = {"L$0", "L$0", "L$1"})
@SourceDebugExtension({"SMAP\nPayButtonStoreHostImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayButtonStoreHostImpl.kt\ncom/yandex/pay/button/PayButtonStoreHostImpl$loadPersonalizedData$1\n+ 2 UseCase.kt\ncom/yandex/pay/core/mvi/usecases/UseCaseKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n15#2:232\n1557#3:233\n1628#3,3:234\n*S KotlinDebug\n*F\n+ 1 PayButtonStoreHostImpl.kt\ncom/yandex/pay/button/PayButtonStoreHostImpl$loadPersonalizedData$1\n*L\n105#1:232\n106#1:233\n106#1:234,3\n*E\n"})
/* loaded from: classes4.dex */
final class PayButtonStoreHostImpl$loadPersonalizedData$1 extends SuspendLambda implements Function2<C13492c, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AbstractC13447b this$0;

    public PayButtonStoreHostImpl$loadPersonalizedData$1(AbstractC13447b abstractC13447b, Continuation<? super PayButtonStoreHostImpl$loadPersonalizedData$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PayButtonStoreHostImpl$loadPersonalizedData$1 payButtonStoreHostImpl$loadPersonalizedData$1 = new PayButtonStoreHostImpl$loadPersonalizedData$1(null, continuation);
        payButtonStoreHostImpl$loadPersonalizedData$1.L$0 = obj;
        return payButtonStoreHostImpl$loadPersonalizedData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C13492c c13492c, Continuation<? super Unit> continuation) {
        return ((PayButtonStoreHostImpl$loadPersonalizedData$1) create(c13492c, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            C13492c c13492c = (C13492c) this.L$0;
            AbstractC13447b.m47949c(null);
            Unit unit = Unit.INSTANCE;
            this.L$0 = c13492c;
            this.label = 1;
            throw null;
        }
        if (i11 == 1) {
            C13492c c13492c2 = (C13492c) this.L$0;
            ResultKt.throwOnFailure(obj);
            AbstractC0272a.m854a(obj);
            AbstractC13447b.m47952f(null);
            this.L$0 = c13492c2;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            throw null;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        AbstractC0272a.m854a(this.L$2);
        ResultKt.throwOnFailure(obj);
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC13447b.m47960n(null, (String) it.next()));
        }
        AbstractC13447b.m47958l(null, arrayList);
        AbstractC13447b.m47948b(null);
        throw null;
    }
}
