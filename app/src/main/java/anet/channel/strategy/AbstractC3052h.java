package anet.channel.strategy;

/* renamed from: anet.channel.strategy.h */
/* loaded from: classes.dex */
public abstract class AbstractC3052h {

    /* renamed from: a */
    public static volatile InterfaceC3048d f11122a;

    /* renamed from: a */
    public static InterfaceC3048d m14339a() {
        if (f11122a == null) {
            synchronized (AbstractC3052h.class) {
                try {
                    if (f11122a == null) {
                        f11122a = new C3053i();
                    }
                } finally {
                }
            }
        }
        return f11122a;
    }
}
