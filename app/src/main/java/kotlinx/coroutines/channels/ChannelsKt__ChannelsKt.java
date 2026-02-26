package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlinx.coroutines.AbstractC18384i;
import kotlinx.coroutines.channels.C18213j;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class ChannelsKt__ChannelsKt {
    /* renamed from: a */
    public static final Object m58500a(InterfaceC18221r interfaceC18221r, Object obj) {
        Object objMo58426f = interfaceC18221r.mo58426f(obj);
        if (objMo58426f instanceof C18213j.c) {
            return ((C18213j) AbstractC18384i.m58950b(null, new ChannelsKt__ChannelsKt$trySendBlocking$2(interfaceC18221r, obj, null), 1, null)).m58556k();
        }
        return C18213j.f53365b.m58559c(Unit.INSTANCE);
    }
}
