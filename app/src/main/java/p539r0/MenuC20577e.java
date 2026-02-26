package p539r0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p634u2.InterfaceMenuC21972a;

/* renamed from: r0.e */
/* loaded from: classes3.dex */
public class MenuC20577e extends AbstractC20574b implements Menu {

    /* renamed from: d */
    public final InterfaceMenuC21972a f60636d;

    public MenuC20577e(Context context, InterfaceMenuC21972a interfaceMenuC21972a) {
        super(context);
        if (interfaceMenuC21972a == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f60636d = interfaceMenuC21972a;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m65776c(this.f60636d.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i11, int i12, int i13, ComponentName componentName, Intent[] intentArr, Intent intent, int i14, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f60636d.addIntentOptions(i11, i12, i13, componentName, intentArr, intent, i14, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i15 = 0; i15 < length; i15++) {
                menuItemArr[i15] = m65776c(menuItemArr2[i15]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return m65777d(this.f60636d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        m65778e();
        this.f60636d.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f60636d.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i11) {
        return m65776c(this.f60636d.findItem(i11));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i11) {
        return m65776c(this.f60636d.getItem(i11));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f60636d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i11, KeyEvent keyEvent) {
        return this.f60636d.isShortcutKey(i11, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i11, int i12) {
        return this.f60636d.performIdentifierAction(i11, i12);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i11, KeyEvent keyEvent, int i12) {
        return this.f60636d.performShortcut(i11, keyEvent, i12);
    }

    @Override // android.view.Menu
    public void removeGroup(int i11) {
        m65779f(i11);
        this.f60636d.removeGroup(i11);
    }

    @Override // android.view.Menu
    public void removeItem(int i11) {
        m65780g(i11);
        this.f60636d.removeItem(i11);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i11, boolean z11, boolean z12) {
        this.f60636d.setGroupCheckable(i11, z11, z12);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i11, boolean z11) {
        this.f60636d.setGroupEnabled(i11, z11);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i11, boolean z11) {
        this.f60636d.setGroupVisible(i11, z11);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z11) {
        this.f60636d.setQwertyMode(z11);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f60636d.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i11) {
        return m65776c(this.f60636d.add(i11));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11) {
        return m65777d(this.f60636d.addSubMenu(i11));
    }

    @Override // android.view.Menu
    public MenuItem add(int i11, int i12, int i13, CharSequence charSequence) {
        return m65776c(this.f60636d.add(i11, i12, i13, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11, int i12, int i13, CharSequence charSequence) {
        return m65777d(this.f60636d.addSubMenu(i11, i12, i13, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i11, int i12, int i13, int i14) {
        return m65776c(this.f60636d.add(i11, i12, i13, i14));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11, int i12, int i13, int i14) {
        return m65777d(this.f60636d.addSubMenu(i11, i12, i13, i14));
    }
}
