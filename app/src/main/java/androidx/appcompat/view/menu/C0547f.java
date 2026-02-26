package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.InterfaceC0550i;
import androidx.core.view.AbstractC1668b;
import p378l0.AbstractC18822h;
import p404m0.AbstractC19008a;
import p613t2.AbstractC21672a;
import p634u2.InterfaceMenuItemC21973b;

/* renamed from: androidx.appcompat.view.menu.f */
/* loaded from: classes.dex */
public final class C0547f implements InterfaceMenuItemC21973b {

    /* renamed from: A */
    public View f1735A;

    /* renamed from: B */
    public AbstractC1668b f1736B;

    /* renamed from: C */
    public MenuItem.OnActionExpandListener f1737C;

    /* renamed from: E */
    public ContextMenu.ContextMenuInfo f1739E;

    /* renamed from: a */
    public final int f1740a;

    /* renamed from: b */
    public final int f1741b;

    /* renamed from: c */
    public final int f1742c;

    /* renamed from: d */
    public final int f1743d;

    /* renamed from: e */
    public CharSequence f1744e;

    /* renamed from: f */
    public CharSequence f1745f;

    /* renamed from: g */
    public Intent f1746g;

    /* renamed from: h */
    public char f1747h;

    /* renamed from: j */
    public char f1749j;

    /* renamed from: l */
    public Drawable f1751l;

    /* renamed from: n */
    public C0545d f1753n;

    /* renamed from: o */
    public SubMenuC0552k f1754o;

    /* renamed from: p */
    public Runnable f1755p;

    /* renamed from: q */
    public MenuItem.OnMenuItemClickListener f1756q;

    /* renamed from: r */
    public CharSequence f1757r;

    /* renamed from: s */
    public CharSequence f1758s;

    /* renamed from: z */
    public int f1765z;

    /* renamed from: i */
    public int f1748i = 4096;

    /* renamed from: k */
    public int f1750k = 4096;

    /* renamed from: m */
    public int f1752m = 0;

    /* renamed from: t */
    public ColorStateList f1759t = null;

    /* renamed from: u */
    public PorterDuff.Mode f1760u = null;

    /* renamed from: v */
    public boolean f1761v = false;

    /* renamed from: w */
    public boolean f1762w = false;

    /* renamed from: x */
    public boolean f1763x = false;

    /* renamed from: y */
    public int f1764y = 16;

    /* renamed from: D */
    public boolean f1738D = false;

    /* renamed from: androidx.appcompat.view.menu.f$a */
    /* loaded from: classes3.dex */
    public class a implements AbstractC1668b.b {
        public a() {
        }

        @Override // androidx.core.view.AbstractC1668b.b
        public void onActionProviderVisibilityChanged(boolean z11) {
            C0547f c0547f = C0547f.this;
            c0547f.f1753n.m1711M(c0547f);
        }
    }

    public C0547f(C0545d c0545d, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15) {
        this.f1753n = c0545d;
        this.f1740a = i12;
        this.f1741b = i11;
        this.f1742c = i13;
        this.f1743d = i14;
        this.f1744e = charSequence;
        this.f1765z = i15;
    }

    /* renamed from: d */
    public static void m1761d(StringBuilder sb2, int i11, int i12, String str) {
        if ((i11 & i12) == i12) {
            sb2.append(str);
        }
    }

    /* renamed from: A */
    public boolean m1762A() {
        return this.f1753n.mo1709K() && m1769g() != 0;
    }

    /* renamed from: B */
    public boolean m1763B() {
        return (this.f1765z & 4) == 4;
    }

    @Override // p634u2.InterfaceMenuItemC21973b
    /* renamed from: a */
    public AbstractC1668b mo1764a() {
        return this.f1736B;
    }

    @Override // p634u2.InterfaceMenuItemC21973b
    /* renamed from: b */
    public InterfaceMenuItemC21973b mo1765b(AbstractC1668b abstractC1668b) {
        AbstractC1668b abstractC1668b2 = this.f1736B;
        if (abstractC1668b2 != null) {
            abstractC1668b2.m7556g();
        }
        this.f1735A = null;
        this.f1736B = abstractC1668b;
        this.f1753n.mo1712N(true);
        AbstractC1668b abstractC1668b3 = this.f1736B;
        if (abstractC1668b3 != null) {
            abstractC1668b3.mo7558i(new a());
        }
        return this;
    }

