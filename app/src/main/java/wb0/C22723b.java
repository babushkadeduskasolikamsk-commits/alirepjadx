package wb0;

import android.support.v4.media.AbstractC0272a;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import ya0.AbstractC23171c;

/* renamed from: wb0.b */
/* loaded from: classes6.dex */
public class C22723b {

    /* renamed from: a */
    public static Set f67523a = new CopyOnWriteArraySet();

    /* renamed from: b */
    public static C22723b f67524b;

    /* renamed from: a */
    public static C22723b m72335a() {
        if (f67524b == null) {
            synchronized (C22723b.class) {
                try {
                    if (f67524b == null) {
                        f67524b = new C22723b();
                    }
                } finally {
                }
            }
        }
        return f67524b;
    }

    /* renamed from: b */
    public void m72336b(String str) {
        if (AbstractC23171c.m73456c(str)) {
            return;
        }
        new C22722a(str);
        Iterator it = f67523a.iterator();
        while (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            try {
                throw null;
            } catch (Throwable unused) {
            }
        }
    }
}
