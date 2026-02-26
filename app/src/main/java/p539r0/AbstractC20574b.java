package p539r0;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.C1390g0;
import p634u2.InterfaceMenuItemC21973b;

/* renamed from: r0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC20574b {

    /* renamed from: a */
    public final Context f60622a;

    /* renamed from: b */
    public C1390g0 f60623b;

    /* renamed from: c */
    public C1390g0 f60624c;

    public AbstractC20574b(Context context) {
        this.f60622a = context;
    }

    /* renamed from: c */
    public final MenuItem m65776c(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC21973b)) {
            return menuItem;
        }
        InterfaceMenuItemC21973b interfaceMenuItemC21973b = (InterfaceMenuItemC21973b) menuItem;
        if (this.f60623b == null) {
            this.f60623b = new C1390g0();
        }
        MenuItem menuItem2 = (MenuItem) this.f60623b.get(interfaceMenuItemC21973b);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC20575c menuItemC20575c = new MenuItemC20575c(this.f60622a, interfaceMenuItemC21973b);
        this.f60623b.put(interfaceMenuItemC21973b, menuItemC20575c);
        return menuItemC20575c;
    }

    /* renamed from: e */
    public final void m65778e() {
        C1390g0 c1390g0 = this.f60623b;
        if (c1390g0 != null) {
            c1390g0.clear();
        }
        C1390g0 c1390g02 = this.f60624c;
        if (c1390g02 != null) {
            c1390g02.clear();
        }
    }

    /* renamed from: f */
    public final void m65779f(int i11) {
        if (this.f60623b == null) {
            return;
        }
        int i12 = 0;
        while (i12 < this.f60623b.size()) {
            if (((InterfaceMenuItemC21973b) this.f60623b.m5518f(i12)).getGroupId() == i11) {
                this.f60623b.mo5520h(i12);
                i12--;
            }
            i12++;
        }
    }

    /* renamed from: g */
    public final void m65780g(int i11) {
        if (this.f60623b == null) {
            return;
        }
        for (int i12 = 0; i12 < this.f60623b.size(); i12++) {
            if (((InterfaceMenuItemC21973b) this.f60623b.m5518f(i12)).getItemId() == i11) {
                this.f60623b.mo5520h(i12);
                return;
            }
        }
    }

    /* renamed from: d */
    public final SubMenu m65777d(SubMenu subMenu) {
        return subMenu;
    }
}
