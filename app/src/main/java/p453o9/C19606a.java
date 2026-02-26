package p453o9;

import com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder;
import java.util.HashMap;
import java.util.Map;

/* renamed from: o9.a */
/* loaded from: classes.dex */
public class C19606a {

    /* renamed from: b */
    public static C19606a f57527b = new C19606a();

    /* renamed from: a */
    public Map f57528a = new HashMap();

    /* renamed from: a */
    public static C19606a m62617a() {
        return f57527b;
    }

    /* renamed from: b */
    public final synchronized C19608c m62618b(Class cls) {
        C19608c c19608c;
        c19608c = (C19608c) this.f57528a.get(cls);
        if (c19608c == null) {
            c19608c = new C19608c();
            this.f57528a.put(cls, c19608c);
        }
        return c19608c;
    }

    /* renamed from: c */
    public void m62619c(InterfaceC19607b interfaceC19607b) {
        if (interfaceC19607b != null) {
            m62618b(interfaceC19607b.getClass()).m62621a(interfaceC19607b);
        }
    }

    /* renamed from: d */
    public InterfaceC19607b m62620d(Class cls, Object... objArr) {
        InterfaceC19607b interfaceC19607bM62622b = m62618b(cls).m62622b();
        if (interfaceC19607bM62622b == null) {
            try {
                interfaceC19607bM62622b = (InterfaceC19607b) cls.newInstance();
            } catch (Exception e11) {
                ExceptionEventBuilder.m17861a(ExceptionEventBuilder.ExceptionType.AP, e11);
            }
        }
        if (interfaceC19607bM62622b != null) {
            interfaceC19607bM62622b.fill(objArr);
        }
        return interfaceC19607bM62622b;
    }
}
