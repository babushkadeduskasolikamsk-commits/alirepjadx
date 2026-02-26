package p047c1;

import androidx.camera.camera2.internal.InterfaceC0810h4;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.core.impl.C1034g2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: c1.h */
/* loaded from: classes3.dex */
public class C3508h {

    /* renamed from: a */
    public final CaptureSessionOnClosedNotCalledQuirk f12177a;

    /* renamed from: c1.h$a */
    public interface a {
        /* renamed from: a */
        void mo3228a(InterfaceC0810h4 interfaceC0810h4);
    }

    public C3508h(C1034g2 c1034g2) {
        this.f12177a = (CaptureSessionOnClosedNotCalledQuirk) c1034g2.m4100b(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    /* renamed from: a */
    public final void m15473a(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC0810h4 interfaceC0810h4 = (InterfaceC0810h4) it.next();
            interfaceC0810h4.mo3163c().mo3179q(interfaceC0810h4);
        }
    }

    /* renamed from: b */
    public final void m15474b(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC0810h4 interfaceC0810h4 = (InterfaceC0810h4) it.next();
            interfaceC0810h4.mo3163c().mo2724r(interfaceC0810h4);
        }
    }

    /* renamed from: c */
    public void m15475c(InterfaceC0810h4 interfaceC0810h4, List list, List list2, a aVar) {
        InterfaceC0810h4 interfaceC0810h42;
        InterfaceC0810h4 interfaceC0810h43;
        if (m15476d()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = list.iterator();
            while (it.hasNext() && (interfaceC0810h43 = (InterfaceC0810h4) it.next()) != interfaceC0810h4) {
                linkedHashSet.add(interfaceC0810h43);
            }
            m15474b(linkedHashSet);
        }
        aVar.mo3228a(interfaceC0810h4);
        if (m15476d()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator it2 = list2.iterator();
            while (it2.hasNext() && (interfaceC0810h42 = (InterfaceC0810h4) it2.next()) != interfaceC0810h4) {
                linkedHashSet2.add(interfaceC0810h42);
            }
            m15473a(linkedHashSet2);
        }
    }

    /* renamed from: d */
    public boolean m15476d() {
        return this.f12177a != null;
    }
}
