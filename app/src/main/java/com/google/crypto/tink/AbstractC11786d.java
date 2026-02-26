package com.google.crypto.tink;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0;
import e30.AbstractC14128d;
import j30.C17426x;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import p315j$.util.concurrent.ConcurrentHashMap;
import x20.C22886i;
import x20.InterfaceC22884g;
import x20.InterfaceC22895r;

/* renamed from: com.google.crypto.tink.d */
/* loaded from: classes.dex */
public abstract class AbstractC11786d {

    /* renamed from: a */
    public static final Logger f35784a = Logger.getLogger(AbstractC11786d.class.getName());

    /* renamed from: b */
    public static final AtomicReference f35785b = new AtomicReference(new C22886i());

    /* renamed from: c */
    public static final ConcurrentMap f35786c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final ConcurrentMap f35787d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final ConcurrentMap f35788e = new ConcurrentHashMap();

    /* renamed from: f */
    public static final ConcurrentMap f35789f = new ConcurrentHashMap();

    /* renamed from: g */
    public static final ConcurrentMap f35790g = new ConcurrentHashMap();

    /* renamed from: com.google.crypto.tink.d$a */
    public class a implements b {

        /* renamed from: a */
        public final /* synthetic */ AbstractC14128d f35791a;

        public a(AbstractC14128d abstractC14128d) {
            this.f35791a = abstractC14128d;
        }
    }

    /* renamed from: com.google.crypto.tink.d$b */
    public interface b {
    }

    /* renamed from: a */
    public static b m41985a(AbstractC14128d abstractC14128d) {
        return new a(abstractC14128d);
    }

    /* renamed from: b */
    public static synchronized void m41986b(String str, Map map, boolean z11) {
        if (z11) {
            try {
                ConcurrentMap concurrentMap = f35787d;
                if (concurrentMap.containsKey(str) && !((Boolean) concurrentMap.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                }
            } finally {
            }
        }
        if (z11) {
            if (((C22886i) f35785b.get()).m72540j(str)) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!f35790g.containsKey(entry.getKey())) {
                        throw new GeneralSecurityException("Attempted to register a new key template " + ((String) entry.getKey()) + " from an existing key manager of type " + str);
                    }
                }
            } else {
                for (Map.Entry entry2 : map.entrySet()) {
                    if (f35790g.containsKey(entry2.getKey())) {
                        throw new GeneralSecurityException("Attempted overwrite of a registered key template " + ((String) entry2.getKey()));
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public static Class m41987c(Class cls) {
        InterfaceC22895r interfaceC22895r = (InterfaceC22895r) f35789f.get(cls);
        if (interfaceC22895r == null) {
            return null;
        }
        return interfaceC22895r.mo15678b();
    }

    /* renamed from: d */
    public static Object m41988d(KeyData keyData, Class cls) {
        return m41989e(keyData.m42007N(), keyData.m42008O(), cls);
    }

    /* renamed from: e */
    public static Object m41989e(String str, ByteString byteString, Class cls) {
        return ((C22886i) f35785b.get()).m72534c(str, cls).mo72525c(byteString);
    }

    /* renamed from: f */
    public static Object m41990f(String str, byte[] bArr, Class cls) {
        return m41989e(str, ByteString.copyFrom(bArr), cls);
    }

    /* renamed from: g */
    public static InterfaceC22884g m41991g(String str) {
        return ((C22886i) f35785b.get()).m72537f(str);
    }

    /* renamed from: h */
    public static synchronized Map m41992h() {
        return Collections.unmodifiableMap(f35790g);
    }

    /* renamed from: i */
    public static synchronized InterfaceC11884j0 m41993i(C17426x c17426x) {
        InterfaceC22884g interfaceC22884gM41991g;
        interfaceC22884gM41991g = m41991g(c17426x.m56927N());
        if (!((Boolean) f35787d.get(c17426x.m56927N())).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + c17426x.m56927N());
        }
        return interfaceC22884gM41991g.mo72526d(c17426x.m56928O());
    }

    /* renamed from: j */
    public static synchronized KeyData m41994j(C17426x c17426x) {
        InterfaceC22884g interfaceC22884gM41991g;
        interfaceC22884gM41991g = m41991g(c17426x.m56927N());
        if (!((Boolean) f35787d.get(c17426x.m56927N())).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + c17426x.m56927N());
        }
        return interfaceC22884gM41991g.mo72523a(c17426x.m56928O());
    }

    /* renamed from: k */
    public static synchronized void m41995k(AbstractC14128d abstractC14128d, boolean z11) {
        try {
            if (abstractC14128d == null) {
                throw new IllegalArgumentException("key manager must be non-null.");
            }
            AtomicReference atomicReference = f35785b;
            C22886i c22886i = new C22886i((C22886i) atomicReference.get());
            c22886i.m72538g(abstractC14128d);
            String strMo15657d = abstractC14128d.mo15657d();
            m41986b(strMo15657d, z11 ? abstractC14128d.mo15658f().mo15668c() : Collections.EMPTY_MAP, z11);
            if (!((C22886i) atomicReference.get()).m72540j(strMo15657d)) {
                f35786c.put(strMo15657d, m41985a(abstractC14128d));
                if (z11) {
                    m41996l(strMo15657d, abstractC14128d.mo15658f().mo15668c());
                }
            }
            f35787d.put(strMo15657d, Boolean.valueOf(z11));
            atomicReference.set(c22886i);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: l */
    public static void m41996l(String str, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            f35790g.put((String) entry.getKey(), KeyTemplate.m41932a(str, ((InterfaceC11884j0) ((AbstractC14128d.a.C23707a) entry.getValue()).f41786a).mo42311a(), ((AbstractC14128d.a.C23707a) entry.getValue()).f41787b));
        }
    }

    /* renamed from: m */
    public static synchronized void m41997m(InterfaceC22895r interfaceC22895r) {
        try {
            if (interfaceC22895r == null) {
                throw new IllegalArgumentException("wrapper must be non-null");
            }
            Class clsMo15679c = interfaceC22895r.mo15679c();
            ConcurrentMap concurrentMap = f35789f;
            if (concurrentMap.containsKey(clsMo15679c)) {
                InterfaceC22895r interfaceC22895r2 = (InterfaceC22895r) concurrentMap.get(clsMo15679c);
                if (!interfaceC22895r.getClass().getName().equals(interfaceC22895r2.getClass().getName())) {
                    f35784a.warning("Attempted overwrite of a registered PrimitiveWrapper for type " + clsMo15679c);
                    throw new GeneralSecurityException(String.format("PrimitiveWrapper for primitive (%s) is already registered to be %s, cannot be re-registered with %s", clsMo15679c.getName(), interfaceC22895r2.getClass().getName(), interfaceC22895r.getClass().getName()));
                }
            }
            concurrentMap.put(clsMo15679c, interfaceC22895r);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: n */
    public static Object m41998n(C11781c c11781c, Class cls) throws GeneralSecurityException {
        InterfaceC22895r interfaceC22895r = (InterfaceC22895r) f35789f.get(cls);
        if (interfaceC22895r == null) {
            throw new GeneralSecurityException("No wrapper found for " + c11781c.m41965g().getName());
        }
        if (interfaceC22895r.mo15678b().equals(c11781c.m41965g())) {
            return interfaceC22895r.mo15677a(c11781c);
        }
        throw new GeneralSecurityException("Wrong input primitive class, expected " + interfaceC22895r.mo15678b() + ", got " + c11781c.m41965g());
    }
}
