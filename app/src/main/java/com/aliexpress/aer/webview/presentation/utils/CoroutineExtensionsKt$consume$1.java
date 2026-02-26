package com.aliexpress.aer.webview.presentation.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.channels.AbstractC18215l;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.InterfaceC18210g;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.utils.CoroutineExtensionsKt$consume$1", m58029f = "CoroutineExtensions.kt", m58030i = {0, 1}, m58031l = {41, 32}, m58032m = "invokeSuspend", m58033n = {"$this$consume$iv$iv", "$this$consume$iv$iv"}, m58034s = {"L$1", "L$1"})
@SourceDebugExtension({"SMAP\nCoroutineExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExtensions.kt\ncom/aliexpress/aer/webview/presentation/utils/CoroutineExtensionsKt$consume$1\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,36:1\n160#2:37\n94#2,3:38\n161#2,2:41\n101#2:43\n97#2,3:44\n94#2,3:47\n161#2,2:50\n101#2:52\n97#2,3:53\n*S KotlinDebug\n*F\n+ 1 CoroutineExtensions.kt\ncom/aliexpress/aer/webview/presentation/utils/CoroutineExtensionsKt$consume$1\n*L\n31#1:37\n31#1:38,3\n31#1:41,2\n31#1:43\n31#1:44,3\n31#1:47,3\n31#1:50,2\n31#1:52\n31#1:53,3\n*E\n"})
/* loaded from: classes4.dex */
public final class CoroutineExtensionsKt$consume$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $action;
    final /* synthetic */ InterfaceC18210g $this_consume;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoroutineExtensionsKt$consume$1(InterfaceC18210g interfaceC18210g, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super CoroutineExtensionsKt$consume$1> continuation) {
        super(2, continuation);
        this.$this_consume = interfaceC18210g;
        this.$action = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoroutineExtensionsKt$consume$1(this.$this_consume, this.$action, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        if (r5.invoke(r8, r7) == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:7:0x001a, B:18:0x0044, B:22:0x0056, B:24:0x005e, B:27:0x0071, B:14:0x0035, B:17:0x0040), top: B:36:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #1 {all -> 0x001f, blocks: (B:7:0x001a, B:18:0x0044, B:22:0x0056, B:24:0x005e, B:27:0x0071, B:14:0x0035, B:17:0x0040), top: B:36:0x0008 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006e -> B:8:0x001d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L39
            if (r1 == r3) goto L29
            if (r1 != r2) goto L21
            java.lang.Object r1 = r7.L$2
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r7.L$1
            kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
            java.lang.Object r5 = r7.L$0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L1f
        L1d:
            r8 = r5
            goto L44
        L1f:
            r8 = move-exception
            goto L7a
        L21:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L29:
            java.lang.Object r1 = r7.L$2
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r7.L$1
            kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
            java.lang.Object r5 = r7.L$0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L1f
            goto L56
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.channels.g r4 = r7.$this_consume
            kotlin.jvm.functions.Function2<java.lang.Object, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r8 = r7.$action
            kotlinx.coroutines.channels.ChannelIterator r1 = r4.iterator()     // Catch: java.lang.Throwable -> L1f
        L44:
            r7.L$0 = r8     // Catch: java.lang.Throwable -> L1f
            r7.L$1 = r4     // Catch: java.lang.Throwable -> L1f
            r7.L$2 = r1     // Catch: java.lang.Throwable -> L1f
            r7.label = r3     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r5 = r1.mo58464a(r7)     // Catch: java.lang.Throwable -> L1f
            if (r5 != r0) goto L53
            goto L70
        L53:
            r6 = r5
            r5 = r8
            r8 = r6
        L56:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L1f
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L1f
            if (r8 == 0) goto L71
            java.lang.Object r8 = r1.next()     // Catch: java.lang.Throwable -> L1f
            r7.L$0 = r5     // Catch: java.lang.Throwable -> L1f
            r7.L$1 = r4     // Catch: java.lang.Throwable -> L1f
            r7.L$2 = r1     // Catch: java.lang.Throwable -> L1f
            r7.label = r2     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r8 = r5.invoke(r8, r7)     // Catch: java.lang.Throwable -> L1f
            if (r8 != r0) goto L1d
        L70:
            return r0
        L71:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1f
            r8 = 0
            kotlinx.coroutines.channels.AbstractC18215l.m58575b(r4, r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L7a:
            throw r8     // Catch: java.lang.Throwable -> L7b
        L7b:
            r0 = move-exception
            kotlinx.coroutines.channels.AbstractC18215l.m58575b(r4, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.presentation.utils.CoroutineExtensionsKt$consume$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        InterfaceC18210g interfaceC18210g = this.$this_consume;
        Function2<Object, Continuation<? super Unit>, Object> function2 = this.$action;
        try {
            ChannelIterator it = interfaceC18210g.iterator();
            while (true) {
                InlineMarker.mark(3);
                InlineMarker.mark(0);
                Object objMo58464a = it.mo58464a(null);
                InlineMarker.mark(1);
                if (!((Boolean) objMo58464a).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    AbstractC18215l.m58575b(interfaceC18210g, null);
                    return Unit.INSTANCE;
                }
                Object next = it.next();
                InlineMarker.mark(3);
                function2.invoke(next, null);
                Unit unit2 = Unit.INSTANCE;
            }
        } finally {
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((CoroutineExtensionsKt$consume$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
