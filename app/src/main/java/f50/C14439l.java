package f50;

import com.adjust.sdk.Constants;
import com.google.firebase.remoteconfig.InterfaceC12260n;
import com.google.firebase.remoteconfig.internal.C12249b;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import n00.InterfaceC19270d;
import org.json.JSONException;

/* renamed from: f50.l */
/* loaded from: classes.dex */
public class C14439l {

    /* renamed from: e */
    public static final Charset f42721e = Charset.forName(Constants.ENCODING);

    /* renamed from: f */
    public static final Pattern f42722f = Pattern.compile("^(1|true|t|yes|y|on)$", 2);

    /* renamed from: g */
    public static final Pattern f42723g = Pattern.compile("^(0|false|f|no|n|off|)$", 2);

    /* renamed from: a */
    public final Set f42724a = new HashSet();

    /* renamed from: b */
    public final Executor f42725b;

    /* renamed from: c */
    public final C14432e f42726c;

    /* renamed from: d */
    public final C14432e f42727d;

    public C14439l(Executor executor, C14432e c14432e, C14432e c14432e2) {
        this.f42725b = executor;
        this.f42726c = c14432e;
        this.f42727d = c14432e2;
    }

    /* renamed from: e */
    public static C12249b m50842e(C14432e c14432e) {
        return c14432e.m50835f();
    }

    /* renamed from: f */
    public static Set m50843f(C14432e c14432e) {
        HashSet hashSet = new HashSet();
        C12249b c12249bM50842e = m50842e(c14432e);
        if (c12249bM50842e != null) {
            Iterator<String> itKeys = c12249bM50842e.m44204g().keys();
            while (itKeys.hasNext()) {
                hashSet.add(itKeys.next());
            }
        }
        return hashSet;
    }

    /* renamed from: h */
    public static TreeSet m50844h(String str, C12249b c12249b) {
        TreeSet treeSet = new TreeSet();
        Iterator<String> itKeys = c12249b.m44204g().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next.startsWith(str)) {
                treeSet.add(next);
            }
        }
        return treeSet;
    }

    /* renamed from: j */
    public static String m50845j(C14432e c14432e, String str) {
        C12249b c12249bM50842e = m50842e(c14432e);
        if (c12249bM50842e == null) {
            return null;
        }
        try {
            return c12249bM50842e.m44204g().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: l */
    public static void m50846l(String str, String str2) {
        String.format("No value of type '%s' exists for parameter key '%s'.", str2, str);
    }

    /* renamed from: b */
    public void m50847b(InterfaceC19270d interfaceC19270d) {
        synchronized (this.f42724a) {
            this.f42724a.add(interfaceC19270d);
        }
    }

    /* renamed from: c */
    public final void m50848c(final String str, final C12249b c12249b) {
        if (c12249b == null) {
            return;
        }
        synchronized (this.f42724a) {
            try {
                for (final InterfaceC19270d interfaceC19270d : this.f42724a) {
                    this.f42725b.execute(new Runnable() { // from class: f50.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC19270d.accept(str, c12249b);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public Map m50849d() {
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(m50843f(this.f42726c));
        hashSet.addAll(m50843f(this.f42727d));
        HashMap map = new HashMap();
        for (String str : hashSet) {
            map.put(str, m50852k(str));
        }
        return map;
    }

    /* renamed from: g */
    public Set m50850g(String str) {
        if (str == null) {
            str = "";
        }
        TreeSet treeSet = new TreeSet();
        C12249b c12249bM50842e = m50842e(this.f42726c);
        if (c12249bM50842e != null) {
            treeSet.addAll(m50844h(str, c12249bM50842e));
        }
        C12249b c12249bM50842e2 = m50842e(this.f42727d);
        if (c12249bM50842e2 != null) {
            treeSet.addAll(m50844h(str, c12249bM50842e2));
        }
        return treeSet;
    }

    /* renamed from: i */
    public String m50851i(String str) {
        String strM50845j = m50845j(this.f42726c, str);
        if (strM50845j != null) {
            m50848c(str, m50842e(this.f42726c));
            return strM50845j;
        }
        String strM50845j2 = m50845j(this.f42727d, str);
        if (strM50845j2 != null) {
            return strM50845j2;
        }
        m50846l(str, "String");
        return "";
    }

    /* renamed from: k */
    public InterfaceC12260n m50852k(String str) {
        String strM50845j = m50845j(this.f42726c, str);
        if (strM50845j != null) {
            m50848c(str, m50842e(this.f42726c));
            return new C14444q(strM50845j, 2);
        }
        String strM50845j2 = m50845j(this.f42727d, str);
        if (strM50845j2 != null) {
            return new C14444q(strM50845j2, 1);
        }
        m50846l(str, "FirebaseRemoteConfigValue");
        return new C14444q("", 0);
    }
}
