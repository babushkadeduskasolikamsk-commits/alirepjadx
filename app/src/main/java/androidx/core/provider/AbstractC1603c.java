package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.collection.C1390g0;
import androidx.collection.C1401o;
import androidx.core.provider.FontsContractCompat;
import androidx.core.util.InterfaceC1607b;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p598s2.AbstractC21377f;
import p767y2.AbstractC23110d;
import p767y2.C23109c;

/* renamed from: androidx.core.provider.c */
/* loaded from: classes3.dex */
public abstract class AbstractC1603c {

    /* renamed from: a */
    public static final C1401o f6256a = new C1401o(16);

    /* renamed from: b */
    public static final ExecutorService f6257b = AbstractC23110d.m73109a("fonts-androidx", 10, 10000);

    /* renamed from: c */
    public static final Object f6258c = new Object();

    /* renamed from: d */
    public static final C1390g0 f6259d = new C1390g0();

    /* renamed from: androidx.core.provider.c$a */
    public class a implements Callable {

        /* renamed from: a */
        public final /* synthetic */ String f6260a;

        /* renamed from: b */
        public final /* synthetic */ Context f6261b;

        /* renamed from: c */
        public final /* synthetic */ C23109c f6262c;

        /* renamed from: d */
        public final /* synthetic */ int f6263d;

        public a(String str, Context context, C23109c c23109c, int i11) {
            this.f6260a = str;
            this.f6261b = context;
            this.f6262c = c23109c;
            this.f6263d = i11;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return AbstractC1603c.m7131c(this.f6260a, this.f6261b, this.f6262c, this.f6263d);
        }
    }

    /* renamed from: androidx.core.provider.c$b */
    public class b implements InterfaceC1607b {

        /* renamed from: a */
        public final /* synthetic */ C1601a f6264a;

        public b(C1601a c1601a) {
            this.f6264a = c1601a;
        }

        @Override // androidx.core.util.InterfaceC1607b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f6264a.m7119b(eVar);
        }
    }

    /* renamed from: androidx.core.provider.c$c */
    public class c implements Callable {

        /* renamed from: a */
        public final /* synthetic */ String f6265a;

        /* renamed from: b */
        public final /* synthetic */ Context f6266b;

        /* renamed from: c */
        public final /* synthetic */ C23109c f6267c;

        /* renamed from: d */
        public final /* synthetic */ int f6268d;

        public c(String str, Context context, C23109c c23109c, int i11) {
            this.f6265a = str;
            this.f6266b = context;
            this.f6267c = c23109c;
            this.f6268d = i11;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return AbstractC1603c.m7131c(this.f6265a, this.f6266b, this.f6267c, this.f6268d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* renamed from: androidx.core.provider.c$d */
    public class d implements InterfaceC1607b {

        /* renamed from: a */
        public final /* synthetic */ String f6269a;

        public d(String str) {
            this.f6269a = str;
        }

        @Override // androidx.core.util.InterfaceC1607b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (AbstractC1603c.f6258c) {
                try {
                    C1390g0 c1390g0 = AbstractC1603c.f6259d;
                    ArrayList arrayList = (ArrayList) c1390g0.get(this.f6269a);
                    if (arrayList == null) {
                        return;
                    }
                    c1390g0.remove(this.f6269a);
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        ((InterfaceC1607b) arrayList.get(i11)).accept(eVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: a */
    public static String m7129a(C23109c c23109c, int i11) {
        return c23109c.m73105d() + "-" + i11;
    }

    /* renamed from: b */
    public static int m7130b(FontsContractCompat.C1599a c1599a) {
        int i11 = 1;
        if (c1599a.m7111c() != 0) {
            return c1599a.m7111c() != 1 ? -3 : -2;
        }
        FontsContractCompat.C1600b[] c1600bArrM7110b = c1599a.m7110b();
        if (c1600bArrM7110b != null && c1600bArrM7110b.length != 0) {
            i11 = 0;
            for (FontsContractCompat.C1600b c1600b : c1600bArrM7110b) {
                int iM7113b = c1600b.m7113b();
                if (iM7113b != 0) {
                    if (iM7113b < 0) {
                        return -3;
                    }
                    return iM7113b;
                }
            }
        }
        return i11;
    }

    /* renamed from: c */
    public static e m7131c(String str, Context context, C23109c c23109c, int i11) {
        C1401o c1401o = f6256a;
        Typeface typeface = (Typeface) c1401o.get(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            FontsContractCompat.C1599a c1599aM7125e = AbstractC1602b.m7125e(context, c23109c, null);
            int iM7130b = m7130b(c1599aM7125e);
            if (iM7130b != 0) {
                return new e(iM7130b);
            }
            Typeface typefaceM68615b = AbstractC21377f.m68615b(context, null, c1599aM7125e.m7110b(), i11);
            if (typefaceM68615b == null) {
                return new e(-3);
            }
            c1401o.put(str, typefaceM68615b);
            return new e(typefaceM68615b);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    /* renamed from: d */
    public static Typeface m7132d(Context context, C23109c c23109c, int i11, Executor executor, C1601a c1601a) {
        String strM7129a = m7129a(c23109c, i11);
        Typeface typeface = (Typeface) f6256a.get(strM7129a);
        if (typeface != null) {
            c1601a.m7119b(new e(typeface));
            return typeface;
        }
        b bVar = new b(c1601a);
        synchronized (f6258c) {
            try {
                C1390g0 c1390g0 = f6259d;
                ArrayList arrayList = (ArrayList) c1390g0.get(strM7129a);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                c1390g0.put(strM7129a, arrayList2);
                c cVar = new c(strM7129a, context, c23109c, i11);
                if (executor == null) {
                    executor = f6257b;
                }
                AbstractC23110d.m73110b(executor, cVar, new d(strM7129a));
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public static Typeface m7133e(Context context, C23109c c23109c, C1601a c1601a, int i11, int i12) {
        String strM7129a = m7129a(c23109c, i11);
        Typeface typeface = (Typeface) f6256a.get(strM7129a);
        if (typeface != null) {
            c1601a.m7119b(new e(typeface));
            return typeface;
        }
        if (i12 == -1) {
            e eVarM7131c = m7131c(strM7129a, context, c23109c, i11);
            c1601a.m7119b(eVarM7131c);
            return eVarM7131c.f6270a;
        }
        try {
            e eVar = (e) AbstractC23110d.m73111c(f6257b, new a(strM7129a, context, c23109c, i11), i12);
            c1601a.m7119b(eVar);
            return eVar.f6270a;
        } catch (InterruptedException unused) {
            c1601a.m7119b(new e(-3));
            return null;
        }
    }

    /* renamed from: androidx.core.provider.c$e */
    public static final class e {

        /* renamed from: a */
        public final Typeface f6270a;

        /* renamed from: b */
        public final int f6271b;

        public e(int i11) {
            this.f6270a = null;
            this.f6271b = i11;
        }

        /* renamed from: a */
        public boolean m7138a() {
            return this.f6271b == 0;
        }

        public e(Typeface typeface) {
            this.f6270a = typeface;
            this.f6271b = 0;
        }
    }
}
