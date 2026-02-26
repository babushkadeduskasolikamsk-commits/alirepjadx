package s20;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.play.core.splitinstall.internal.AbstractC11188l;
import com.google.android.play.core.splitinstall.internal.C11166a1;
import com.google.android.play.core.splitinstall.internal.C11172d;
import com.google.android.play.core.splitinstall.internal.C11178g;
import com.google.android.play.core.splitinstall.internal.C11182i;
import com.google.android.play.core.splitinstall.internal.InterfaceC11184j;
import com.google.android.play.core.splitinstall.internal.zzbh;
import com.google.android.play.core.splitinstall.zzo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p030b2.AbstractC3269r;
import t20.AbstractC21699k0;
import t20.C21701l0;
import t20.C21711q0;
import t20.C21715t;

/* renamed from: s20.a */
/* loaded from: classes.dex */
public class C21385a {

    /* renamed from: e */
    public static final AtomicReference f63346e = new AtomicReference(null);

    /* renamed from: a */
    public final C21390f f63347a;

    /* renamed from: b */
    public final C21715t f63348b;

    /* renamed from: c */
    public final Set f63349c = new HashSet();

    /* renamed from: d */
    public final C21386b f63350d;

    public C21385a(Context context) {
        try {
            C21390f c21390f = new C21390f(context);
            this.f63347a = c21390f;
            this.f63350d = new C21386b(c21390f);
            this.f63348b = new C21715t(context);
        } catch (PackageManager.NameNotFoundException e11) {
            throw new zzbh("Failed to initialize FileStorage", e11);
        }
    }

    /* renamed from: a */
    public static boolean m68666a(Context context) {
        return m68673k(context, false);
    }

    /* renamed from: b */
    public static boolean m68667b(Context context) {
        if (m68674l()) {
            return false;
        }
        C21385a c21385a = (C21385a) f63346e.get();
        if (c21385a != null) {
            return c21385a.f63350d.m68680b(context, c21385a.m68675h());
        }
        if (context.getApplicationContext() != null) {
            m68666a(context.getApplicationContext());
        }
        return m68666a(context);
    }

    /* renamed from: f */
    public static boolean m68671f(Context context) {
        return m68673k(context, true);
    }

    /* renamed from: g */
    public static boolean m68672g() {
        return f63346e.get() != null;
    }

    /* renamed from: k */
    public static boolean m68673k(Context context, boolean z11) {
        boolean z12;
        final Context context2;
        if (m68674l()) {
            return false;
        }
        AtomicReference atomicReference = f63346e;
        C21385a c21385a = new C21385a(context);
        while (true) {
            if (AbstractC3269r.m14909a(atomicReference, null, c21385a)) {
                z12 = true;
                break;
            }
            if (atomicReference.get() != null) {
                z12 = false;
                break;
            }
        }
        C21385a c21385a2 = (C21385a) f63346e.get();
        if (z12) {
            context2 = context;
            zzo.INSTANCE.zzb(new C11178g(context2, AbstractC21389e.m68683a(), new C11182i(context, c21385a2.f63347a, new C11172d()), c21385a2.f63347a, new C21404t()));
            AbstractC21699k0.m69498b(new C21401q(c21385a2));
            AbstractC21389e.m68683a().execute(new Runnable() { // from class: s20.p
                @Override // java.lang.Runnable
                public final void run() {
                    Context context3 = context2;
                    AtomicReference atomicReference2 = C21385a.f63346e;
                    try {
                        C21711q0.m69511g(context3).m40526c(true);
                    } catch (SecurityException unused) {
                        Log.e("SplitCompat", "Failed to set broadcast receiver to always on.");
                    }
                }
            });
        } else {
            context2 = context;
        }
        try {
            c21385a2.m68677j(context2, z11);
            return true;
        } catch (Exception e11) {
            Log.e("SplitCompat", "Error installing additional splits", e11);
            return false;
        }
    }

    /* renamed from: l */
    public static boolean m68674l() {
        return false;
    }

    /* renamed from: h */
    public final Set m68675h() {
        HashSet hashSet;
        synchronized (this.f63349c) {
            hashSet = new HashSet(this.f63349c);
        }
        return hashSet;
    }

