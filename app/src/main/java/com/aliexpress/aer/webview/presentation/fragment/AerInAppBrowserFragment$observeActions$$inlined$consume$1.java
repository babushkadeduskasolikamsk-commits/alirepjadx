package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.channels.InterfaceC18210g;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V", "com/aliexpress/aer/webview/presentation/utils/CoroutineExtensionsKt$consume$1"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$observeActions$$inlined$consume$1", m58029f = "AerInAppBrowserFragment.kt", m58030i = {0}, m58031l = {41}, m58032m = "invokeSuspend", m58033n = {"$this$consume$iv$iv"}, m58034s = {"L$0"})
@SourceDebugExtension({"SMAP\nCoroutineExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExtensions.kt\ncom/aliexpress/aer/webview/presentation/utils/CoroutineExtensionsKt$consume$1\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n+ 3 AerInAppBrowserFragment.kt\ncom/aliexpress/aer/webview/presentation/fragment/AerInAppBrowserFragment\n*L\n1#1,36:1\n160#2:37\n94#2,3:38\n161#2:41\n162#2:78\n101#2:79\n97#2,3:80\n383#3,36:42\n*S KotlinDebug\n*F\n+ 1 CoroutineExtensions.kt\ncom/aliexpress/aer/webview/presentation/utils/CoroutineExtensionsKt$consume$1\n*L\n31#1:37\n31#1:38,3\n31#1:41\n31#1:78\n31#1:79\n31#1:80,3\n*E\n"})
/* loaded from: classes4.dex */
public final class AerInAppBrowserFragment$observeActions$$inlined$consume$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC18210g $this_consume;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AerInAppBrowserFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerInAppBrowserFragment$observeActions$$inlined$consume$1(InterfaceC18210g interfaceC18210g, Continuation continuation, AerInAppBrowserFragment aerInAppBrowserFragment) {
        super(2, continuation);
        this.$this_consume = interfaceC18210g;
        this.this$0 = aerInAppBrowserFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AerInAppBrowserFragment$observeActions$$inlined$consume$1(this.$this_consume, continuation, this.this$0);
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x021f: INVOKE (r3 I:kotlinx.coroutines.channels.ReceiveChannel), (r8 I:java.lang.Throwable) STATIC call: kotlinx.coroutines.channels.l.b(kotlinx.coroutines.channels.ReceiveChannel, java.lang.Throwable):void A[MD:(kotlinx.coroutines.channels.ReceiveChannel, java.lang.Throwable):void (m)] (LINE:544), block:B:100:0x021f */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:17:0x0039, B:19:0x0041, B:21:0x004f, B:14:0x002c, B:22:0x0055, B:24:0x005d, B:25:0x0063, B:27:0x006b, B:28:0x0071, B:30:0x0079, B:32:0x0081, B:33:0x0085, B:35:0x008d, B:36:0x0093, B:38:0x009b, B:39:0x00a1, B:41:0x00a5, B:42:0x00b2, B:44:0x00b6, B:45:0x00c3, B:47:0x00c7, B:48:0x00db, B:50:0x00df, B:51:0x00fa, B:53:0x00fe, B:54:0x010b, B:56:0x010f, B:57:0x011c, B:59:0x0120, B:60:0x012d, B:62:0x0131, B:63:0x013e, B:65:0x0142, B:66:0x014f, B:68:0x0153, B:69:0x0160, B:71:0x0164, B:72:0x0171, B:74:0x0175, B:75:0x0190, B:77:0x0198, B:78:0x019f, B:80:0x01a7, B:81:0x01b2, B:83:0x01b6, B:84:0x01ce, B:86:0x01d2, B:87:0x01e3, B:89:0x01e7, B:90:0x01ff, B:92:0x0207, B:93:0x020e, B:94:0x0213, B:95:0x0214, B:13:0x0027), top: B:102:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0214 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:17:0x0039, B:19:0x0041, B:21:0x004f, B:14:0x002c, B:22:0x0055, B:24:0x005d, B:25:0x0063, B:27:0x006b, B:28:0x0071, B:30:0x0079, B:32:0x0081, B:33:0x0085, B:35:0x008d, B:36:0x0093, B:38:0x009b, B:39:0x00a1, B:41:0x00a5, B:42:0x00b2, B:44:0x00b6, B:45:0x00c3, B:47:0x00c7, B:48:0x00db, B:50:0x00df, B:51:0x00fa, B:53:0x00fe, B:54:0x010b, B:56:0x010f, B:57:0x011c, B:59:0x0120, B:60:0x012d, B:62:0x0131, B:63:0x013e, B:65:0x0142, B:66:0x014f, B:68:0x0153, B:69:0x0160, B:71:0x0164, B:72:0x0171, B:74:0x0175, B:75:0x0190, B:77:0x0198, B:78:0x019f, B:80:0x01a7, B:81:0x01b2, B:83:0x01b6, B:84:0x01ce, B:86:0x01d2, B:87:0x01e3, B:89:0x01e7, B:90:0x01ff, B:92:0x0207, B:93:0x020e, B:94:0x0213, B:95:0x0214, B:13:0x0027), top: B:102:0x0007 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0036 -> B:17:0x0039). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment$observeActions$$inlined$consume$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AerInAppBrowserFragment$observeActions$$inlined$consume$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
