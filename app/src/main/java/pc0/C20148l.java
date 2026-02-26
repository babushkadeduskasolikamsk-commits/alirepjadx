package pc0;

import hc0.AbstractC15098b;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oc0.C19634h;

/* renamed from: pc0.l */
/* loaded from: classes6.dex */
public final class C20148l extends C20142f {

    /* renamed from: j */
    public static final a f59100j = new a(null);

    /* renamed from: h */
    public final Class f59101h;

    /* renamed from: i */
    public final Class f59102i;

    /* renamed from: pc0.l$a */
    public static final class a {
        public a() {
        }

        /* renamed from: b */
        public static /* synthetic */ InterfaceC20147k m64582b(a aVar, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return aVar.m64583a(str);
        }

        /* renamed from: a */
        public final InterfaceC20147k m64583a(String packageName) throws ClassNotFoundException {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            try {
                Class<?> cls = Class.forName(packageName + ".OpenSSLSocketImpl");
                Class<?> cls2 = Class.forName(packageName + ".OpenSSLSocketFactoryImpl");
                Class<?> paramsClass = Class.forName(packageName + ".SSLParametersImpl");
                Intrinsics.checkNotNullExpressionValue(paramsClass, "paramsClass");
                return new C20148l(cls, cls2, paramsClass);
            } catch (Exception e11) {
                C19634h.f57590c.m62712g().m62705k("unable to load android socket classes", 5, e11);
                return null;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20148l(Class sslSocketClass, Class sslSocketFactoryClass, Class paramClass) {
        super(sslSocketClass);
        Intrinsics.checkNotNullParameter(sslSocketClass, "sslSocketClass");
        Intrinsics.checkNotNullParameter(sslSocketFactoryClass, "sslSocketFactoryClass");
        Intrinsics.checkNotNullParameter(paramClass, "paramClass");
        this.f59101h = sslSocketFactoryClass;
        this.f59102i = paramClass;
    }

    @Override // pc0.C20142f, pc0.InterfaceC20147k
    /* renamed from: d */
    public X509TrustManager mo64552d(SSLSocketFactory sslSocketFactory) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        Object objM52736H = AbstractC15098b.m52736H(sslSocketFactory, this.f59102i, "sslParameters");
        Intrinsics.checkNotNull(objM52736H);
        X509TrustManager x509TrustManager = (X509TrustManager) AbstractC15098b.m52736H(objM52736H, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) AbstractC15098b.m52736H(objM52736H, X509TrustManager.class, "trustManager");
    }

    @Override // pc0.C20142f, pc0.InterfaceC20147k
    /* renamed from: e */
    public boolean mo64553e(SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        return this.f59101h.isInstance(sslSocketFactory);
    }
}
