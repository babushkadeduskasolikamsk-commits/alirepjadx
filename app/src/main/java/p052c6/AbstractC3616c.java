package p052c6;

import anet.channel.util.ALog;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: c6.c */
/* loaded from: classes.dex */
public abstract class AbstractC3616c {

    /* renamed from: a */
    public static final CopyOnWriteArrayList f12429a = new CopyOnWriteArrayList();

    /* renamed from: a */
    public static void m15750a(InterfaceC3615b interfaceC3615b) {
        CopyOnWriteArrayList copyOnWriteArrayList = f12429a;
        if (copyOnWriteArrayList.contains(interfaceC3615b)) {
            return;
        }
        copyOnWriteArrayList.add(interfaceC3615b);
        ALog.m14360f("anet.InterceptorManager", "[addInterceptor]", null, "interceptors", copyOnWriteArrayList.toString());
    }

    /* renamed from: b */
    public static InterfaceC3615b m15751b(int i11) {
        return (InterfaceC3615b) f12429a.get(i11);
    }

    /* renamed from: c */
    public static int m15752c() {
        return f12429a.size();
    }
}