    /* renamed from: i */
    public final void m68676i(Set set) throws IOException {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C21390f.m68684l(this.f63347a.m68696g((String) it.next()));
        }
        this.f63348b.m69515b();
    }

    /* renamed from: j */
    public final synchronized void m68677j(Context context, boolean z11) {
        ZipFile zipFile;
        try {
            if (z11) {
                this.f63347a.m68700k();
            } else {
                AbstractC21389e.m68683a().execute(new RunnableC21402r(this));
            }
            String packageName = context.getPackageName();
            try {
                String[] strArr = context.getPackageManager().getPackageInfo(packageName, 0).splitNames;
                List<String> arrayList = strArr == null ? new ArrayList() : Arrays.asList(strArr);
                Set<AbstractC21405u> setM68699j = this.f63347a.m68699j();
                Set setM69514a = this.f63348b.m69514a();
                HashSet hashSet = new HashSet();
                Iterator it = setM68699j.iterator();
                while (it.hasNext()) {
                    String strMo68682b = ((AbstractC21405u) it.next()).mo68682b();
                    if (arrayList.contains(strMo68682b) || setM69514a.contains(C21701l0.m69499b(strMo68682b))) {
                        hashSet.add(strMo68682b);
                        it.remove();
                    }
                }
                if (z11) {
                    m68676i(hashSet);
                } else if (!hashSet.isEmpty()) {
                    AbstractC21389e.m68683a().execute(new RunnableC21403s(this, hashSet));
                }
                HashSet hashSet2 = new HashSet();
                Iterator it2 = setM68699j.iterator();
                while (it2.hasNext()) {
                    String strMo68682b2 = ((AbstractC21405u) it2.next()).mo68682b();
                    if (!C21701l0.m69500e(strMo68682b2)) {
                        hashSet2.add(strMo68682b2);
                    }
                }
                for (String str : arrayList) {
                    if (!C21701l0.m69500e(str)) {
                        hashSet2.add(str);
                    }
                }
                HashSet<AbstractC21405u> hashSet3 = new HashSet(setM68699j.size());
                for (AbstractC21405u abstractC21405u : setM68699j) {
                    String strMo68682b3 = abstractC21405u.mo68682b();
                    C11166a1 c11166a1 = C21701l0.f64092c;
                    if (strMo68682b3.startsWith("config.") || hashSet2.contains(C21701l0.m69499b(abstractC21405u.mo68682b()))) {
                        hashSet3.add(abstractC21405u);
                    }
                }
                C21399o c21399o = new C21399o(this.f63347a);
                InterfaceC11184j interfaceC11184jM40487a = AbstractC11188l.m40487a();
                ClassLoader classLoader = context.getClassLoader();
                if (z11) {
                    interfaceC11184jM40487a.mo40452b(classLoader, c21399o.m68715c());
                } else {
                    Iterator it3 = hashSet3.iterator();
                    while (it3.hasNext()) {
                        Set setM68714b = c21399o.m68714b((AbstractC21405u) it3.next());
                        if (setM68714b == null) {
                            it3.remove();
                        } else {
                            interfaceC11184jM40487a.mo40452b(classLoader, setM68714b);
                        }
                    }
                }
                HashSet hashSet4 = new HashSet();
                for (AbstractC21405u abstractC21405u2 : hashSet3) {
                    try {
                        zipFile = new ZipFile(abstractC21405u2.mo68681a());
                        try {
                            ZipEntry entry = zipFile.getEntry("classes.dex");
                            zipFile.close();
                            if (entry == null || interfaceC11184jM40487a.mo40451a(classLoader, this.f63347a.m68690a(abstractC21405u2.mo68682b()), abstractC21405u2.mo68681a(), z11)) {
                                hashSet4.add(abstractC21405u2.mo68681a());
                            } else {
                                "split was not installed ".concat(abstractC21405u2.mo68681a().toString());
                            }
                        } catch (IOException e11) {
                            e = e11;
                            if (zipFile != null) {
                                try {
                                    zipFile.close();
                                } catch (IOException e12) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e12);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            throw e;
                        }
                    } catch (IOException e13) {
                        e = e13;
                        zipFile = null;
                    }
                }
                this.f63350d.m68679a(context, hashSet4);
                HashSet hashSet5 = new HashSet();
                for (AbstractC21405u abstractC21405u3 : hashSet3) {
                    if (hashSet4.contains(abstractC21405u3.mo68681a())) {
                        abstractC21405u3.mo68682b();
                        hashSet5.add(abstractC21405u3.mo68682b());
                    } else {
                        abstractC21405u3.mo68682b();
                    }
                }
                synchronized (this.f63349c) {
                    this.f63349c.addAll(hashSet5);
                }
            } catch (PackageManager.NameNotFoundException e14) {
                throw new IOException(String.format("Cannot load data for application '%s'", packageName), e14);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
