package mu;

import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import java.lang.ref.SoftReference;

/* renamed from: mu.e */
/* loaded from: classes.dex */
public class C19241e {

    /* renamed from: a */
    public SoftReference f56317a;

    /* renamed from: b */
    public EventType f56318b;

    public C19241e(InterfaceC8163a interfaceC8163a, EventType eventType) {
        this.f56317a = new SoftReference(interfaceC8163a);
        this.f56318b = eventType;
    }

    /* renamed from: a */
    public static C19241e m61735a(InterfaceC8163a interfaceC8163a, EventType eventType) {
        return new C19241e(interfaceC8163a, eventType);
    }

    /* renamed from: b */
    public EventType m61736b() {
        return this.f56318b;
    }

    /* renamed from: c */
    public InterfaceC8163a m61737c() {
        SoftReference softReference = this.f56317a;
        if (softReference != null) {
            return (InterfaceC8163a) softReference.get();
        }
        return null;
    }
}
