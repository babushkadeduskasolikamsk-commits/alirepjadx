package p539r0;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.view.AbstractC1668b;
import p613t2.AbstractC21672a;
import p634u2.InterfaceMenuItemC21973b;

/* renamed from: r0.a */
/* loaded from: classes3.dex */
public class C20573a implements InterfaceMenuItemC21973b {

    /* renamed from: a */
    public final int f60602a;

    /* renamed from: b */
    public final int f60603b;

    /* renamed from: c */
    public final int f60604c;

    /* renamed from: d */
    public CharSequence f60605d;

    /* renamed from: e */
    public CharSequence f60606e;

    /* renamed from: f */
    public Intent f60607f;

    /* renamed from: g */
    public char f60608g;

    /* renamed from: i */
    public char f60610i;

    /* renamed from: k */
    public Drawable f60612k;

    /* renamed from: l */
    public Context f60613l;

    /* renamed from: m */
    public MenuItem.OnMenuItemClickListener f60614m;

    /* renamed from: n */
    public CharSequence f60615n;

    /* renamed from: o */
    public CharSequence f60616o;

    /* renamed from: h */
    public int f60609h = 4096;

    /* renamed from: j */
    public int f60611j = 4096;

    /* renamed from: p */
    public ColorStateList f60617p = null;

    /* renamed from: q */
    public PorterDuff.Mode f60618q = null;

    /* renamed from: r */
    public boolean f60619r = false;

    /* renamed from: s */
    public boolean f60620s = false;

    /* renamed from: t */
    public int f60621t = 16;

    public C20573a(Context context, int i11, int i12, int i13, int i14, CharSequence charSequence) {
        this.f60613l = context;
        this.f60602a = i12;
        this.f60603b = i11;
        this.f60604c = i14;
        this.f60605d = charSequence;
    }

    @Override // p634u2.InterfaceMenuItemC21973b
    /* renamed from: a */
    public AbstractC1668b mo1764a() {
        return null;
    }

    @Override // p634u2.InterfaceMenuItemC21973b
    /* renamed from: b */
    public InterfaceMenuItemC21973b mo1765b(AbstractC1668b abstractC1668b) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: c */
    public final void m65772c() {
        Drawable drawable = this.f60612k;
        if (drawable != null) {
            if (this.f60619r || this.f60620s) {
                Drawable drawableM69447r = AbstractC21672a.m69447r(drawable);
                this.f60612k = drawableM69447r;
                Drawable drawableMutate = drawableM69447r.mutate();
                this.f60612k = drawableMutate;
                if (this.f60619r) {
                    AbstractC21672a.m69444o(drawableMutate, this.f60617p);
                }
                if (this.f60620s) {
                    AbstractC21672a.m69445p(this.f60612k, this.f60618q);
                }
            }
        }
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC21973b setActionView(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC21973b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC21973b setShowAsActionFlags(int i11) {
        setShowAsAction(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f60611j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f60610i;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f60615n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f60603b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f60612k;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f60617p;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f60618q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f60607f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f60602a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f60609h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f60608g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f60604c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f60605d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f60606e;
        return charSequence != null ? charSequence : this.f60605d;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f60616o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f60621t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f60621t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f60621t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f60621t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c11) {
        this.f60610i = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z11) {
        this.f60621t = (z11 ? 1 : 0) | (this.f60621t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z11) {
        this.f60621t = (z11 ? 2 : 0) | (this.f60621t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z11) {
        this.f60621t = (z11 ? 16 : 0) | (this.f60621t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f60612k = drawable;
        m65772c();
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f60617p = colorStateList;
        this.f60619r = true;
        m65772c();
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f60618q = mode;
        this.f60620s = true;
        m65772c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f60607f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c11) {
        this.f60608g = c11;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f60614m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c11, char c12) {
        this.f60608g = c11;
        this.f60610i = Character.toLowerCase(c12);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f60605d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f60606e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z11) {
        this.f60621t = (this.f60621t & 8) | (z11 ? 0 : 8);
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c11, int i11) {
        this.f60610i = Character.toLowerCase(c11);
        this.f60611j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC21973b setContentDescription(CharSequence charSequence) {
        this.f60615n = charSequence;
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c11, int i11) {
        this.f60608g = c11;
        this.f60609h = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i11) {
        this.f60605d = this.f60613l.getResources().getString(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC21973b setTooltipText(CharSequence charSequence) {
        this.f60616o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i11) {
        this.f60612k = ContextCompat.m6903g(this.f60613l, i11);
        m65772c();
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public MenuItem setShortcut(char c11, char c12, int i11, int i12) {
        this.f60608g = c11;
        this.f60609h = KeyEvent.normalizeMetaState(i11);
        this.f60610i = Character.toLowerCase(c12);
        this.f60611j = KeyEvent.normalizeMetaState(i12);
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public void setShowAsAction(int i11) {
    }
}
