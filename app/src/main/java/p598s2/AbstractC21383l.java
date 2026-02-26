package p598s2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.File;
import java.io.InputStream;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: s2.l */
/* loaded from: classes.dex */
public abstract class AbstractC21383l {

    /* renamed from: a */
    public ConcurrentHashMap f63344a = new ConcurrentHashMap();

    /* renamed from: s2.l$a */
    /* loaded from: classes3.dex */
    public class a implements b {
        public a() {
        }

        @Override // p598s2.AbstractC21383l.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int mo68654b(FontsContractCompat.C1600b c1600b) {
            return c1600b.m7116e();
        }

        @Override // p598s2.AbstractC21383l.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo68653a(FontsContractCompat.C1600b c1600b) {
            return c1600b.m7117f();
        }
    }

    /* renamed from: s2.l$b */
    /* loaded from: classes3.dex */
    public interface b {
        /* renamed from: a */
        boolean mo68653a(Object obj);

        /* renamed from: b */
        int mo68654b(Object obj);
    }

    /* renamed from: e */
    public static Object m68650e(Object[] objArr, int i11, b bVar) {
        return m68651f(objArr, (i11 & 1) == 0 ? 400 : 700, (i11 & 2) != 0, bVar);
    }

    /* renamed from: f */
    public static Object m68651f(Object[] objArr, int i11, boolean z11, b bVar) {
        Object obj = null;
        int i12 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int iAbs = (Math.abs(bVar.mo68654b(obj2) - i11) * 2) + (bVar.mo68653a(obj2) == z11 ? 0 : 1);
            if (obj == null || i12 > iAbs) {
                obj = obj2;
                i12 = iAbs;
            }
        }
        return obj;
    }

    /* renamed from: a */
    public abstract Typeface mo68625a(Context context, FontResourcesParserCompat.C1573c c1573c, Resources resources, int i11);

    /* renamed from: b */
    public abstract Typeface mo68626b(Context context, CancellationSignal cancellationSignal, FontsContractCompat.C1600b[] c1600bArr, int i11);

    /* renamed from: c */
    public Typeface m68652c(Context context, InputStream inputStream) {
        File fileM68661e = AbstractC21384m.m68661e(context);
        if (fileM68661e == null) {
            return null;
        }
        try {
            if (AbstractC21384m.m68660d(fileM68661e, inputStream)) {
                return Typeface.createFromFile(fileM68661e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM68661e.delete();
        }
    }

    /* renamed from: d */
    public Typeface mo68632d(Context context, Resources resources, int i11, String str, int i12) {
        File fileM68661e = AbstractC21384m.m68661e(context);
        if (fileM68661e == null) {
            return null;
        }
        try {
            if (AbstractC21384m.m68659c(fileM68661e, resources, i11)) {
                return Typeface.createFromFile(fileM68661e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM68661e.delete();
        }
    }

    /* renamed from: g */
    public FontsContractCompat.C1600b mo68648g(FontsContractCompat.C1600b[] c1600bArr, int i11) {
        return (FontsContractCompat.C1600b) m68650e(c1600bArr, i11, new a());
    }
}
