package retrofit2;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import okhttp3.AbstractC19771z;
import okhttp3.C19729s;
import okhttp3.C19768w;
import p315j$.util.Objects;

/* renamed from: retrofit2.o */
/* loaded from: classes6.dex */
public abstract class AbstractC20794o {

    /* renamed from: retrofit2.o$a */
    public class a extends AbstractC20794o {
        public a() {
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo66553a(C20798s c20798s, Iterable iterable) {
            if (iterable == null) {
                return;
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                AbstractC20794o.this.mo66553a(c20798s, it.next());
            }
        }
    }

    /* renamed from: retrofit2.o$b */
    public class b extends AbstractC20794o {
        public b() {
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: a */
        public void mo66553a(C20798s c20798s, Object obj) {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i11 = 0; i11 < length; i11++) {
                AbstractC20794o.this.mo66553a(c20798s, Array.get(obj, i11));
            }
        }
    }

    /* renamed from: retrofit2.o$c */
    public static final class c extends AbstractC20794o {

        /* renamed from: a */
        public final Method f61439a;

        /* renamed from: b */
        public final int f61440b;

        /* renamed from: c */
        public final InterfaceC20786g f61441c;

        public c(Method method, int i11, InterfaceC20786g interfaceC20786g) {
            this.f61439a = method;
            this.f61440b = i11;
            this.f61441c = interfaceC20786g;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: a */
        public void mo66553a(C20798s c20798s, Object obj) {
            if (obj == null) {
                throw AbstractC20803x.m66637o(this.f61439a, this.f61440b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                c20798s.m66584l((AbstractC19771z) this.f61441c.mo66516a(obj));
            } catch (IOException e11) {
                throw AbstractC20803x.m66638p(this.f61439a, e11, this.f61440b, "Unable to convert " + obj + " to RequestBody", new Object[0]);
            }
        }
    }

    /* renamed from: retrofit2.o$d */
    public static final class d extends AbstractC20794o {

        /* renamed from: a */
        public final String f61442a;

        /* renamed from: b */
        public final InterfaceC20786g f61443b;

        /* renamed from: c */
        public final boolean f61444c;

        public d(String str, InterfaceC20786g interfaceC20786g, boolean z11) {
            Objects.requireNonNull(str, "name == null");
            this.f61442a = str;
            this.f61443b = interfaceC20786g;
            this.f61444c = z11;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: a */
        public void mo66553a(C20798s c20798s, Object obj) {
            String str;
            if (obj == null || (str = (String) this.f61443b.mo66516a(obj)) == null) {
                return;
            }
            c20798s.m66575a(this.f61442a, str, this.f61444c);
        }
    }

    /* renamed from: retrofit2.o$e */
    public static final class e extends AbstractC20794o {

        /* renamed from: a */
        public final Method f61445a;

        /* renamed from: b */
        public final int f61446b;

        /* renamed from: c */
        public final InterfaceC20786g f61447c;

        /* renamed from: d */
        public final boolean f61448d;

        public e(Method method, int i11, InterfaceC20786g interfaceC20786g, boolean z11) {
            this.f61445a = method;
            this.f61446b = i11;
            this.f61447c = interfaceC20786g;
            this.f61448d = z11;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo66553a(C20798s c20798s, Map map) {
            if (map == null) {
                throw AbstractC20803x.m66637o(this.f61445a, this.f61446b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw AbstractC20803x.m66637o(this.f61445a, this.f61446b, "Field map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw AbstractC20803x.m66637o(this.f61445a, this.f61446b, "Field map contained null value for key '" + str + "'.", new Object[0]);
                }
                String str2 = (String) this.f61447c.mo66516a(value);
                if (str2 == null) {
                    throw AbstractC20803x.m66637o(this.f61445a, this.f61446b, "Field map value '" + value + "' converted to null by " + this.f61447c.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                }
                c20798s.m66575a(str, str2, this.f61448d);
            }
        }
    }

    /* renamed from: retrofit2.o$f */
    public static final class f extends AbstractC20794o {

        /* renamed from: a */
        public final String f61449a;

        /* renamed from: b */
        public final InterfaceC20786g f61450b;

        public f(String str, InterfaceC20786g interfaceC20786g) {
            Objects.requireNonNull(str, "name == null");
            this.f61449a = str;
            this.f61450b = interfaceC20786g;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: a */
        public void mo66553a(C20798s c20798s, Object obj) {
            String str;
            if (obj == null || (str = (String) this.f61450b.mo66516a(obj)) == null) {
                return;
            }
            c20798s.m66576b(this.f61449a, str);
        }
    }

    /* renamed from: retrofit2.o$g */
    public static final class g extends AbstractC20794o {

        /* renamed from: a */
        public final Method f61451a;

        /* renamed from: b */
        public final int f61452b;

        /* renamed from: c */
        public final InterfaceC20786g f61453c;

        public g(Method method, int i11, InterfaceC20786g interfaceC20786g) {
            this.f61451a = method;
            this.f61452b = i11;
            this.f61453c = interfaceC20786g;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo66553a(C20798s c20798s, Map map) {
            if (map == null) {
                throw AbstractC20803x.m66637o(this.f61451a, this.f61452b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw AbstractC20803x.m66637o(this.f61451a, this.f61452b, "Header map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw AbstractC20803x.m66637o(this.f61451a, this.f61452b, "Header map contained null value for key '" + str + "'.", new Object[0]);
                }
                c20798s.m66576b(str, (String) this.f61453c.mo66516a(value));
            }
        }
    }

    /* renamed from: retrofit2.o$h */
    public static final class h extends AbstractC20794o {

        /* renamed from: a */
        public final Method f61454a;

        /* renamed from: b */
        public final int f61455b;

        public h(Method method, int i11) {
            this.f61454a = method;
            this.f61455b = i11;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo66553a(C20798s c20798s, C19729s c19729s) {
            if (c19729s == null) {
                throw AbstractC20803x.m66637o(this.f61454a, this.f61455b, "Headers parameter must not be null.", new Object[0]);
            }
            c20798s.m66577c(c19729s);
        }
    }

    /* renamed from: retrofit2.o$i */
    public static final class i extends AbstractC20794o {

        /* renamed from: a */
        public final Method f61456a;

        /* renamed from: b */
        public final int f61457b;

        /* renamed from: c */
        public final C19729s f61458c;

        /* renamed from: d */
        public final InterfaceC20786g f61459d;

        public i(Method method, int i11, C19729s c19729s, InterfaceC20786g interfaceC20786g) {
            this.f61456a = method;
            this.f61457b = i11;
            this.f61458c = c19729s;
            this.f61459d = interfaceC20786g;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: a */
        public void mo66553a(C20798s c20798s, Object obj) {
            if (obj == null) {
                return;
            }
            try {
                c20798s.m66578d(this.f61458c, (AbstractC19771z) this.f61459d.mo66516a(obj));
            } catch (IOException e11) {
                throw AbstractC20803x.m66637o(this.f61456a, this.f61457b, "Unable to convert " + obj + " to RequestBody", e11);
            }
        }
    }

    /* renamed from: retrofit2.o$j */
    public static final class j extends AbstractC20794o {

        /* renamed from: a */
        public final Method f61460a;

        /* renamed from: b */
        public final int f61461b;

        /* renamed from: c */
        public final InterfaceC20786g f61462c;

        /* renamed from: d */
        public final String f61463d;

        public j(Method method, int i11, InterfaceC20786g interfaceC20786g, String str) {
            this.f61460a = method;
            this.f61461b = i11;
            this.f61462c = interfaceC20786g;
            this.f61463d = str;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo66553a(C20798s c20798s, Map map) {
            if (map == null) {
                throw AbstractC20803x.m66637o(this.f61460a, this.f61461b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw AbstractC20803x.m66637o(this.f61460a, this.f61461b, "Part map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw AbstractC20803x.m66637o(this.f61460a, this.f61461b, "Part map contained null value for key '" + str + "'.", new Object[0]);
                }
                c20798s.m66578d(C19729s.m63261l("Content-Disposition", "form-data; name=\"" + str + "\"", "Content-Transfer-Encoding", this.f61463d), (AbstractC19771z) this.f61462c.mo66516a(value));
            }
        }
    }

    /* renamed from: retrofit2.o$k */
    public static final class k extends AbstractC20794o {

        /* renamed from: a */
        public final Method f61464a;

        /* renamed from: b */
        public final int f61465b;

        /* renamed from: c */
        public final String f61466c;

        /* renamed from: d */
        public final InterfaceC20786g f61467d;

        /* renamed from: e */
        public final boolean f61468e;

        public k(Method method, int i11, String str, InterfaceC20786g interfaceC20786g, boolean z11) {
            this.f61464a = method;
            this.f61465b = i11;
            Objects.requireNonNull(str, "name == null");
            this.f61466c = str;
            this.f61467d = interfaceC20786g;
            this.f61468e = z11;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: a */
        public void mo66553a(C20798s c20798s, Object obj) {
            if (obj != null) {
                c20798s.m66580f(this.f61466c, (String) this.f61467d.mo66516a(obj), this.f61468e);
                return;
            }
            throw AbstractC20803x.m66637o(this.f61464a, this.f61465b, "Path parameter \"" + this.f61466c + "\" value must not be null.", new Object[0]);
        }
    }

    /* renamed from: retrofit2.o$l */
    public static final class l extends AbstractC20794o {

        /* renamed from: a */
        public final String f61469a;

        /* renamed from: b */
        public final InterfaceC20786g f61470b;

        /* renamed from: c */
        public final boolean f61471c;

        public l(String str, InterfaceC20786g interfaceC20786g, boolean z11) {
            Objects.requireNonNull(str, "name == null");
            this.f61469a = str;
            this.f61470b = interfaceC20786g;
            this.f61471c = z11;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: a */
        public void mo66553a(C20798s c20798s, Object obj) {
            String str;
            if (obj == null || (str = (String) this.f61470b.mo66516a(obj)) == null) {
                return;
            }
            c20798s.m66581g(this.f61469a, str, this.f61471c);
        }
    }

    /* renamed from: retrofit2.o$m */
    public static final class m extends AbstractC20794o {

        /* renamed from: a */
        public final Method f61472a;

        /* renamed from: b */
        public final int f61473b;

        /* renamed from: c */
        public final InterfaceC20786g f61474c;

        /* renamed from: d */
        public final boolean f61475d;

        public m(Method method, int i11, InterfaceC20786g interfaceC20786g, boolean z11) {
            this.f61472a = method;
            this.f61473b = i11;
            this.f61474c = interfaceC20786g;
            this.f61475d = z11;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo66553a(C20798s c20798s, Map map) {
            if (map == null) {
                throw AbstractC20803x.m66637o(this.f61472a, this.f61473b, "Query map was null", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw AbstractC20803x.m66637o(this.f61472a, this.f61473b, "Query map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw AbstractC20803x.m66637o(this.f61472a, this.f61473b, "Query map contained null value for key '" + str + "'.", new Object[0]);
                }
                String str2 = (String) this.f61474c.mo66516a(value);
                if (str2 == null) {
                    throw AbstractC20803x.m66637o(this.f61472a, this.f61473b, "Query map value '" + value + "' converted to null by " + this.f61474c.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                }
                c20798s.m66581g(str, str2, this.f61475d);
            }
        }
    }

    /* renamed from: retrofit2.o$n */
    public static final class n extends AbstractC20794o {

        /* renamed from: a */
        public final InterfaceC20786g f61476a;

        /* renamed from: b */
        public final boolean f61477b;

        public n(InterfaceC20786g interfaceC20786g, boolean z11) {
            this.f61476a = interfaceC20786g;
            this.f61477b = z11;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: a */
        public void mo66553a(C20798s c20798s, Object obj) {
            if (obj == null) {
                return;
            }
            c20798s.m66581g((String) this.f61476a.mo66516a(obj), null, this.f61477b);
        }
    }

    /* renamed from: retrofit2.o$o */
    public static final class o extends AbstractC20794o {

        /* renamed from: a */
        public static final o f61478a = new o();

        @Override // retrofit2.AbstractC20794o
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo66553a(C20798s c20798s, C19768w.c cVar) {
            if (cVar != null) {
                c20798s.m66579e(cVar);
            }
        }
    }

    /* renamed from: retrofit2.o$p */
    public static final class p extends AbstractC20794o {

        /* renamed from: a */
        public final Method f61479a;

        /* renamed from: b */
        public final int f61480b;

        public p(Method method, int i11) {
            this.f61479a = method;
            this.f61480b = i11;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: a */
        public void mo66553a(C20798s c20798s, Object obj) {
            if (obj == null) {
                throw AbstractC20803x.m66637o(this.f61479a, this.f61480b, "@Url parameter is null.", new Object[0]);
            }
            c20798s.m66585m(obj);
        }
    }

    /* renamed from: retrofit2.o$q */
    public static final class q extends AbstractC20794o {

        /* renamed from: a */
        public final Class f61481a;

        public q(Class cls) {
            this.f61481a = cls;
        }

        @Override // retrofit2.AbstractC20794o
        /* renamed from: a */
        public void mo66553a(C20798s c20798s, Object obj) {
            c20798s.m66582h(this.f61481a, obj);
        }
    }

    /* renamed from: a */
    public abstract void mo66553a(C20798s c20798s, Object obj);

    /* renamed from: b */
    public final AbstractC20794o m66554b() {
        return new b();
    }

    /* renamed from: c */
    public final AbstractC20794o m66555c() {
        return new a();
    }
}
