package bz;

import com.google.android.datatransport.Priority;
import p233fz.AbstractC14656a;
import p797yy.InterfaceC23276h;

/* renamed from: bz.l */
/* loaded from: classes3.dex */
public abstract class AbstractC3481l {
    /* renamed from: a */
    public static void m15436a(InterfaceC23276h interfaceC23276h, Priority priority) {
        if (!(interfaceC23276h instanceof C3488s)) {
            AbstractC14656a.m51656g("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", interfaceC23276h);
        } else {
            C3490u.m15450c().m15454e().m55907l(((C3488s) interfaceC23276h).m15448d().m15442f(priority), 1);
        }
    }
}
