package androidx.view;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: androidx.lifecycle.o0 */
/* loaded from: classes.dex */
public abstract class AbstractC2165o0 {

    /* renamed from: a */
    public final Map f7853a = new HashMap();

    /* renamed from: b */
    public final Set f7854b = new LinkedHashSet();

    /* renamed from: c */
    public volatile boolean f7855c = false;

    /* renamed from: N */
    public static void m10397N(Object obj) throws IOException {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    /* renamed from: M */
    final void m10398M() {
        this.f7855c = true;
        Map map = this.f7853a;
        if (map != null) {
            synchronized (map) {
                try {
                    Iterator it = this.f7853a.values().iterator();
                    while (it.hasNext()) {
                        m10397N(it.next());
                    }
                } finally {
                }
            }
        }
        Set set = this.f7854b;
        if (set != null) {
            synchronized (set) {
                try {
                    Iterator it2 = this.f7854b.iterator();
                    while (it2.hasNext()) {
                        m10397N((Closeable) it2.next());
                    }
                } finally {
                }
            }
        }
        mo9939P();
    }

    /* renamed from: O */
    public Object m10399O(String str) {
        Object obj;
        Map map = this.f7853a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            obj = this.f7853a.get(str);
        }
        return obj;
    }

    /* renamed from: P */
    public void mo9939P() {
    }

    /* renamed from: Q */
    public Object m10400Q(String str, Object obj) throws IOException {
        Object obj2;
        synchronized (this.f7853a) {
            try {
                obj2 = this.f7853a.get(str);
                if (obj2 == null) {
                    this.f7853a.put(str, obj);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (obj2 != null) {
            obj = obj2;
        }
        if (this.f7855c) {
            m10397N(obj);
        }
        return obj;
    }
}
