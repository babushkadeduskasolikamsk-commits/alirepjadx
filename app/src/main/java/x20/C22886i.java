package x20;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import e30.AbstractC14128d;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: x20.i */
/* loaded from: classes.dex */
public final class C22886i {

    /* renamed from: b */
    public static final Logger f67798b = Logger.getLogger(C22886i.class.getName());

    /* renamed from: a */
    public final ConcurrentMap f67799a;

    /* renamed from: x20.i$a */
    public class a implements b {

        /* renamed from: a */
        public final /* synthetic */ AbstractC14128d f67800a;

        public a(AbstractC14128d abstractC14128d) {
            this.f67800a = abstractC14128d;
        }

        @Override // x20.C22886i.b
        /* renamed from: a */
        public Class mo72541a() {
            return this.f67800a.getClass();
        }

        @Override // x20.C22886i.b
        /* renamed from: b */
        public Set mo72542b() {
            return this.f67800a.m50012i();
        }

        @Override // x20.C22886i.b
        /* renamed from: c */
        public InterfaceC22884g mo72543c(Class cls) throws GeneralSecurityException {
            try {
                return new C22885h(this.f67800a, cls);
            } catch (IllegalArgumentException e11) {
                throw new GeneralSecurityException("Primitive type not supported", e11);
            }
        }

        @Override // x20.C22886i.b
        /* renamed from: d */
        public InterfaceC22884g mo72544d() {
            AbstractC14128d abstractC14128d = this.f67800a;
            return new C22885h(abstractC14128d, abstractC14128d.m50009b());
        }
    }

    /* renamed from: x20.i$b */
    public interface b {
        /* renamed from: a */
        Class mo72541a();

        /* renamed from: b */
        Set mo72542b();

        /* renamed from: c */
        InterfaceC22884g mo72543c(Class cls);

        /* renamed from: d */
        InterfaceC22884g mo72544d();
    }

    public C22886i(C22886i c22886i) {
        this.f67799a = new ConcurrentHashMap(c22886i.f67799a);
    }

    /* renamed from: a */
    public static Object m72531a(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: b */
    public static b m72532b(AbstractC14128d abstractC14128d) {
        return new a(abstractC14128d);
    }

    /* renamed from: i */
    public static String m72533i(Set set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = set.iterator();
        boolean z11 = true;
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            if (!z11) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            sb2.append(cls.getCanonicalName());
            z11 = false;
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public InterfaceC22884g m72534c(String str, Class cls) {
        return m72536e(str, (Class) m72531a(cls));
    }

    /* renamed from: d */
    public final synchronized b m72535d(String str) {
        if (!this.f67799a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (b) this.f67799a.get(str);
    }

    /* renamed from: e */
    public final InterfaceC22884g m72536e(String str, Class cls) throws GeneralSecurityException {
        b bVarM72535d = m72535d(str);
        if (cls == null) {
            return bVarM72535d.mo72544d();
        }
        if (bVarM72535d.mo72542b().contains(cls)) {
            return bVarM72535d.mo72543c(cls);
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + bVarM72535d.mo72541a() + ", supported primitives: " + m72533i(bVarM72535d.mo72542b()));
    }

    /* renamed from: f */
    public InterfaceC22884g m72537f(String str) {
        return m72535d(str).mo72544d();
    }

    /* renamed from: g */
    public synchronized void m72538g(AbstractC14128d abstractC14128d) {
        if (!abstractC14128d.mo50008a().isCompatible()) {
            throw new GeneralSecurityException("failed to register key manager " + abstractC14128d.getClass() + " as it is not FIPS compatible.");
        }
        m72539h(m72532b(abstractC14128d), false);
    }

    /* renamed from: h */
    public final synchronized void m72539h(b bVar, boolean z11) {
        try {
            String strMo72524b = bVar.mo72544d().mo72524b();
            b bVar2 = (b) this.f67799a.get(strMo72524b);
            if (bVar2 != null && !bVar2.mo72541a().equals(bVar.mo72541a())) {
                f67798b.warning("Attempted overwrite of a registered key manager for key type " + strMo72524b);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strMo72524b, bVar2.mo72541a().getName(), bVar.mo72541a().getName()));
            }
            if (z11) {
                this.f67799a.put(strMo72524b, bVar);
            } else {
                this.f67799a.putIfAbsent(strMo72524b, bVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: j */
    public boolean m72540j(String str) {
        return this.f67799a.containsKey(str);
    }

    public C22886i() {
        this.f67799a = new ConcurrentHashMap();
    }
}
