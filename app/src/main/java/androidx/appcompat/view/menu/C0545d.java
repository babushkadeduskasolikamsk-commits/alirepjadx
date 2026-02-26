package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.view.AbstractC1668b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p634u2.InterfaceMenuC21972a;

/* renamed from: androidx.appcompat.view.menu.d */
/* loaded from: classes.dex */
public class C0545d implements InterfaceMenuC21972a {

    /* renamed from: A */
    public static final int[] f1704A = {1, 4, 5, 3, 2, 0};

    /* renamed from: a */
    public final Context f1705a;

    /* renamed from: b */
    public final Resources f1706b;

    /* renamed from: c */
    public boolean f1707c;

    /* renamed from: d */
    public boolean f1708d;

    /* renamed from: e */
    public a f1709e;

    /* renamed from: m */
    public ContextMenu.ContextMenuInfo f1717m;

    /* renamed from: n */
    public CharSequence f1718n;

    /* renamed from: o */
    public Drawable f1719o;

    /* renamed from: p */
    public View f1720p;

    /* renamed from: x */
    public C0547f f1728x;

    /* renamed from: z */
    public boolean f1730z;

    /* renamed from: l */
    public int f1716l = 0;

    /* renamed from: q */
    public boolean f1721q = false;

    /* renamed from: r */
    public boolean f1722r = false;

    /* renamed from: s */
    public boolean f1723s = false;

    /* renamed from: t */
    public boolean f1724t = false;

    /* renamed from: u */
    public boolean f1725u = false;

    /* renamed from: v */
    public ArrayList f1726v = new ArrayList();

    /* renamed from: w */
    public CopyOnWriteArrayList f1727w = new CopyOnWriteArrayList();

    /* renamed from: y */
    public boolean f1729y = false;

    /* renamed from: f */
    public ArrayList f1710f = new ArrayList();

    /* renamed from: g */
    public ArrayList f1711g = new ArrayList();

    /* renamed from: h */
    public boolean f1712h = true;

    /* renamed from: i */
    public ArrayList f1713i = new ArrayList();

    /* renamed from: j */
    public ArrayList f1714j = new ArrayList();

    /* renamed from: k */
    public boolean f1715k = true;

    /* renamed from: androidx.appcompat.view.menu.d$a */
    public interface a {
        /* renamed from: a */
        boolean mo1432a(C0545d c0545d, MenuItem menuItem);

        /* renamed from: b */
        void mo1435b(C0545d c0545d);
    }

    /* renamed from: androidx.appcompat.view.menu.d$b */
    /* loaded from: classes3.dex */
    public interface b {
        /* renamed from: a */
        boolean mo1669a(C0547f c0547f);
    }

    public C0545d(Context context) {
        this.f1705a = context;
        this.f1706b = context.getResources();
        m1738g0(true);
    }

