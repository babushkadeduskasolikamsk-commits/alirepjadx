package kw;

import com.fusion.C8775g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* renamed from: kw.b */
/* loaded from: classes.dex */
public final class C18792b {

    /* renamed from: a */
    public List f54421a = new ArrayList();

    /* renamed from: b */
    public final void m60467b(InterfaceC18791a interfaceC18791a) {
        if (interfaceC18791a != null) {
            this.f54421a.add(interfaceC18791a);
        }
    }

    /* renamed from: c */
    public final List m60468c() {
        List list = this.f54421a;
        this.f54421a = new ArrayList();
        return list;
    }

    /* renamed from: d */
    public final void m60469d() {
        C8775g c8775gM32936b = C8775g.f27107e.m32936b(false);
        try {
            Iterator it = m60468c().iterator();
            while (it.hasNext()) {
                ((InterfaceC18791a) it.next()).mo32434a();
            }
            Unit unit = Unit.INSTANCE;
            c8775gM32936b.m32932f();
            c8775gM32936b.m32930a();
        } catch (Throwable th2) {
            c8775gM32936b.m32930a();
            throw th2;
        }
    }
}
