package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.pojo.Event;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import okhttp3.C19770y;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/aliexpress/aer/webview/data/pojo/Event;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/aliexpress/aer/webview/data/pojo/Event;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.domain.bridge.ProvideHeadersEventHandler$handleEvent$2", m58029f = "ProvideHeadersEventHandler.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nProvideHeadersEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProvideHeadersEventHandler.kt\ncom/aliexpress/aer/webview/domain/bridge/ProvideHeadersEventHandler$handleEvent$2\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,36:1\n538#2:37\n523#2,6:38\n*S KotlinDebug\n*F\n+ 1 ProvideHeadersEventHandler.kt\ncom/aliexpress/aer/webview/domain/bridge/ProvideHeadersEventHandler$handleEvent$2\n*L\n22#1:37\n22#1:38,6\n*E\n"})
/* loaded from: classes4.dex */
public final class ProvideHeadersEventHandler$handleEvent$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Event>, Object> {
    final /* synthetic */ Event $event;
    int label;
    final /* synthetic */ ProvideHeadersEventHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProvideHeadersEventHandler$handleEvent$2(ProvideHeadersEventHandler provideHeadersEventHandler, Event event, Continuation<? super ProvideHeadersEventHandler$handleEvent$2> continuation) {
        super(2, continuation);
        this.this$0 = provideHeadersEventHandler;
        this.$event = event;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProvideHeadersEventHandler$handleEvent$2(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        C19770y.a aVar = new C19770y.a();
        aVar.m63678l("https://wapi.aliexpress.ru/favicon.ico/");
        Map mapM63267o = this.this$0.f23316a.m28485m(aVar.m63668b()).m62857S().m63660f().m63267o();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapM63267o.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), "Cookie") && !Intrinsics.areEqual(entry.getKey(), "cookie")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return this.$event.makeSuccess(MapsKt.mapOf(TuplesKt.m57998to("headers", linkedHashMap)));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Event> continuation) {
        return ((ProvideHeadersEventHandler$handleEvent$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
