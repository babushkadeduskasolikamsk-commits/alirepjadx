package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p315j$.util.Objects;

/* renamed from: androidx.fragment.app.n0 */
/* loaded from: classes.dex */
public class C2073n0 {

    /* renamed from: a */
    public final ArrayList f7522a = new ArrayList();

    /* renamed from: b */
    public final HashMap f7523b = new HashMap();

    /* renamed from: c */
    public final HashMap f7524c = new HashMap();

    /* renamed from: d */
    public C2065j0 f7525d;

    /* renamed from: A */
    public void m9989A(C2065j0 c2065j0) {
        this.f7525d = c2065j0;
    }

    /* renamed from: B */
    public Bundle m9990B(String str, Bundle bundle) {
        return bundle != null ? (Bundle) this.f7524c.put(str, bundle) : (Bundle) this.f7524c.remove(str);
    }

    /* renamed from: a */
    public void m9991a(Fragment fragment) {
        if (this.f7522a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f7522a) {
            this.f7522a.add(fragment);
        }
        fragment.f7263l = true;
    }

    /* renamed from: b */
    public void m9992b() {
        this.f7523b.values().removeAll(Collections.singleton(null));
    }

    /* renamed from: c */
    public boolean m9993c(String str) {
        return this.f7523b.get(str) != null;
    }

    /* renamed from: d */
    public void m9994d(int i11) {
        for (C2071m0 c2071m0 : this.f7523b.values()) {
            if (c2071m0 != null) {
                c2071m0.m9986s(i11);
            }
        }
    }