    /* renamed from: c */
    public void m1766c() {
        this.f1753n.m1710L(this);
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f1765z & 8) == 0) {
            return false;
        }
        if (this.f1735A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f1737C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f1753n.mo1735f(this);
        }
        return false;
    }

    /* renamed from: e */
    public final Drawable m1767e(Drawable drawable) {
        if (drawable != null && this.f1763x && (this.f1761v || this.f1762w)) {
            drawable = AbstractC21672a.m69447r(drawable).mutate();
            if (this.f1761v) {
                AbstractC21672a.m69444o(drawable, this.f1759t);
            }
            if (this.f1762w) {
                AbstractC21672a.m69445p(drawable, this.f1760u);
            }
            this.f1763x = false;
        }
        return drawable;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public boolean expandActionView() {
        if (!m1772j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f1737C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f1753n.mo1746m(this);
        }
        return false;
    }

    /* renamed from: f */
    public int m1768f() {
        return this.f1743d;
    }

    /* renamed from: g */
    public char m1769g() {
        return this.f1753n.mo1708J() ? this.f1749j : this.f1747h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public View getActionView() {
        View view = this.f1735A;
        if (view != null) {
            return view;
        }
        AbstractC1668b abstractC1668b = this.f1736B;
        if (abstractC1668b == null) {
            return null;
        }
        View viewMo7552c = abstractC1668b.mo7552c(this);
        this.f1735A = viewMo7552c;
        return viewMo7552c;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1750k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1749j;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1757r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1741b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f1751l;
        if (drawable != null) {
            return m1767e(drawable);
        }
        if (this.f1752m == 0) {
            return null;
        }
        Drawable drawableM60966b = AbstractC19008a.m60966b(this.f1753n.m1755w(), this.f1752m);
        this.f1752m = 0;
        this.f1751l = drawableM60966b;
        return m1767e(drawableM60966b);
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1759t;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1760u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1746g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f1740a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f1739E;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1748i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1747h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1742c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f1754o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f1744e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1745f;
        return charSequence != null ? charSequence : this.f1744e;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1758s;
    }

    /* renamed from: h */
    public String m1770h() {
        char cM1769g = m1769g();
        if (cM1769g == 0) {
            return "";
        }
        Resources resources = this.f1753n.m1755w().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f1753n.m1755w()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(AbstractC18822h.f54636n));
        }
        int i11 = this.f1753n.mo1708J() ? this.f1750k : this.f1748i;
        m1761d(sb2, i11, 65536, resources.getString(AbstractC18822h.f54632j));
        m1761d(sb2, i11, 4096, resources.getString(AbstractC18822h.f54628f));
        m1761d(sb2, i11, 2, resources.getString(AbstractC18822h.f54627e));
        m1761d(sb2, i11, 1, resources.getString(AbstractC18822h.f54633k));
        m1761d(sb2, i11, 4, resources.getString(AbstractC18822h.f54635m));
        m1761d(sb2, i11, 8, resources.getString(AbstractC18822h.f54631i));
        if (cM1769g == '\b') {
            sb2.append(resources.getString(AbstractC18822h.f54629g));
        } else if (cM1769g == '\n') {
            sb2.append(resources.getString(AbstractC18822h.f54630h));
        } else if (cM1769g != ' ') {
            sb2.append(cM1769g);
        } else {
            sb2.append(resources.getString(AbstractC18822h.f54634l));
        }
        return sb2.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f1754o != null;
    }

    /* renamed from: i */
    public CharSequence m1771i(InterfaceC0550i.a aVar) {
        return (aVar == null || !aVar.prefersCondensedTitle()) ? getTitle() : getTitleCondensed();
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f1738D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f1764y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f1764y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f1764y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC1668b abstractC1668b = this.f1736B;
        return (abstractC1668b == null || !abstractC1668b.mo7555f()) ? (this.f1764y & 8) == 0 : (this.f1764y & 8) == 0 && this.f1736B.mo7551b();
    }

    /* renamed from: j */
    public boolean m1772j() {
        AbstractC1668b abstractC1668b;
        if ((this.f1765z & 8) != 0) {
            if (this.f1735A == null && (abstractC1668b = this.f1736B) != null) {
                this.f1735A = abstractC1668b.mo7552c(this);
            }
            if (this.f1735A != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public boolean m1773k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f1756q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        C0545d c0545d = this.f1753n;
        if (c0545d.mo1739h(c0545d, this)) {
            return true;
        }
        Runnable runnable = this.f1755p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f1746g != null) {
            try {
                this.f1753n.m1755w().startActivity(this.f1746g);
                return true;
            } catch (ActivityNotFoundException e11) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e11);
            }
        }
        AbstractC1668b abstractC1668b = this.f1736B;
        return abstractC1668b != null && abstractC1668b.mo7553d();
    }

    /* renamed from: l */
    public boolean m1774l() {
        return (this.f1764y & 32) == 32;
    }

    /* renamed from: m */
    public boolean m1775m() {
        return (this.f1764y & 4) != 0;
    }

    /* renamed from: n */
    public boolean m1776n() {
        return (this.f1765z & 1) == 1;
    }

    /* renamed from: o */
    public boolean m1777o() {
        return (this.f1765z & 2) == 2;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC21973b setActionView(int i11) {
        Context contextM1755w = this.f1753n.m1755w();
        setActionView(LayoutInflater.from(contextM1755w).inflate(i11, (ViewGroup) new LinearLayout(contextM1755w), false));
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC21973b setActionView(View view) {
        int i11;
        this.f1735A = view;
        this.f1736B = null;
        if (view != null && view.getId() == -1 && (i11 = this.f1740a) > 0) {
            view.setId(i11);
        }
        this.f1753n.m1710L(this);
        return this;
    }

    /* renamed from: r */
    public void m1780r(boolean z11) {
        this.f1738D = z11;
        this.f1753n.mo1712N(false);
    }

    /* renamed from: s */
    public void m1781s(boolean z11) {
        int i11 = this.f1764y;
        int i12 = (z11 ? 2 : 0) | (i11 & (-3));
        this.f1764y = i12;
        if (i11 != i12) {
            this.f1753n.mo1712N(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c11) {
        if (this.f1749j == c11) {
            return this;
        }
        this.f1749j = Character.toLowerCase(c11);
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z11) {
        int i11 = this.f1764y;
        int i12 = (z11 ? 1 : 0) | (i11 & (-2));
        this.f1764y = i12;
        if (i11 != i12) {
            this.f1753n.mo1712N(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z11) {
        if ((this.f1764y & 4) != 0) {
            this.f1753n.m1723Y(this);
            return this;
        }
        m1781s(z11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z11) {
        if (z11) {
            this.f1764y |= 16;
        } else {
            this.f1764y &= -17;
        }
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1752m = 0;
        this.f1751l = drawable;
        this.f1763x = true;
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1759t = colorStateList;
        this.f1761v = true;
        this.f1763x = true;
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1760u = mode;
        this.f1762w = true;
        this.f1763x = true;
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1746g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c11) {
        if (this.f1747h == c11) {
            return this;
        }
        this.f1747h = c11;
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f1737C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1756q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c11, char c12) {
        this.f1747h = c11;
        this.f1749j = Character.toLowerCase(c12);
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public void setShowAsAction(int i11) {
        int i12 = i11 & 3;
        if (i12 != 0 && i12 != 1 && i12 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f1765z = i11;
        this.f1753n.m1710L(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1744e = charSequence;
        this.f1753n.mo1712N(false);
        SubMenuC0552k subMenuC0552k = this.f1754o;
        if (subMenuC0552k != null) {
            subMenuC0552k.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1745f = charSequence;
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z11) {
        if (m1787y(z11)) {
            this.f1753n.m1711M(this);
        }
        return this;
    }

    /* renamed from: t */
    public void m1782t(boolean z11) {
        this.f1764y = (z11 ? 4 : 0) | (this.f1764y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f1744e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* renamed from: u */
    public void m1783u(boolean z11) {
        if (z11) {
            this.f1764y |= 32;
        } else {
            this.f1764y &= -33;
        }
    }

    /* renamed from: v */
    public void m1784v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f1739E = contextMenuInfo;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC21973b setShowAsActionFlags(int i11) {
        setShowAsAction(i11);
        return this;
    }

    /* renamed from: x */
    public void m1786x(SubMenuC0552k subMenuC0552k) {
        this.f1754o = subMenuC0552k;
        subMenuC0552k.setHeaderTitle(getTitle());
    }

    /* renamed from: y */
    public boolean m1787y(boolean z11) {
        int i11 = this.f1764y;
        int i12 = (z11 ? 0 : 8) | (i11 & (-9));
        this.f1764y = i12;
        return i11 != i12;
    }

    /* renamed from: z */
    public boolean m1788z() {
        return this.f1753n.m1702C();
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC21973b setContentDescription(CharSequence charSequence) {
        this.f1757r = charSequence;
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC21973b setTooltipText(CharSequence charSequence) {
        this.f1758s = charSequence;
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c11, int i11) {
        if (this.f1749j == c11 && this.f1750k == i11) {
            return this;
        }
        this.f1749j = Character.toLowerCase(c11);
        this.f1750k = KeyEvent.normalizeMetaState(i11);
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c11, int i11) {
        if (this.f1747h == c11 && this.f1748i == i11) {
            return this;
        }
        this.f1747h = c11;
        this.f1748i = KeyEvent.normalizeMetaState(i11);
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // p634u2.InterfaceMenuItemC21973b, android.view.MenuItem
    public MenuItem setShortcut(char c11, char c12, int i11, int i12) {
        this.f1747h = c11;
        this.f1748i = KeyEvent.normalizeMetaState(i11);
        this.f1749j = Character.toLowerCase(c12);
        this.f1750k = KeyEvent.normalizeMetaState(i12);
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i11) {
        this.f1751l = null;
        this.f1752m = i11;
        this.f1763x = true;
        this.f1753n.mo1712N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i11) {
        return setTitle(this.f1753n.m1755w().getString(i11));
    }
}
