package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.view.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.fragment.app.o0 */
/* loaded from: classes.dex */
public abstract class AbstractC2075o0 {

    /* renamed from: a */
    public final AbstractC2088u f7527a;

    /* renamed from: b */
    public final ClassLoader f7528b;

    /* renamed from: c */
    public ArrayList f7529c;

    /* renamed from: d */
    public int f7530d;

    /* renamed from: e */
    public int f7531e;

    /* renamed from: f */
    public int f7532f;

    /* renamed from: g */
    public int f7533g;

    /* renamed from: h */
    public int f7534h;

    /* renamed from: i */
    public boolean f7535i;

    /* renamed from: j */
    public boolean f7536j;

    /* renamed from: k */
    public String f7537k;

    /* renamed from: l */
    public int f7538l;

    /* renamed from: m */
    public CharSequence f7539m;

    /* renamed from: n */
    public int f7540n;

    /* renamed from: o */
    public CharSequence f7541o;

    /* renamed from: p */
    public ArrayList f7542p;

    /* renamed from: q */
    public ArrayList f7543q;

    /* renamed from: r */
    public boolean f7544r;

    /* renamed from: s */
    public ArrayList f7545s;

    /* renamed from: androidx.fragment.app.o0$a */
    public static final class a {

        /* renamed from: a */
        public int f7546a;

        /* renamed from: b */
        public Fragment f7547b;

        /* renamed from: c */
        public boolean f7548c;

        /* renamed from: d */
        public int f7549d;

        /* renamed from: e */
        public int f7550e;

        /* renamed from: f */
        public int f7551f;

        /* renamed from: g */
        public int f7552g;

        /* renamed from: h */
        public Lifecycle.State f7553h;

        /* renamed from: i */
        public Lifecycle.State f7554i;

        public a() {
        }

        public a(int i11, Fragment fragment) {
            this.f7546a = i11;
            this.f7547b = fragment;
            this.f7548c = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f7553h = state;
            this.f7554i = state;
        }

        public a(int i11, Fragment fragment, boolean z11) {
            this.f7546a = i11;
            this.f7547b = fragment;
            this.f7548c = z11;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f7553h = state;
            this.f7554i = state;
        }

        public a(a aVar) {
            this.f7546a = aVar.f7546a;
            this.f7547b = aVar.f7547b;
            this.f7548c = aVar.f7548c;
            this.f7549d = aVar.f7549d;
            this.f7550e = aVar.f7550e;
            this.f7551f = aVar.f7551f;
            this.f7552g = aVar.f7552g;
            this.f7553h = aVar.f7553h;
            this.f7554i = aVar.f7554i;
        }
    }

    public AbstractC2075o0(AbstractC2088u abstractC2088u, ClassLoader classLoader) {
        this.f7529c = new ArrayList();
        this.f7536j = true;
        this.f7544r = false;
        this.f7527a = abstractC2088u;
        this.f7528b = classLoader;
    }

    /* renamed from: b */
    public AbstractC2075o0 m10017b(int i11, Fragment fragment) {
        mo9923m(i11, fragment, null, 1);
        return this;
    }

    /* renamed from: c */
    public AbstractC2075o0 m10018c(int i11, Fragment fragment, String str) {
        mo9923m(i11, fragment, str, 1);
        return this;
    }