    /* renamed from: D */
    public static int m1698D(int i11) {
        int i12 = ((-65536) & i11) >> 16;
        if (i12 >= 0) {
            int[] iArr = f1704A;
            if (i12 < iArr.length) {
                return (i11 & 65535) | (iArr[i12] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* renamed from: p */
    public static int m1699p(ArrayList arrayList, int i11) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((C0547f) arrayList.get(size)).m1768f() <= i11) {
                return size + 1;
            }
        }
        return 0;
    }

    /* renamed from: A */
    public View m1700A() {
        return this.f1720p;
    }

    /* renamed from: B */
    public ArrayList m1701B() {
        m1752t();
        return this.f1714j;
    }

    /* renamed from: C */
    public boolean m1702C() {
        return this.f1724t;
    }

    /* renamed from: E */
    public Resources m1703E() {
        return this.f1706b;
    }

    /* renamed from: F */
    public C0545d mo1704F() {
        return this;
    }

    /* renamed from: G */
    public ArrayList m1705G() {
        if (!this.f1712h) {
            return this.f1711g;
        }
        this.f1711g.clear();
        int size = this.f1710f.size();
        for (int i11 = 0; i11 < size; i11++) {
            C0547f c0547f = (C0547f) this.f1710f.get(i11);
            if (c0547f.isVisible()) {
                this.f1711g.add(c0547f);
            }
        }
        this.f1712h = false;
        this.f1715k = true;
        return this.f1711g;
    }

    /* renamed from: H */
    public boolean m1706H() {
        return !this.f1721q;
    }

    /* renamed from: I */
    public boolean mo1707I() {
        return this.f1729y;
    }

    /* renamed from: J */
    public boolean mo1708J() {
        return this.f1707c;
    }

    /* renamed from: K */
    public boolean mo1709K() {
        return this.f1708d;
    }

    /* renamed from: L */
    public void m1710L(C0547f c0547f) {
        this.f1715k = true;
        mo1712N(true);
    }

    /* renamed from: M */
    public void m1711M(C0547f c0547f) {
        this.f1712h = true;
        mo1712N(true);
    }

    /* renamed from: N */
    public void mo1712N(boolean z11) {
        if (this.f1721q) {
            this.f1722r = true;
            if (z11) {
                this.f1723s = true;
                return;
            }
            return;
        }
        if (z11) {
            this.f1712h = true;
            this.f1715k = true;
        }
        m1741i(z11);
    }

    /* renamed from: O */
    public boolean m1713O(MenuItem menuItem, int i11) {
        return m1714P(menuItem, null, i11);
    }

    /* renamed from: P */
    public boolean m1714P(MenuItem menuItem, InterfaceC0549h interfaceC0549h, int i11) {
        C0547f c0547f = (C0547f) menuItem;
        if (c0547f == null || !c0547f.isEnabled()) {
            return false;
        }
        boolean zM1773k = c0547f.m1773k();
        AbstractC1668b abstractC1668bMo1764a = c0547f.mo1764a();
        boolean z11 = abstractC1668bMo1764a != null && abstractC1668bMo1764a.mo7550a();
        if (c0547f.m1772j()) {
            boolean zExpandActionView = c0547f.expandActionView() | zM1773k;
            if (zExpandActionView) {
                m1733e(true);
            }
            return zExpandActionView;
        }
        if (!c0547f.hasSubMenu() && !z11) {
            if ((i11 & 1) == 0) {
                m1733e(true);
            }
            return zM1773k;
        }
        if ((i11 & 4) == 0) {
            m1733e(false);
        }
        if (!c0547f.hasSubMenu()) {
            c0547f.m1786x(new SubMenuC0552k(m1755w(), this, c0547f));
        }
        SubMenuC0552k subMenuC0552k = (SubMenuC0552k) c0547f.getSubMenu();
        if (z11) {
            abstractC1668bMo1764a.mo7554e(subMenuC0552k);
        }
        boolean zM1745l = m1745l(subMenuC0552k, interfaceC0549h) | zM1773k;
        if (!zM1745l) {
            m1733e(true);
        }
        return zM1745l;
    }

    /* renamed from: Q */
    public final void m1715Q(int i11, boolean z11) {
        if (i11 < 0 || i11 >= this.f1710f.size()) {
            return;
        }
        this.f1710f.remove(i11);
        if (z11) {
            mo1712N(true);
        }
    }

    /* renamed from: R */
    public void m1716R(InterfaceC0549h interfaceC0549h) {
        Iterator it = this.f1727w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC0549h interfaceC0549h2 = (InterfaceC0549h) weakReference.get();
            if (interfaceC0549h2 == null || interfaceC0549h2 == interfaceC0549h) {
                this.f1727w.remove(weakReference);
            }
        }
    }

