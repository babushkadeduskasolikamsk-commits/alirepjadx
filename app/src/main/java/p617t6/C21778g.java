package p617t6;

import android.content.Context;
import android.util.Pair;
import com.airbnb.lottie.AbstractC4015q;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.C4000n0;
import com.airbnb.lottie.network.FileExtension;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import p669v6.AbstractC22411d;

/* renamed from: t6.g */
/* loaded from: classes3.dex */
public class C21778g {

    /* renamed from: a */
    public final C21777f f64211a;

    /* renamed from: b */
    public final InterfaceC21776e f64212b;

    /* renamed from: t6.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f64213a;

        static {
            int[] iArr = new int[FileExtension.values().length];
            f64213a = iArr;
            try {
                iArr[FileExtension.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64213a[FileExtension.GZIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C21778g(C21777f c21777f, InterfaceC21776e interfaceC21776e) {
        this.f64211a = c21777f;
        this.f64212b = interfaceC21776e;
    }

    /* renamed from: a */
    public final C3983i m69639a(Context context, String str, String str2) {
        C21777f c21777f;
        Pair pairM69634a;
        C4000n0 c4000n0M16776B;
        if (str2 == null || (c21777f = this.f64211a) == null || (pairM69634a = c21777f.m69634a(str)) == null) {
            return null;
        }
        FileExtension fileExtension = (FileExtension) pairM69634a.first;
        InputStream inputStream = (InputStream) pairM69634a.second;
        int i11 = a.f64213a[fileExtension.ordinal()];
        if (i11 == 1) {
            c4000n0M16776B = AbstractC4015q.m16776B(context, new ZipInputStream(inputStream), str2);
        } else if (i11 != 2) {
            c4000n0M16776B = AbstractC4015q.m16800p(inputStream, str2);
        } else {
            try {
                c4000n0M16776B = AbstractC4015q.m16800p(new GZIPInputStream(inputStream), str2);
            } catch (IOException e11) {
                c4000n0M16776B = new C4000n0((Throwable) e11);
            }
        }
        if (c4000n0M16776B.m16717b() != null) {
            return (C3983i) c4000n0M16776B.m16717b();
        }
        return null;
    }

    /* renamed from: b */
    public final C4000n0 m69640b(Context context, String str, String str2) throws IOException {
        C4000n0 c4000n0;
        AbstractC22411d.m71476a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                InterfaceC21774c interfaceC21774cMo69631a = this.f64212b.mo69631a(str);
                if (interfaceC21774cMo69631a.mo69626B0()) {
                    c4000n0 = m69643e(context, str, interfaceC21774cMo69631a.mo69629m0(), interfaceC21774cMo69631a.mo69628e0(), str2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Completed fetch from network. Success: ");
                    sb2.append(c4000n0.m16717b() != null);
                    AbstractC22411d.m71476a(sb2.toString());
                } else {
                    c4000n0 = new C4000n0((Throwable) new IllegalArgumentException(interfaceC21774cMo69631a.mo69630q1()));
                }
                try {
                    interfaceC21774cMo69631a.close();
                    return c4000n0;
                } catch (IOException e11) {
                    AbstractC22411d.m71479d("LottieFetchResult close failed ", e11);
                    return c4000n0;
                }
            } catch (Exception e12) {
                C4000n0 c4000n02 = new C4000n0((Throwable) e12);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e13) {
                        AbstractC22411d.m71479d("LottieFetchResult close failed ", e13);
                    }
                }
                return c4000n02;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            try {
                closeable.close();
                throw th2;
            } catch (IOException e14) {
                AbstractC22411d.m71479d("LottieFetchResult close failed ", e14);
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public C4000n0 m69641c(Context context, String str, String str2) {
        C3983i c3983iM69639a = m69639a(context, str, str2);
        if (c3983iM69639a != null) {
            return new C4000n0(c3983iM69639a);
        }
        AbstractC22411d.m71476a("Animation for " + str + " not found in cache. Fetching from network.");
        return m69640b(context, str, str2);
    }

    /* renamed from: d */
    public final C4000n0 m69642d(String str, InputStream inputStream, String str2) {
        C21777f c21777f;
        return (str2 == null || (c21777f = this.f64211a) == null) ? AbstractC4015q.m16800p(new GZIPInputStream(inputStream), null) : AbstractC4015q.m16800p(new GZIPInputStream(new FileInputStream(c21777f.m69638g(str, inputStream, FileExtension.GZIP))), str);
    }

    /* renamed from: e */
    public final C4000n0 m69643e(Context context, String str, InputStream inputStream, String str2, String str3) {
        C4000n0 c4000n0M69645g;
        FileExtension fileExtension;
        C21777f c21777f;
        if (str2 == null) {
            str2 = MimeType.JSON;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            AbstractC22411d.m71476a("Handling zip response.");
            FileExtension fileExtension2 = FileExtension.ZIP;
            c4000n0M69645g = m69645g(context, str, inputStream, str3);
            fileExtension = fileExtension2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            AbstractC22411d.m71476a("Handling gzip response.");
            fileExtension = FileExtension.GZIP;
            c4000n0M69645g = m69642d(str, inputStream, str3);
        } else {
            AbstractC22411d.m71476a("Received json response.");
            fileExtension = FileExtension.JSON;
            c4000n0M69645g = m69644f(str, inputStream, str3);
        }
        if (str3 != null && c4000n0M69645g.m16717b() != null && (c21777f = this.f64211a) != null) {
            c21777f.m69637f(str, fileExtension);
        }
        return c4000n0M69645g;
    }

    /* renamed from: f */
    public final C4000n0 m69644f(String str, InputStream inputStream, String str2) {
        C21777f c21777f;
        return (str2 == null || (c21777f = this.f64211a) == null) ? AbstractC4015q.m16800p(inputStream, null) : AbstractC4015q.m16800p(new FileInputStream(c21777f.m69638g(str, inputStream, FileExtension.JSON).getAbsolutePath()), str);
    }

    /* renamed from: g */
    public final C4000n0 m69645g(Context context, String str, InputStream inputStream, String str2) {
        C21777f c21777f;
        return (str2 == null || (c21777f = this.f64211a) == null) ? AbstractC4015q.m16776B(context, new ZipInputStream(inputStream), null) : AbstractC4015q.m16776B(context, new ZipInputStream(new FileInputStream(c21777f.m69638g(str, inputStream, FileExtension.ZIP))), str);
    }
}
