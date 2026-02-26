package p503q0;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.collection.C1390g0;
import java.util.ArrayList;
import p503q0.AbstractC20332b;
import p539r0.MenuC20577e;
import p539r0.MenuItemC20575c;
import p634u2.InterfaceMenuC21972a;
import p634u2.InterfaceMenuItemC21973b;

/* renamed from: q0.f */
/* loaded from: classes3.dex */
public class C20336f extends ActionMode {

    /* renamed from: a */
    public final Context f59840a;

    /* renamed from: b */
    public final AbstractC20332b f59841b;

    /* renamed from: q0.f$a */
    public static class a implements AbstractC20332b.a {

        /* renamed from: a */
        public final ActionMode.Callback f59842a;

        /* renamed from: b */
        public final Context f59843b;

        /* renamed from: c */
        public final ArrayList f59844c = new ArrayList();

        /* renamed from: d */
        public final C1390g0 f59845d = new C1390g0();

        public a(Context context, ActionMode.Callback callback) {
            this.f59843b = context;
            this.f59842a = callback;
        }

        @Override // p503q0.AbstractC20332b.a
        /* renamed from: a */
        public boolean mo1479a(AbstractC20332b abstractC20332b, Menu menu) {
            return this.f59842a.onCreateActionMode(m65043e(abstractC20332b), m65044f(menu));
        }

        @Override // p503q0.AbstractC20332b.a
        /* renamed from: b */
        public boolean mo1480b(AbstractC20332b abstractC20332b, Menu menu) {
            return this.f59842a.onPrepareActionMode(m65043e(abstractC20332b), m65044f(menu));
        }

        @Override // p503q0.AbstractC20332b.a
        /* renamed from: c */
        public boolean mo1481c(AbstractC20332b abstractC20332b, MenuItem menuItem) {
            return this.f59842a.onActionItemClicked(m65043e(abstractC20332b), new MenuItemC20575c(this.f59843b, (InterfaceMenuItemC21973b) menuItem));
        }

        @Override // p503q0.AbstractC20332b.a
        /* renamed from: d */
        public void mo1482d(AbstractC20332b abstractC20332b) {
            this.f59842a.onDestroyActionMode(m65043e(abstractC20332b));
        }

        /* renamed from: e */
        public ActionMode m65043e(AbstractC20332b abstractC20332b) {
            int size = this.f59844c.size();
            for (int i11 = 0; i11 < size; i11++) {
                C20336f c20336f = (C20336f) this.f59844c.get(i11);
                if (c20336f != null && c20336f.f59841b == abstractC20332b) {
                    return c20336f;
                }
            }
            C20336f c20336f2 = new C20336f(this.f59843b, abstractC20332b);
            this.f59844c.add(c20336f2);
            return c20336f2;
        }

        /* renamed from: f */
        public final Menu m65044f(Menu menu) {
            Menu menu2 = (Menu) this.f59845d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuC20577e menuC20577e = new MenuC20577e(this.f59843b, (InterfaceMenuC21972a) menu);
            this.f59845d.put(menu, menuC20577e);
            return menuC20577e;
        }
    }

    public C20336f(Context context, AbstractC20332b abstractC20332b) {
        this.f59840a = context;
        this.f59841b = abstractC20332b;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f59841b.mo1616c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f59841b.mo1617d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC20577e(this.f59840a, (InterfaceMenuC21972a) this.f59841b.mo1618e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f59841b.mo1619f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f59841b.mo1620g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f59841b.m65034h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f59841b.mo1621i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f59841b.m65035j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f59841b.mo1622k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f59841b.mo1623l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f59841b.mo1624m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f59841b.mo1626o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f59841b.m65036p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f59841b.mo1628r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z11) {
        this.f59841b.mo1629s(z11);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i11) {
        this.f59841b.mo1625n(i11);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i11) {
        this.f59841b.mo1627q(i11);
    }
}
