package p667v4;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: v4.z */
/* loaded from: classes.dex */
public interface InterfaceC22392z {

    /* renamed from: v4.z$a */
    public static final class a {
        /* renamed from: a */
        public static void m71378a(InterfaceC22392z interfaceC22392z, String id2, Set tags) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(tags, "tags");
            Iterator it = tags.iterator();
            while (it.hasNext()) {
                interfaceC22392z.mo71284c(new C22391y((String) it.next(), id2));
            }
        }
    }

    /* renamed from: a */
    List mo71282a(String str);

    /* renamed from: b */
    void mo71283b(String str);

    /* renamed from: c */
    void mo71284c(C22391y c22391y);

    /* renamed from: d */
    void mo71285d(String str, Set set);
}