    /* renamed from: S */
    public void m1717S(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo1754v());
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = getItem(i11);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0552k) item.getSubMenu()).m1717S(bundle);
            }
        }
        int i12 = bundle.getInt("android:menu:expandedactionview");
        if (i12 <= 0 || (menuItemFindItem = findItem(i12)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    /* renamed from: T */
    public void m1718T(Bundle bundle) {
        m1743j(bundle);
    }

    /* renamed from: U */
    public void m1719U(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = getItem(i11);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0552k) item.getSubMenu()).m1719U(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo1754v(), sparseArray);
        }
    }

    /* renamed from: V */
    public void m1720V(Bundle bundle) {
        m1744k(bundle);
    }

    /* renamed from: W */
    public void mo1721W(a aVar) {
        this.f1709e = aVar;
    }

    /* renamed from: X */
    public C0545d m1722X(int i11) {
        this.f1716l = i11;
        return this;
    }

    /* renamed from: Y */
    public void m1723Y(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f1710f.size();
        m1742i0();
        for (int i11 = 0; i11 < size; i11++) {
            C0547f c0547f = (C0547f) this.f1710f.get(i11);
            if (c0547f.getGroupId() == groupId && c0547f.m1775m() && c0547f.isCheckable()) {
                c0547f.m1781s(c0547f == menuItem);
            }
        }
        m1740h0();
    }

    /* renamed from: Z */
    public C0545d m1724Z(int i11) {
        m1728b0(0, null, i11, null, null);
        return this;
    }

    /* renamed from: a */
    public MenuItem mo1725a(int i11, int i12, int i13, CharSequence charSequence) {
        int iM1698D = m1698D(i13);
        C0547f c0547fM1737g = m1737g(i11, i12, i13, iM1698D, charSequence, this.f1716l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f1717m;
        if (contextMenuInfo != null) {
            c0547fM1737g.m1784v(contextMenuInfo);
        }
        ArrayList arrayList = this.f1710f;
        arrayList.add(m1699p(arrayList, iM1698D), c0547fM1737g);
        mo1712N(true);
        return c0547fM1737g;
    }

    /* renamed from: a0 */
    public C0545d m1726a0(Drawable drawable) {
        m1728b0(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return mo1725a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i11, int i12, int i13, ComponentName componentName, Intent[] intentArr, Intent intent, int i14, MenuItem[] menuItemArr) {
        int i15;
        PackageManager packageManager = this.f1705a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i14 & 1) == 0) {
            removeGroup(i11);
        }
        for (int i16 = 0; i16 < size; i16++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i16);
            int i17 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i17 < 0 ? intent : intentArr[i17]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i11, i12, i13, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i15 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i15] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* renamed from: b */
    public void m1727b(InterfaceC0549h interfaceC0549h) {
        m1729c(interfaceC0549h, this.f1705a);
    }

    /* renamed from: b0 */
    public final void m1728b0(int i11, CharSequence charSequence, int i12, Drawable drawable, View view) {
        Resources resourcesM1703E = m1703E();
        if (view != null) {
            this.f1720p = view;
            this.f1718n = null;
            this.f1719o = null;
        } else {
            if (i11 > 0) {
                this.f1718n = resourcesM1703E.getText(i11);
            } else if (charSequence != null) {
                this.f1718n = charSequence;
            }
            if (i12 > 0) {
                this.f1719o = ContextCompat.m6903g(m1755w(), i12);
            } else if (drawable != null) {
                this.f1719o = drawable;
            }
            this.f1720p = null;
        }
        mo1712N(false);
    }

    /* renamed from: c */
    public void m1729c(InterfaceC0549h interfaceC0549h, Context context) {
        this.f1727w.add(new WeakReference(interfaceC0549h));
        interfaceC0549h.mo1679l(context, this);
        this.f1715k = true;
    }

    /* renamed from: c0 */
    public C0545d m1730c0(int i11) {
        m1728b0(i11, null, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        C0547f c0547f = this.f1728x;
        if (c0547f != null) {
            mo1735f(c0547f);
        }
        this.f1710f.clear();
        mo1712N(true);
    }

    public void clearHeader() {
        this.f1719o = null;
        this.f1718n = null;
        this.f1720p = null;
        mo1712N(false);
    }

    @Override // android.view.Menu
    public void close() {
        m1733e(true);
    }

    /* renamed from: d */
    public void m1731d() {
        a aVar = this.f1709e;
        if (aVar != null) {
            aVar.mo1435b(this);
        }
    }

    /* renamed from: d0 */
    public C0545d m1732d0(CharSequence charSequence) {
        m1728b0(0, charSequence, 0, null, null);
        return this;
    }

    /* renamed from: e */
    public final void m1733e(boolean z11) {
        if (this.f1725u) {
            return;
        }
        this.f1725u = true;
        Iterator it = this.f1727w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC0549h interfaceC0549h = (InterfaceC0549h) weakReference.get();
            if (interfaceC0549h == null) {
                this.f1727w.remove(weakReference);
            } else {
                interfaceC0549h.mo1647a(this, z11);
            }
        }
        this.f1725u = false;
    }

    /* renamed from: e0 */
    public C0545d m1734e0(View view) {
        m1728b0(0, null, 0, null, view);
        return this;
    }

    /* renamed from: f */
    public boolean mo1735f(C0547f c0547f) {
        boolean zMo1678k = false;
        if (!this.f1727w.isEmpty() && this.f1728x == c0547f) {
            m1742i0();
            Iterator it = this.f1727w.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC0549h interfaceC0549h = (InterfaceC0549h) weakReference.get();
                if (interfaceC0549h == null) {
                    this.f1727w.remove(weakReference);
                } else {
                    zMo1678k = interfaceC0549h.mo1678k(this, c0547f);
                    if (zMo1678k) {
                        break;
                    }
                }
            }
            m1740h0();
            if (zMo1678k) {
                this.f1728x = null;
            }
        }
        return zMo1678k;
    }

    /* renamed from: f0 */
    public void m1736f0(boolean z11) {
        this.f1730z = z11;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i11) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i12 = 0; i12 < size; i12++) {
            C0547f c0547f = (C0547f) this.f1710f.get(i12);
            if (c0547f.getItemId() == i11) {
                return c0547f;
            }
            if (c0547f.hasSubMenu() && (menuItemFindItem = c0547f.getSubMenu().findItem(i11)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final C0547f m1737g(int i11, int i12, int i13, int i14, CharSequence charSequence, int i15) {
        return new C0547f(this, i11, i12, i13, i14, charSequence, i15);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1738g0(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1c
            android.content.res.Resources r3 = r2.f1706b
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.keyboard
            r0 = 1
            if (r3 == r0) goto L1c
            android.content.Context r3 = r2.f1705a
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            android.content.Context r1 = r2.f1705a
            boolean r3 = androidx.core.view.AbstractC1675e0.m7578g(r3, r1)
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r2.f1708d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.C0545d.m1738g0(boolean):void");
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i11) {
        return (MenuItem) this.f1710f.get(i11);
    }

    /* renamed from: h */
    public boolean mo1739h(C0545d c0545d, MenuItem menuItem) {
        a aVar = this.f1709e;
        return aVar != null && aVar.mo1432a(c0545d, menuItem);
    }

    /* renamed from: h0 */
    public void m1740h0() {
        this.f1721q = false;
        if (this.f1722r) {
            this.f1722r = false;
            mo1712N(this.f1723s);
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f1730z) {
            return true;
        }
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((C0547f) this.f1710f.get(i11)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final void m1741i(boolean z11) {
        if (this.f1727w.isEmpty()) {
            return;
        }
        m1742i0();
        Iterator it = this.f1727w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC0549h interfaceC0549h = (InterfaceC0549h) weakReference.get();
            if (interfaceC0549h == null) {
                this.f1727w.remove(weakReference);
            } else {
                interfaceC0549h.mo1654i(z11);
            }
        }
        m1740h0();
    }

    /* renamed from: i0 */
    public void m1742i0() {
        if (this.f1721q) {
            return;
        }
        this.f1721q = true;
        this.f1722r = false;
        this.f1723s = false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i11, KeyEvent keyEvent) {
        return m1750r(i11, keyEvent) != null;
    }

    /* renamed from: j */
    public final void m1743j(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.f1727w.isEmpty()) {
            return;
        }
        Iterator it = this.f1727w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC0549h interfaceC0549h = (InterfaceC0549h) weakReference.get();
            if (interfaceC0549h == null) {
                this.f1727w.remove(weakReference);
            } else {
                int id2 = interfaceC0549h.getId();
                if (id2 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id2)) != null) {
                    interfaceC0549h.mo1651f(parcelable);
                }
            }
        }
    }

    /* renamed from: k */
    public final void m1744k(Bundle bundle) {
        Parcelable parcelableMo1653h;
        if (this.f1727w.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator it = this.f1727w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC0549h interfaceC0549h = (InterfaceC0549h) weakReference.get();
            if (interfaceC0549h == null) {
                this.f1727w.remove(weakReference);
            } else {
                int id2 = interfaceC0549h.getId();
                if (id2 > 0 && (parcelableMo1653h = interfaceC0549h.mo1653h()) != null) {
                    sparseArray.put(id2, parcelableMo1653h);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    /* renamed from: l */
    public final boolean m1745l(SubMenuC0552k subMenuC0552k, InterfaceC0549h interfaceC0549h) {
        if (this.f1727w.isEmpty()) {
            return false;
        }
        boolean zMo1652g = interfaceC0549h != null ? interfaceC0549h.mo1652g(subMenuC0552k) : false;
        Iterator it = this.f1727w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC0549h interfaceC0549h2 = (InterfaceC0549h) weakReference.get();
            if (interfaceC0549h2 == null) {
                this.f1727w.remove(weakReference);
            } else if (!zMo1652g) {
                zMo1652g = interfaceC0549h2.mo1652g(subMenuC0552k);
            }
        }
        return zMo1652g;
    }

    /* renamed from: m */
    public boolean mo1746m(C0547f c0547f) {
        boolean zMo1676c = false;
        if (this.f1727w.isEmpty()) {
            return false;
        }
        m1742i0();
        Iterator it = this.f1727w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC0549h interfaceC0549h = (InterfaceC0549h) weakReference.get();
            if (interfaceC0549h == null) {
                this.f1727w.remove(weakReference);
            } else {
                zMo1676c = interfaceC0549h.mo1676c(this, c0547f);
                if (zMo1676c) {
                    break;
                }
            }
        }
        m1740h0();
        if (zMo1676c) {
            this.f1728x = c0547f;
        }
        return zMo1676c;
    }

    /* renamed from: n */
    public int m1747n(int i11) {
        return m1748o(i11, 0);
    }

    /* renamed from: o */
    public int m1748o(int i11, int i12) {
        int size = size();
        if (i12 < 0) {
            i12 = 0;
        }
        while (i12 < size) {
            if (((C0547f) this.f1710f.get(i12)).getGroupId() == i11) {
                return i12;
            }
            i12++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i11, int i12) {
        return m1713O(findItem(i11), i12);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i11, KeyEvent keyEvent, int i12) {
        C0547f c0547fM1750r = m1750r(i11, keyEvent);
        boolean zM1713O = c0547fM1750r != null ? m1713O(c0547fM1750r, i12) : false;
        if ((i12 & 2) != 0) {
            m1733e(true);
        }
        return zM1713O;
    }

    /* renamed from: q */
    public int m1749q(int i11) {
        int size = size();
        for (int i12 = 0; i12 < size; i12++) {
            if (((C0547f) this.f1710f.get(i12)).getItemId() == i11) {
                return i12;
            }
        }
        return -1;
    }

    /* renamed from: r */
    public C0547f m1750r(int i11, KeyEvent keyEvent) {
        ArrayList arrayList = this.f1726v;
        arrayList.clear();
        m1751s(arrayList, i11, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (C0547f) arrayList.get(0);
        }
        boolean zMo1708J = mo1708J();
        for (int i12 = 0; i12 < size; i12++) {
            C0547f c0547f = (C0547f) arrayList.get(i12);
            char alphabeticShortcut = zMo1708J ? c0547f.getAlphabeticShortcut() : c0547f.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zMo1708J && alphabeticShortcut == '\b' && i11 == 67))) {
                return c0547f;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void removeGroup(int i11) {
        int iM1747n = m1747n(i11);
        if (iM1747n >= 0) {
            int size = this.f1710f.size() - iM1747n;
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                if (i12 >= size || ((C0547f) this.f1710f.get(iM1747n)).getGroupId() != i11) {
                    break;
                }
                m1715Q(iM1747n, false);
                i12 = i13;
            }
            mo1712N(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i11) {
        m1715Q(m1749q(i11), true);
    }

    /* renamed from: s */
    public void m1751s(List list, int i11, KeyEvent keyEvent) {
        boolean zMo1708J = mo1708J();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i11 == 67) {
            int size = this.f1710f.size();
            for (int i12 = 0; i12 < size; i12++) {
                C0547f c0547f = (C0547f) this.f1710f.get(i12);
                if (c0547f.hasSubMenu()) {
                    ((C0545d) c0547f.getSubMenu()).m1751s(list, i11, keyEvent);
                }
                char alphabeticShortcut = zMo1708J ? c0547f.getAlphabeticShortcut() : c0547f.getNumericShortcut();
                if ((modifiers & 69647) == ((zMo1708J ? c0547f.getAlphabeticModifiers() : c0547f.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zMo1708J && alphabeticShortcut == '\b' && i11 == 67)) && c0547f.isEnabled()) {
                        list.add(c0547f);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i11, boolean z11, boolean z12) {
        int size = this.f1710f.size();
        for (int i12 = 0; i12 < size; i12++) {
            C0547f c0547f = (C0547f) this.f1710f.get(i12);
            if (c0547f.getGroupId() == i11) {
                c0547f.m1782t(z12);
                c0547f.setCheckable(z11);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z11) {
        this.f1729y = z11;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i11, boolean z11) {
        int size = this.f1710f.size();
        for (int i12 = 0; i12 < size; i12++) {
            C0547f c0547f = (C0547f) this.f1710f.get(i12);
            if (c0547f.getGroupId() == i11) {
                c0547f.setEnabled(z11);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i11, boolean z11) {
        int size = this.f1710f.size();
        boolean z12 = false;
        for (int i12 = 0; i12 < size; i12++) {
            C0547f c0547f = (C0547f) this.f1710f.get(i12);
            if (c0547f.getGroupId() == i11 && c0547f.m1787y(z11)) {
                z12 = true;
            }
        }
        if (z12) {
            mo1712N(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z11) {
        this.f1707c = z11;
        mo1712N(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f1710f.size();
    }

    /* renamed from: t */
    public void m1752t() {
        ArrayList arrayListM1705G = m1705G();
        if (this.f1715k) {
            Iterator it = this.f1727w.iterator();
            boolean zMo1655j = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC0549h interfaceC0549h = (InterfaceC0549h) weakReference.get();
                if (interfaceC0549h == null) {
                    this.f1727w.remove(weakReference);
                } else {
                    zMo1655j |= interfaceC0549h.mo1655j();
                }
            }
            if (zMo1655j) {
                this.f1713i.clear();
                this.f1714j.clear();
                int size = arrayListM1705G.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C0547f c0547f = (C0547f) arrayListM1705G.get(i11);
                    if (c0547f.m1774l()) {
                        this.f1713i.add(c0547f);
                    } else {
                        this.f1714j.add(c0547f);
                    }
                }
            } else {
                this.f1713i.clear();
                this.f1714j.clear();
                this.f1714j.addAll(m1705G());
            }
            this.f1715k = false;
        }
    }

    /* renamed from: u */
    public ArrayList m1753u() {
        m1752t();
        return this.f1713i;
    }

    /* renamed from: v */
    public String mo1754v() {
        return "android:menu:actionviewstates";
    }

    /* renamed from: w */
    public Context m1755w() {
        return this.f1705a;
    }

    /* renamed from: x */
    public C0547f m1756x() {
        return this.f1728x;
    }

    /* renamed from: y */
    public Drawable m1757y() {
        return this.f1719o;
    }

    /* renamed from: z */
    public CharSequence m1758z() {
        return this.f1718n;
    }

    @Override // android.view.Menu
    public MenuItem add(int i11) {
        return mo1725a(0, 0, 0, this.f1706b.getString(i11));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11) {
        return addSubMenu(0, 0, 0, this.f1706b.getString(i11));
    }

    @Override // android.view.Menu
    public MenuItem add(int i11, int i12, int i13, CharSequence charSequence) {
        return mo1725a(i11, i12, i13, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11, int i12, int i13, CharSequence charSequence) {
        C0547f c0547f = (C0547f) mo1725a(i11, i12, i13, charSequence);
        SubMenuC0552k subMenuC0552k = new SubMenuC0552k(this.f1705a, this, c0547f);
        c0547f.m1786x(subMenuC0552k);
        return subMenuC0552k;
    }

    @Override // android.view.Menu
    public MenuItem add(int i11, int i12, int i13, int i14) {
        return mo1725a(i11, i12, i13, this.f1706b.getString(i14));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11, int i12, int i13, int i14) {
        return addSubMenu(i11, i12, i13, this.f1706b.getString(i14));
    }
}
