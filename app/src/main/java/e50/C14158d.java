package e50;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: e50.d */
/* loaded from: classes.dex */
public class C14158d {

    /* renamed from: b */
    public static volatile C14158d f41850b;

    /* renamed from: a */
    public final Set f41851a = new HashSet();

    /* renamed from: a */
    public static C14158d m50091a() {
        C14158d c14158d;
        C14158d c14158d2 = f41850b;
        if (c14158d2 != null) {
            return c14158d2;
        }
        synchronized (C14158d.class) {
            try {
                c14158d = f41850b;
                if (c14158d == null) {
                    c14158d = new C14158d();
                    f41850b = c14158d;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c14158d;
    }

    /* renamed from: b */
    public Set m50092b() {
        Set setUnmodifiableSet;
        synchronized (this.f41851a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f41851a);
        }
        return setUnmodifiableSet;
    }
}