    /* renamed from: d */
    public final AbstractC2075o0 m10019d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.f7234I = viewGroup;
        return m10018c(viewGroup.getId(), fragment, str);
    }

    /* renamed from: e */
    public AbstractC2075o0 m10020e(Fragment fragment, String str) {
        mo9923m(0, fragment, str, 1);
        return this;
    }

    /* renamed from: f */
    public void m10021f(a aVar) {
        this.f7529c.add(aVar);
        aVar.f7549d = this.f7530d;
        aVar.f7550e = this.f7531e;
        aVar.f7551f = this.f7532f;
        aVar.f7552g = this.f7533g;
    }

    /* renamed from: g */
    public AbstractC2075o0 m10022g(String str) {
        if (!this.f7536j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f7535i = true;
        this.f7537k = str;
        return this;
    }

    /* renamed from: h */
    public abstract int mo9919h();

    /* renamed from: i */
    public abstract int mo9920i();

    /* renamed from: j */
    public abstract void mo9921j();

    /* renamed from: k */
    public abstract void mo9922k();

    /* renamed from: l */
    public AbstractC2075o0 m10023l() {
        if (this.f7535i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f7536j = false;
        return this;
    }

    /* renamed from: m */
    public void mo9923m(int i11, Fragment fragment, String str, int i12) {
        String str2 = fragment.f7244S;
        if (str2 != null) {
            FragmentStrictMode.m10090f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.f7226A;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.f7226A + " now " + str);
            }
            fragment.f7226A = str;
        }
        if (i11 != 0) {
            if (i11 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i13 = fragment.f7279y;
            if (i13 != 0 && i13 != i11) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.f7279y + " now " + i11);
            }
            fragment.f7279y = i11;
            fragment.f7280z = i11;
        }
        m10021f(new a(i12, fragment));
    }

    /* renamed from: n */
    public AbstractC2075o0 mo9924n(Fragment fragment) {
        m10021f(new a(4, fragment));
        return this;
    }

    /* renamed from: o */
    public AbstractC2075o0 mo9925o(Fragment fragment) {
        m10021f(new a(3, fragment));
        return this;
    }

    /* renamed from: p */
    public AbstractC2075o0 m10024p(int i11, Fragment fragment) {
        return m10025q(i11, fragment, null);
    }

    /* renamed from: q */
    public AbstractC2075o0 m10025q(int i11, Fragment fragment, String str) {
        if (i11 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        mo9923m(i11, fragment, str, 2);
        return this;
    }

    /* renamed from: r */
    public AbstractC2075o0 m10026r(boolean z11, Runnable runnable) {
        if (!z11) {
            m10023l();
        }
        if (this.f7545s == null) {
            this.f7545s = new ArrayList();
        }
        this.f7545s.add(runnable);
        return this;
    }

    /* renamed from: s */
    public AbstractC2075o0 m10027s(int i11, int i12, int i13, int i14) {
        this.f7530d = i11;
        this.f7531e = i12;
        this.f7532f = i13;
        this.f7533g = i14;
        return this;
    }

    /* renamed from: t */
    public AbstractC2075o0 mo9926t(Fragment fragment) {
        m10021f(new a(8, fragment));
        return this;
    }

    /* renamed from: u */
    public AbstractC2075o0 m10028u(boolean z11) {
        this.f7544r = z11;
        return this;
    }

    /* renamed from: v */
    public AbstractC2075o0 mo9927v(Fragment fragment) {
        m10021f(new a(5, fragment));
        return this;
    }

    public AbstractC2075o0(AbstractC2088u abstractC2088u, ClassLoader classLoader, AbstractC2075o0 abstractC2075o0) {
        this(abstractC2088u, classLoader);
        Iterator it = abstractC2075o0.f7529c.iterator();
        while (it.hasNext()) {
            this.f7529c.add(new a((a) it.next()));
        }
        this.f7530d = abstractC2075o0.f7530d;
        this.f7531e = abstractC2075o0.f7531e;
        this.f7532f = abstractC2075o0.f7532f;
        this.f7533g = abstractC2075o0.f7533g;
        this.f7534h = abstractC2075o0.f7534h;
        this.f7535i = abstractC2075o0.f7535i;
        this.f7536j = abstractC2075o0.f7536j;
        this.f7537k = abstractC2075o0.f7537k;
        this.f7540n = abstractC2075o0.f7540n;
        this.f7541o = abstractC2075o0.f7541o;
        this.f7538l = abstractC2075o0.f7538l;
        this.f7539m = abstractC2075o0.f7539m;
        if (abstractC2075o0.f7542p != null) {
            ArrayList arrayList = new ArrayList();
            this.f7542p = arrayList;
            arrayList.addAll(abstractC2075o0.f7542p);
        }
        if (abstractC2075o0.f7543q != null) {
            ArrayList arrayList2 = new ArrayList();
            this.f7543q = arrayList2;
            arrayList2.addAll(abstractC2075o0.f7543q);
        }
        this.f7544r = abstractC2075o0.f7544r;
    }
}
