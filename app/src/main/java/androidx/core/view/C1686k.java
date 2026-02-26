package androidx.core.view;

import android.support.v4.media.AbstractC0272a;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: androidx.core.view.k */
/* loaded from: classes.dex */
public class C1686k {

    /* renamed from: a */
    public final Runnable f6413a;

    /* renamed from: b */
    public final CopyOnWriteArrayList f6414b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public final Map f6415c = new HashMap();

    public C1686k(Runnable runnable) {
        this.f6413a = runnable;
    }

    /* renamed from: a */
    public void m7637a(InterfaceC1692n interfaceC1692n) {
        this.f6414b.add(interfaceC1692n);
        this.f6413a.run();
    }

    /* renamed from: b */
    public void m7638b(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f6414b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1692n) it.next()).mo7667d(menu, menuInflater);
        }
    }

    /* renamed from: c */
    public void m7639c(Menu menu) {
        Iterator it = this.f6414b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1692n) it.next()).mo7664a(menu);
        }
    }

    /* renamed from: d */
    public boolean m7640d(MenuItem menuItem) {
        Iterator it = this.f6414b.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1692n) it.next()).mo7666c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public void m7641e(Menu menu) {
        Iterator it = this.f6414b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1692n) it.next()).mo7665b(menu);
        }
    }

    /* renamed from: f */
    public void m7642f(InterfaceC1692n interfaceC1692n) {
        this.f6414b.remove(interfaceC1692n);
        AbstractC0272a.m854a(this.f6415c.remove(interfaceC1692n));
        this.f6413a.run();
    }
}
