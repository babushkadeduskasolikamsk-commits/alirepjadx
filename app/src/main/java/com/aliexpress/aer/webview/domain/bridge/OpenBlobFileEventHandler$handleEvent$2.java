package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.webview.data.pojo.Event;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/aliexpress/aer/webview/data/pojo/Event;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/aliexpress/aer/webview/data/pojo/Event;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.domain.bridge.OpenBlobFileEventHandler$handleEvent$2", m58029f = "OpenBlobFileEventHandler.kt", m58030i = {}, m58031l = {25}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nOpenBlobFileEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenBlobFileEventHandler.kt\ncom/aliexpress/aer/webview/domain/bridge/OpenBlobFileEventHandler$handleEvent$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
/* loaded from: classes4.dex */
public final class OpenBlobFileEventHandler$handleEvent$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Event>, Object> {
    final /* synthetic */ Event $event;
    int label;
    final /* synthetic */ OpenBlobFileEventHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenBlobFileEventHandler$handleEvent$2(Event event, OpenBlobFileEventHandler openBlobFileEventHandler, Continuation<? super OpenBlobFileEventHandler$handleEvent$2> continuation) {
        super(2, continuation);
        this.$event = event;
        this.this$0 = openBlobFileEventHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenBlobFileEventHandler$handleEvent$2(this.$event, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.$event.getPayload().get("data");
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str == null) {
                throw new IllegalArgumentException("data field is required");
            }
            Object obj3 = this.$event.getPayload().get("filePath");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            if (str2 == null) {
                throw new IllegalArgumentException("filePath field is required");
            }
            Object obj4 = this.$event.getPayload().get("mimeType");
            String str3 = obj4 instanceof String ? (String) obj4 : null;
            if (str3 == null) {
                throw new IllegalArgumentException("mimeType field is required");
            }
            Function4 function4 = this.this$0.f23313a;
            this.label = 1;
            if (function4.invoke(str2, str, str3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Event.makeSuccess$default(this.$event, null, 1, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Event> continuation) {
        return ((OpenBlobFileEventHandler$handleEvent$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
