package kotlinx.coroutines.channels;

import java.util.Collection;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* renamed from: kotlinx.coroutines.channels.l */
/* loaded from: classes6.dex */
public abstract class AbstractC18215l {
    /* renamed from: b */
    public static final void m58575b(ReceiveChannel receiveChannel, Throwable th2) {
        ChannelsKt__Channels_commonKt.m58501a(receiveChannel, th2);
    }

    /* renamed from: s */
    public static final Object m58592s(ReceiveChannel receiveChannel, InterfaceC18221r interfaceC18221r, Continuation continuation) {
        return ChannelsKt__DeprecatedKt.m58522s(receiveChannel, interfaceC18221r, continuation);
    }

    /* renamed from: t */
    public static final Object m58593t(ReceiveChannel receiveChannel, Collection collection, Continuation continuation) {
        return ChannelsKt__DeprecatedKt.m58523t(receiveChannel, collection, continuation);
    }

    /* renamed from: u */
    public static final Object m58594u(ReceiveChannel receiveChannel, Continuation continuation) {
        return ChannelsKt__Channels_commonKt.m58503c(receiveChannel, continuation);
    }

    /* renamed from: v */
    public static final Object m58595v(ReceiveChannel receiveChannel, Map map, Continuation continuation) {
        return ChannelsKt__DeprecatedKt.m58524u(receiveChannel, map, continuation);
    }

    /* renamed from: w */
    public static final Object m58596w(InterfaceC18221r interfaceC18221r, Object obj) {
        return ChannelsKt__ChannelsKt.m58500a(interfaceC18221r, obj);
    }
}
