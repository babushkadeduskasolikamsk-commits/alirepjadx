package b00;

import android.os.Looper;
import b00.C3170k;
import d00.AbstractC13910m;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: b00.l */
/* loaded from: classes5.dex */
public class C3174l {

    /* renamed from: a */
    public final Set f11465a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: a */
    public static C3170k m14749a(Object obj, Looper looper, String str) {
        AbstractC13910m.m49336m(obj, "Listener must not be null");
        AbstractC13910m.m49336m(looper, "Looper must not be null");
        AbstractC13910m.m49336m(str, "Listener type must not be null");
        return new C3170k(looper, obj, str);
    }

    /* renamed from: b */
    public static C3170k.a m14750b(Object obj, String str) {
        AbstractC13910m.m49336m(obj, "Listener must not be null");
        AbstractC13910m.m49336m(str, "Listener type must not be null");
        AbstractC13910m.m49330g(str, "Listener type must not be empty");
        return new C3170k.a(obj, str);
    }

    /* renamed from: c */
    public final void m14751c() {
        Set set = this.f11465a;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C3170k) it.next()).m14734a();
        }
        set.clear();
    }
}
