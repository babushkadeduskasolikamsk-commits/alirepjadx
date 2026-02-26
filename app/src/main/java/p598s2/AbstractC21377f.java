package p598s2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.collection.C1401o;
import androidx.core.content.res.AbstractC1576a;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;

/* renamed from: s2.f */
/* loaded from: classes.dex */
public abstract class AbstractC21377f {

    /* renamed from: a */
    public static final AbstractC21383l f63325a;

    /* renamed from: b */
    public static final C1401o f63326b;

    /* renamed from: s2.f$a */
    /* loaded from: classes3.dex */
    public static class a extends FontsContractCompat.FontRequestCallback {

        /* renamed from: a */
        public AbstractC1576a.e f63327a;

        public a(AbstractC1576a.e eVar) {
            this.f63327a = eVar;
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        /* renamed from: a */
        public void mo7107a(int i11) {
            AbstractC1576a.e eVar = this.f63327a;
            if (eVar != null) {
                eVar.mo2401f(i11);
            }
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        /* renamed from: b */
        public void mo7108b(Typeface typeface) {
            AbstractC1576a.e eVar = this.f63327a;
            if (eVar != null) {
                eVar.mo2402g(typeface);
            }
        }
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            f63325a = new C21382k();
        } else if (i11 >= 28) {
            f63325a = new C21381j();
        } else if (i11 >= 26) {
            f63325a = new C21380i();
        } else if (i11 < 24 || !C21379h.m68630j()) {
            f63325a = new C21378g();
        } else {
            f63325a = new C21379h();
        }
        f63326b = new C1401o(16);
    }

    /* renamed from: a */
    public static Typeface m68614a(Context context, Typeface typeface, int i11) {
        if (context != null) {
            return Typeface.create(typeface, i11);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* renamed from: b */
    public static Typeface m68615b(Context context, CancellationSignal cancellationSignal, FontsContractCompat.C1600b[] c1600bArr, int i11) {
        return f63325a.mo68626b(context, cancellationSignal, c1600bArr, i11);
    }

    /* renamed from: c */
    public static Typeface m68616c(Context context, FontResourcesParserCompat.InterfaceC1572b interfaceC1572b, Resources resources, int i11, String str, int i12, int i13, AbstractC1576a.e eVar, Handler handler, boolean z11) {
        Typeface typefaceMo68625a;
        if (interfaceC1572b instanceof FontResourcesParserCompat.C1575e) {
            FontResourcesParserCompat.C1575e c1575e = (FontResourcesParserCompat.C1575e) interfaceC1572b;
            Typeface typefaceM68620g = m68620g(c1575e.m6997c());
            if (typefaceM68620g != null) {
                if (eVar != null) {
                    eVar.m7022d(typefaceM68620g, handler);
                }
                return typefaceM68620g;
            }
            typefaceMo68625a = FontsContractCompat.m7106c(context, c1575e.m6996b(), i13, !z11 ? eVar != null : c1575e.m6995a() != 0, z11 ? c1575e.m6998d() : -1, AbstractC1576a.e.m7020e(handler), new a(eVar));
        } else {
            typefaceMo68625a = f63325a.mo68625a(context, (FontResourcesParserCompat.C1573c) interfaceC1572b, resources, i13);
            if (eVar != null) {
                if (typefaceMo68625a != null) {
                    eVar.m7022d(typefaceMo68625a, handler);
                } else {
                    eVar.m7021c(-3, handler);
                }
            }
        }
        if (typefaceMo68625a != null) {
            f63326b.put(m68618e(resources, i11, str, i12, i13), typefaceMo68625a);
        }
        return typefaceMo68625a;
    }

    /* renamed from: d */
    public static Typeface m68617d(Context context, Resources resources, int i11, String str, int i12, int i13) {
        Typeface typefaceMo68632d = f63325a.mo68632d(context, resources, i11, str, i13);
        if (typefaceMo68632d != null) {
            f63326b.put(m68618e(resources, i11, str, i12, i13), typefaceMo68632d);
        }
        return typefaceMo68632d;
    }

    /* renamed from: e */
    public static String m68618e(Resources resources, int i11, String str, int i12, int i13) {
        return resources.getResourcePackageName(i11) + '-' + str + '-' + i12 + '-' + i11 + '-' + i13;
    }

    /* renamed from: f */
    public static Typeface m68619f(Resources resources, int i11, String str, int i12, int i13) {
        return (Typeface) f63326b.get(m68618e(resources, i11, str, i12, i13));
    }

    /* renamed from: g */
    public static Typeface m68620g(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }
}
