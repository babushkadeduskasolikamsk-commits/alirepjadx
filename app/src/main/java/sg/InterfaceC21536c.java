package sg;

import android.net.Uri;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import sg.InterfaceC21536c;

/* renamed from: sg.c */
/* loaded from: classes4.dex */
public interface InterfaceC21536c {

    /* renamed from: sg.c$a */
    public static abstract class a {
        /* renamed from: e */
        public static final void m69129e(a aVar, String str) {
            Iterator it = aVar.mo69130b().iterator();
            while (it.hasNext()) {
                ((InterfaceC5178m) it.next()).mo21105a(str);
            }
        }

        /* renamed from: b */
        public abstract List mo69130b();

        /* renamed from: c */
        public abstract a mo69131c(InterfaceC5178m interfaceC5178m);

        /* renamed from: d */
        public final InterfaceC5178m m69132d() {
            boolean zIsEmpty = mo69130b().isEmpty();
            if (zIsEmpty) {
                return null;
            }
            if (zIsEmpty) {
                throw new NoWhenBranchMatchedException();
            }
            return new InterfaceC5178m() { // from class: sg.b
                @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m
                /* renamed from: a */
                public final void mo21105a(String str) {
                    InterfaceC21536c.a.m69129e(this.f63828a, str);
                }
            };
        }
    }

    /* renamed from: a */
    boolean mo69127a(Uri uri, Map map, InterfaceC5141d interfaceC5141d, a aVar);
}
