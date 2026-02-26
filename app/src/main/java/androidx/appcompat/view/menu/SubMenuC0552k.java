package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C0545d;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: androidx.appcompat.view.menu.k */
/* loaded from: classes3.dex */
public class SubMenuC0552k extends C0545d implements SubMenu {

    /* renamed from: B */
    public C0545d f1803B;

    /* renamed from: C */
    public C0547f f1804C;

    public SubMenuC0552k(Context context, C0545d c0545d, C0547f c0547f) {
        super(context);
        this.f1803B = c0545d;
        this.f1804C = c0547f;
    }

    @Override // androidx.appcompat.view.menu.C0545d
    /* renamed from: F */
    public C0545d mo1704F() {
        return this.f1803B.mo1704F();
    }

    @Override // androidx.appcompat.view.menu.C0545d
    /* renamed from: I */
    public boolean mo1707I() {
        return this.f1803B.mo1707I();
    }

    @Override // androidx.appcompat.view.menu.C0545d
    /* renamed from: J */
    public boolean mo1708J() {
        return this.f1803B.mo1708J();
    }

    @Override // androidx.appcompat.view.menu.C0545d
    /* renamed from: K */
    public boolean mo1709K() {
        return this.f1803B.mo1709K();
    }

    @Override // androidx.appcompat.view.menu.C0545d
    /* renamed from: W */
    public void mo1721W(C0545d.a aVar) {
        this.f1803B.mo1721W(aVar);
    }

    @Override // androidx.appcompat.view.menu.C0545d
    /* renamed from: f */
    public boolean mo1735f(C0547f c0547f) {
        return this.f1803B.mo1735f(c0547f);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f1804C;
    }

    @Override // androidx.appcompat.view.menu.C0545d
    /* renamed from: h */
    public boolean mo1739h(C0545d c0545d, MenuItem menuItem) {
        return super.mo1739h(c0545d, menuItem) || this.f1803B.mo1739h(c0545d, menuItem);
    }

    /* renamed from: j0 */
    public Menu m1804j0() {
        return this.f1803B;
    }

    @Override // androidx.appcompat.view.menu.C0545d
    /* renamed from: m */
    public boolean mo1746m(C0547f c0547f) {
        return this.f1803B.mo1746m(c0547f);
    }

    @Override // androidx.appcompat.view.menu.C0545d, android.view.Menu
    public void setGroupDividerEnabled(boolean z11) {
        this.f1803B.setGroupDividerEnabled(z11);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m1726a0(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m1732d0(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m1734e0(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f1804C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.C0545d, android.view.Menu
    public void setQwertyMode(boolean z11) {
        this.f1803B.setQwertyMode(z11);
    }

    @Override // androidx.appcompat.view.menu.C0545d
    /* renamed from: v */
    public String mo1754v() {
        C0547f c0547f = this.f1804C;
        int itemId = c0547f != null ? c0547f.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo1754v() + StringUtils.PROCESS_POSTFIX_DELIMITER + itemId;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i11) {
        return (SubMenu) super.m1724Z(i11);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i11) {
        return (SubMenu) super.m1730c0(i11);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i11) {
        this.f1804C.setIcon(i11);
        return this;
    }
}