    /* renamed from: e */
    public void m9995e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f7523b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C2071m0 c2071m0 : this.f7523b.values()) {
                printWriter.print(str);
                if (c2071m0 != null) {
                    Fragment fragmentM9978k = c2071m0.m9978k();
                    printWriter.println(fragmentM9978k);
                    fragmentM9978k.mo9564Z1(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f7522a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i11 = 0; i11 < size; i11++) {
                Fragment fragment = (Fragment) this.f7522a.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    /* renamed from: f */
    public Fragment m9996f(String str) {
        C2071m0 c2071m0 = (C2071m0) this.f7523b.get(str);
        if (c2071m0 != null) {
            return c2071m0.m9978k();
        }
        return null;
    }

    /* renamed from: g */
    public Fragment m9997g(int i11) {
        for (int size = this.f7522a.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.f7522a.get(size);
            if (fragment != null && fragment.f7279y == i11) {
                return fragment;
            }
        }
        for (C2071m0 c2071m0 : this.f7523b.values()) {
            if (c2071m0 != null) {
                Fragment fragmentM9978k = c2071m0.m9978k();
                if (fragmentM9978k.f7279y == i11) {
                    return fragmentM9978k;
                }
            }
        }
        return null;
    }

    /* renamed from: h */
    public Fragment m9998h(String str) {
        if (str != null) {
            for (int size = this.f7522a.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.f7522a.get(size);
                if (fragment != null && str.equals(fragment.f7226A)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (C2071m0 c2071m0 : this.f7523b.values()) {
            if (c2071m0 != null) {
                Fragment fragmentM9978k = c2071m0.m9978k();
                if (str.equals(fragmentM9978k.f7226A)) {
                    return fragmentM9978k;
                }
            }
        }
        return null;
    }

    /* renamed from: i */
    public Fragment m9999i(String str) {
        Fragment fragmentM9570b2;
        for (C2071m0 c2071m0 : this.f7523b.values()) {
            if (c2071m0 != null && (fragmentM9570b2 = c2071m0.m9978k().m9570b2(str)) != null) {
                return fragmentM9570b2;
            }
        }
        return null;
    }

    /* renamed from: j */
    public int m10000j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.f7234I;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f7522a.indexOf(fragment);
        for (int i11 = iIndexOf - 1; i11 >= 0; i11--) {
            Fragment fragment2 = (Fragment) this.f7522a.get(i11);
            if (fragment2.f7234I == viewGroup && (view2 = fragment2.f7235J) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f7522a.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.f7522a.get(iIndexOf);
            if (fragment3.f7234I == viewGroup && (view = fragment3.f7235J) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* renamed from: k */
    public List m10001k() {
        ArrayList arrayList = new ArrayList();
        for (C2071m0 c2071m0 : this.f7523b.values()) {
            if (c2071m0 != null) {
                arrayList.add(c2071m0);
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public List m10002l() {
        ArrayList arrayList = new ArrayList();
        for (C2071m0 c2071m0 : this.f7523b.values()) {
            if (c2071m0 != null) {
                arrayList.add(c2071m0.m9978k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* renamed from: m */
    public HashMap m10003m() {
        return this.f7524c;
    }

    /* renamed from: n */
    public C2071m0 m10004n(String str) {
        return (C2071m0) this.f7523b.get(str);
    }

    /* renamed from: o */
    public List m10005o() {
        ArrayList arrayList;
        if (this.f7522a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f7522a) {
            arrayList = new ArrayList(this.f7522a);
        }
        return arrayList;
    }

    /* renamed from: p */
    public C2065j0 m10006p() {
        return this.f7525d;
    }

    /* renamed from: q */
    public Bundle m10007q(String str) {
        return (Bundle) this.f7524c.get(str);
    }

    /* renamed from: r */
    public void m10008r(C2071m0 c2071m0) {
        Fragment fragmentM9978k = c2071m0.m9978k();
        if (m9993c(fragmentM9978k.f7256f)) {
            return;
        }
        this.f7523b.put(fragmentM9978k.f7256f, c2071m0);
        if (fragmentM9978k.f7230E) {
            if (fragmentM9978k.f7229D) {
                this.f7525d.m9940R(fragmentM9978k);
            } else {
                this.f7525d.m9949b0(fragmentM9978k);
            }
            fragmentM9978k.f7230E = false;
        }
        if (FragmentManager.m9674T0(2)) {
            fragmentM9978k.toString();
        }
    }

    /* renamed from: s */
    public void m10009s(C2071m0 c2071m0) {
        Fragment fragmentM9978k = c2071m0.m9978k();
        if (fragmentM9978k.f7229D) {
            this.f7525d.m9949b0(fragmentM9978k);
        }
        if (this.f7523b.get(fragmentM9978k.f7256f) == c2071m0 && ((C2071m0) this.f7523b.put(fragmentM9978k.f7256f, null)) != null && FragmentManager.m9674T0(2)) {
            fragmentM9978k.toString();
        }
    }

    /* renamed from: t */
    public void m10010t() {
        Iterator it = this.f7522a.iterator();
        while (it.hasNext()) {
            C2071m0 c2071m0 = (C2071m0) this.f7523b.get(((Fragment) it.next()).f7256f);
            if (c2071m0 != null) {
                c2071m0.m9980m();
            }
        }
        for (C2071m0 c2071m02 : this.f7523b.values()) {
            if (c2071m02 != null) {
                c2071m02.m9980m();
                Fragment fragmentM9978k = c2071m02.m9978k();
                if (fragmentM9978k.f7264m && !fragmentM9978k.m9571b3()) {
                    if (fragmentM9978k.f7266o && !this.f7524c.containsKey(fragmentM9978k.f7256f)) {
                        m9990B(fragmentM9978k.f7256f, c2071m02.m9984q());
                    }
                    m10009s(c2071m02);
                }
            }
        }
    }

    /* renamed from: u */
    public void m10011u(Fragment fragment) {
        synchronized (this.f7522a) {
            this.f7522a.remove(fragment);
        }
        fragment.f7263l = false;
    }

    /* renamed from: v */
    public void m10012v() {
        this.f7523b.clear();
    }

    /* renamed from: w */
    public void m10013w(List list) {
        this.f7522a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment fragmentM9996f = m9996f(str);
                if (fragmentM9996f == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (FragmentManager.m9674T0(2)) {
                    fragmentM9996f.toString();
                }
                m9991a(fragmentM9996f);
            }
        }
    }

    /* renamed from: x */
    public void m10014x(HashMap map) {
        this.f7524c.clear();
        this.f7524c.putAll(map);
    }

    /* renamed from: y */
    public ArrayList m10015y() {
        ArrayList arrayList = new ArrayList(this.f7523b.size());
        for (C2071m0 c2071m0 : this.f7523b.values()) {
            if (c2071m0 != null) {
                Fragment fragmentM9978k = c2071m0.m9978k();
                m9990B(fragmentM9978k.f7256f, c2071m0.m9984q());
                arrayList.add(fragmentM9978k.f7256f);
                if (FragmentManager.m9674T0(2)) {
                    fragmentM9978k.toString();
                    Objects.toString(fragmentM9978k.f7251b);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: z */
    public ArrayList m10016z() {
        synchronized (this.f7522a) {
            try {
                if (this.f7522a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f7522a.size());
                Iterator it = this.f7522a.iterator();
                while (it.hasNext()) {
                    Fragment fragment = (Fragment) it.next();
                    arrayList.add(fragment.f7256f);
                    if (FragmentManager.m9674T0(2)) {
                        fragment.toString();
                    }
                }
                return arrayList;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
