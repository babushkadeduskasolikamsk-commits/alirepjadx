package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.support.v4.media.AbstractC0272a;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.engine.C8355i;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.manager.C8437n;
import com.bumptech.glide.manager.InterfaceC8426c;
import com.bumptech.glide.request.C8448g;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p249gv.InterfaceC14970h;
import p474ov.AbstractC19976a;
import p474ov.C19979d;
import p533qv.C20532g;
import p533qv.InterfaceC20534i;
import tv.AbstractC21945k;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.c */
/* loaded from: classes.dex */
public class ComponentCallbacks2C8299c implements ComponentCallbacks2 {

    /* renamed from: k */
    public static volatile ComponentCallbacks2C8299c f25491k;

    /* renamed from: l */
    public static volatile boolean f25492l;

    /* renamed from: a */
    public final C8355i f25493a;

    /* renamed from: b */
    public final InterfaceC8339d f25494b;

    /* renamed from: c */
    public final InterfaceC14970h f25495c;

    /* renamed from: d */
    public final C8301e f25496d;

    /* renamed from: e */
    public final InterfaceC8337b f25497e;

    /* renamed from: f */
    public final C8437n f25498f;

    /* renamed from: g */
    public final InterfaceC8426c f25499g;

    /* renamed from: i */
    public final a f25501i;

    /* renamed from: h */
    public final List f25500h = new ArrayList();

    /* renamed from: j */
    public MemoryCategory f25502j = MemoryCategory.NORMAL;

    /* renamed from: com.bumptech.glide.c$a */
    public interface a {
        C8448g build();
    }

    public ComponentCallbacks2C8299c(Context context, C8355i c8355i, InterfaceC14970h interfaceC14970h, InterfaceC8339d interfaceC8339d, InterfaceC8337b interfaceC8337b, C8437n c8437n, InterfaceC8426c interfaceC8426c, int i11, a aVar, Map map, List list, List list2, AbstractC19976a abstractC19976a, C8302f c8302f) {
        this.f25493a = c8355i;
        this.f25494b = interfaceC8339d;
        this.f25497e = interfaceC8337b;
        this.f25495c = interfaceC14970h;
        this.f25498f = c8437n;
        this.f25499g = interfaceC8426c;
        this.f25501i = aVar;
        this.f25496d = new C8301e(context, interfaceC8337b, AbstractC8306h.m31275d(this, list2, abstractC19976a), new C20532g(), aVar, map, list, c8355i, c8302f, i11);
    }

