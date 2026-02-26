package eh0;

import java.util.Hashtable;
import ru.mail.libverify.p571g.C21127a;
import ru.mail.libverify.p576k.C21148k;

/* renamed from: eh0.d */
/* loaded from: classes6.dex */
public final class C14257d {

    /* renamed from: a */
    public Hashtable f42094a = new Hashtable();

    /* renamed from: a */
    public final synchronized Boolean m50338a(String str, C21127a c21127a, C21148k.c cVar) {
        Hashtable hashtable;
        try {
            if (this.f42094a.containsKey(str)) {
                hashtable = (Hashtable) this.f42094a.get(str);
            } else {
                hashtable = new Hashtable();
                this.f42094a.put(str, hashtable);
            }
            if (!hashtable.containsKey(c21127a)) {
                hashtable.put(c21127a, cVar);
                return Boolean.FALSE;
            }
            if (cVar == ((C21148k.c) hashtable.get(c21127a))) {
                hashtable.put(c21127a, cVar);
                return Boolean.FALSE;
            }
            hashtable.remove(c21127a);
            return Boolean.TRUE;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public final synchronized void m50339b(String str) {
        if (this.f42094a.containsKey(str)) {
            this.f42094a.remove(str);
        }
    }
}
