package androidx.fragment.app;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import p315j$.util.Objects;
import p483p3.AbstractC20042a;

/* renamed from: androidx.fragment.app.j0 */
/* loaded from: classes.dex */
public final class C2065j0 extends AbstractC2165o0 {

    /* renamed from: k */
    public static final C2169q0.b f7481k = new a();

    /* renamed from: g */
    public final boolean f7485g;

    /* renamed from: d */
    public final HashMap f7482d = new HashMap();

    /* renamed from: e */
    public final HashMap f7483e = new HashMap();

    /* renamed from: f */
    public final HashMap f7484f = new HashMap();

    /* renamed from: h */
    public boolean f7486h = false;

    /* renamed from: i */
    public boolean f7487i = false;

    /* renamed from: j */
    public boolean f7488j = false;

    /* renamed from: androidx.fragment.app.j0$a */
    public class a implements C2169q0.b {
        @Override // androidx.view.C2169q0.b
        public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
            return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
        }

        @Override // androidx.view.C2169q0.b
        public AbstractC2165o0 create(Class cls) {
            return new C2065j0(true);
        }
    }

    public C2065j0(boolean z11) {
        this.f7485g = z11;
    }

    /* renamed from: X */
    public static C2065j0 m9938X(C2177u0 c2177u0) {
        return (C2065j0) new C2169q0(c2177u0, f7481k).m10405a(C2065j0.class);
    }

    @Override // androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        if (FragmentManager.m9674T0(3)) {
            toString();
        }
        this.f7486h = true;
    }

    /* renamed from: R */
    public void m9940R(Fragment fragment) {
        if (this.f7488j) {
            FragmentManager.m9674T0(2);
        } else {
            if (this.f7482d.containsKey(fragment.f7256f)) {
                return;
            }
            this.f7482d.put(fragment.f7256f, fragment);
            if (FragmentManager.m9674T0(2)) {
                fragment.toString();
            }
        }
    }

    /* renamed from: S */
    public void m9941S(Fragment fragment, boolean z11) {
        if (FragmentManager.m9674T0(3)) {
            Objects.toString(fragment);
        }
        m9943U(fragment.f7256f, z11);
    }

    /* renamed from: T */
    public void m9942T(String str, boolean z11) {
        FragmentManager.m9674T0(3);
        m9943U(str, z11);
    }

    /* renamed from: U */
    public final void m9943U(String str, boolean z11) {
        C2065j0 c2065j0 = (C2065j0) this.f7483e.get(str);
        if (c2065j0 != null) {
            if (z11) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c2065j0.f7483e.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c2065j0.m9942T((String) it.next(), true);
                }
            }
            c2065j0.mo9939P();
            this.f7483e.remove(str);
        }
        C2177u0 c2177u0 = (C2177u0) this.f7484f.get(str);
        if (c2177u0 != null) {
            c2177u0.m10421a();
            this.f7484f.remove(str);
        }
    }

    /* renamed from: V */
    public Fragment m9944V(String str) {
        return (Fragment) this.f7482d.get(str);
    }

    /* renamed from: W */
    public C2065j0 m9945W(Fragment fragment) {
        C2065j0 c2065j0 = (C2065j0) this.f7483e.get(fragment.f7256f);
        if (c2065j0 != null) {
            return c2065j0;
        }
        C2065j0 c2065j02 = new C2065j0(this.f7485g);
        this.f7483e.put(fragment.f7256f, c2065j02);
        return c2065j02;
    }

    /* renamed from: Y */
    public Collection m9946Y() {
        return new ArrayList(this.f7482d.values());
    }

    /* renamed from: Z */
    public C2177u0 m9947Z(Fragment fragment) {
        C2177u0 c2177u0 = (C2177u0) this.f7484f.get(fragment.f7256f);
        if (c2177u0 != null) {
            return c2177u0;
        }
        C2177u0 c2177u02 = new C2177u0();
        this.f7484f.put(fragment.f7256f, c2177u02);
        return c2177u02;
    }

    /* renamed from: a0 */
    public boolean m9948a0() {
        return this.f7486h;
    }

    /* renamed from: b0 */
    public void m9949b0(Fragment fragment) {
        if (this.f7488j) {
            FragmentManager.m9674T0(2);
        } else {
            if (this.f7482d.remove(fragment.f7256f) == null || !FragmentManager.m9674T0(2)) {
                return;
            }
            fragment.toString();
        }
    }

    /* renamed from: c0 */
    public void m9950c0(boolean z11) {
        this.f7488j = z11;
    }

    /* renamed from: d0 */
    public boolean m9951d0(Fragment fragment) {
        if (this.f7482d.containsKey(fragment.f7256f)) {
            return this.f7485g ? this.f7486h : !this.f7487i;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2065j0.class == obj.getClass()) {
            C2065j0 c2065j0 = (C2065j0) obj;
            if (this.f7482d.equals(c2065j0.f7482d) && this.f7483e.equals(c2065j0.f7483e) && this.f7484f.equals(c2065j0.f7484f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f7482d.hashCode() * 31) + this.f7483e.hashCode()) * 31) + this.f7484f.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator it = this.f7482d.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
        }
        sb2.append(") Child Non Config (");
        Iterator it2 = this.f7483e.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            if (it2.hasNext()) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator it3 = this.f7484f.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append((String) it3.next());
            if (it3.hasNext()) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