    /* renamed from: a */
    public static void m31202a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f25492l) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        f25492l = true;
        try {
            m31208o(context, generatedAppGlideModule);
        } finally {
            f25492l = false;
        }
    }

    /* renamed from: c */
    public static ComponentCallbacks2C8299c m31203c(Context context) {
        if (f25491k == null) {
            GeneratedAppGlideModule generatedAppGlideModuleM31204d = m31204d(context.getApplicationContext());
            synchronized (ComponentCallbacks2C8299c.class) {
                try {
                    if (f25491k == null) {
                        m31202a(context, generatedAppGlideModuleM31204d);
                    }
                } finally {
                }
            }
        }
        return f25491k;
    }

    /* renamed from: d */
    public static GeneratedAppGlideModule m31204d(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            Log.isLoggable("Glide", 5);
            return null;
        } catch (IllegalAccessException e11) {
            m31210t(e11);
            return null;
        } catch (InstantiationException e12) {
            m31210t(e12);
            return null;
        } catch (NoSuchMethodException e13) {
            m31210t(e13);
            return null;
        } catch (InvocationTargetException e14) {
            m31210t(e14);
            return null;
        }
    }

    /* renamed from: j */
    public static File m31205j(Context context) {
        return m31206k(context, "image_manager_disk_cache");
    }

    /* renamed from: k */
    public static File m31206k(Context context, String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            if (Log.isLoggable("Glide", 6)) {
                Log.e("Glide", "default disk cache dir is null");
            }
            return null;
        }
        File file = new File(cacheDir, str);
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    /* renamed from: n */
    public static C8437n m31207n(Context context) {
        AbstractC21945k.m70054e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m31203c(context).m31222m();
    }

    /* renamed from: o */
    public static void m31208o(Context context, GeneratedAppGlideModule generatedAppGlideModule) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        m31209p(context, new C8300d(), generatedAppGlideModule);
    }

    /* renamed from: p */
    public static void m31209p(Context context, C8300d c8300d, GeneratedAppGlideModule generatedAppGlideModule) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Context applicationContext = context.getApplicationContext();
        List listM64243b = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.mo31180c()) {
            listM64243b = new C19979d(applicationContext).m64243b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.mo31177d().isEmpty()) {
            generatedAppGlideModule.mo31177d();
            Iterator it = listM64243b.iterator();
            if (it.hasNext()) {
                AbstractC0272a.m854a(it.next());
                throw null;
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = listM64243b.iterator();
            if (it2.hasNext()) {
                AbstractC0272a.m854a(it2.next());
                throw null;
            }
        }
        c8300d.m31234g(generatedAppGlideModule != null ? generatedAppGlideModule.mo31178e() : null);
        Iterator it3 = listM64243b.iterator();
        if (it3.hasNext()) {
            AbstractC0272a.m854a(it3.next());
            throw null;
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo17212b(applicationContext, c8300d);
        }
        ComponentCallbacks2C8299c componentCallbacks2C8299cM31228a = c8300d.m31228a(applicationContext, listM64243b, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(componentCallbacks2C8299cM31228a);
        f25491k = componentCallbacks2C8299cM31228a;
    }

    /* renamed from: t */
    public static void m31210t(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* renamed from: w */
    public static ComponentCallbacks2C8308j m31211w(Context context) {
        return m31207n(context).m31775f(context);
    }

    /* renamed from: x */
    public static ComponentCallbacks2C8308j m31212x(View view) {
        return m31207n(view.getContext()).m31776g(view);
    }

    /* renamed from: y */
    public static ComponentCallbacks2C8308j m31213y(Fragment fragment) {
        return m31207n(fragment.m9594j2()).m31777h(fragment);
    }

    /* renamed from: z */
    public static ComponentCallbacks2C8308j m31214z(FragmentActivity fragmentActivity) {
        return m31207n(fragmentActivity).m31778i(fragmentActivity);
    }

    /* renamed from: b */
    public void m31215b() {
        AbstractC21946l.m70056b();
        this.f25495c.clearMemory();
        this.f25494b.clearMemory();
        this.f25497e.clearMemory();
    }

    /* renamed from: e */
    public InterfaceC8337b m31216e() {
        return this.f25497e;
    }

    /* renamed from: f */
    public InterfaceC8339d m31217f() {
        return this.f25494b;
    }

    /* renamed from: g */
    public InterfaceC8426c m31218g() {
        return this.f25499g;
    }

    /* renamed from: h */
    public Context m31219h() {
        return this.f25496d.getBaseContext();
    }

    /* renamed from: i */
    public C8301e m31220i() {
        return this.f25496d;
    }

    /* renamed from: l */
    public Registry m31221l() {
        return this.f25496d.m31243i();
    }

    /* renamed from: m */
    public C8437n m31222m() {
        return this.f25498f;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m31215b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i11) {
        m31226u(i11);
    }

    /* renamed from: q */
    public void m31223q(ComponentCallbacks2C8308j componentCallbacks2C8308j) {
        synchronized (this.f25500h) {
            try {
                if (this.f25500h.contains(componentCallbacks2C8308j)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f25500h.add(componentCallbacks2C8308j);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: r */
    public boolean m31224r(InterfaceC20534i interfaceC20534i) {
        synchronized (this.f25500h) {
            try {
                Iterator it = this.f25500h.iterator();
                while (it.hasNext()) {
                    if (((ComponentCallbacks2C8308j) it.next()).m31312D(interfaceC20534i)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: s */
    public MemoryCategory m31225s(MemoryCategory memoryCategory) {
        AbstractC21946l.m70056b();
        this.f25495c.setSizeMultiplier(memoryCategory.getMultiplier());
        this.f25494b.setSizeMultiplier(memoryCategory.getMultiplier());
        MemoryCategory memoryCategory2 = this.f25502j;
        this.f25502j = memoryCategory;
        return memoryCategory2;
    }

    /* renamed from: u */
    public void m31226u(int i11) {
        AbstractC21946l.m70056b();
        synchronized (this.f25500h) {
            try {
                Iterator it = this.f25500h.iterator();
                while (it.hasNext()) {
                    ((ComponentCallbacks2C8308j) it.next()).onTrimMemory(i11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f25495c.mo52368a(i11);
        this.f25494b.mo31454a(i11);
        this.f25497e.mo31448a(i11);
    }

    /* renamed from: v */
    public void m31227v(ComponentCallbacks2C8308j componentCallbacks2C8308j) {
        synchronized (this.f25500h) {
            try {
                if (!this.f25500h.contains(componentCallbacks2C8308j)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f25500h.remove(componentCallbacks2C8308j);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
