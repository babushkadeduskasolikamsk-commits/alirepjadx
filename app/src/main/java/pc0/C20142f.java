package pc0;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oc0.C19628b;
import oc0.C19634h;
import pc0.C20146j;
import pc0.InterfaceC20147k;

/* renamed from: pc0.f */
/* loaded from: classes3.dex */
public class C20142f implements InterfaceC20147k {

    /* renamed from: f */
    public static final C20146j.a f59082f;

    /* renamed from: g */
    public static final a f59083g;

    /* renamed from: a */
    public final Method f59084a;

    /* renamed from: b */
    public final Method f59085b;

    /* renamed from: c */
    public final Method f59086c;

    /* renamed from: d */
    public final Method f59087d;

    /* renamed from: e */
    public final Class f59088e;

    /* renamed from: pc0.f$a */
    public static final class a {

        /* renamed from: pc0.f$a$a, reason: collision with other inner class name */
        public static final class C23808a implements C20146j.a {

            /* renamed from: a */
            public final /* synthetic */ String f59089a;

            public C23808a(String str) {
                this.f59089a = str;
            }

            @Override // pc0.C20146j.a
            /* renamed from: b */
            public boolean mo64570b(SSLSocket sslSocket) {
                Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
                String name = sslSocket.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "sslSocket.javaClass.name");
                return StringsKt.startsWith$default(name, this.f59089a + '.', false, 2, (Object) null);
            }

            @Override // pc0.C20146j.a
            /* renamed from: c */
            public InterfaceC20147k mo64571c(SSLSocket sslSocket) {
                Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
                return C20142f.f59083g.m64567b(sslSocket.getClass());
            }
        }

        public a() {
        }

        /* renamed from: b */
        public final C20142f m64567b(Class cls) {
            Class superclass = cls;
            while (superclass != null && !Intrinsics.areEqual(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            Intrinsics.checkNotNull(superclass);
            return new C20142f(superclass);
        }

        /* renamed from: c */
        public final C20146j.a m64568c(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new C23808a(packageName);
        }

        /* renamed from: d */
        public final C20146j.a m64569d() {
            return C20142f.f59082f;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        f59083g = aVar;
        f59082f = aVar.m64568c("com.google.android.gms.org.conscrypt");
    }

    public C20142f(Class sslSocketClass) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(sslSocketClass, "sslSocketClass");
        this.f59088e = sslSocketClass;
        Method declaredMethod = sslSocketClass.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        Intrinsics.checkNotNullExpressionValue(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f59084a = declaredMethod;
        this.f59085b = sslSocketClass.getMethod("setHostname", String.class);
        this.f59086c = sslSocketClass.getMethod("getAlpnSelectedProtocol", null);
        this.f59087d = sslSocketClass.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: a */
    public boolean mo64549a() {
        return C19628b.f57562g.m62680b();
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: b */
    public boolean mo64550b(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return this.f59088e.isInstance(sslSocket);
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: c */
    public String mo64551c(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        if (!mo64550b(sslSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f59086c.invoke(sslSocket, null);
            if (bArr == null) {
                return null;
            }
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "StandardCharsets.UTF_8");
            return new String(bArr, charset);
        } catch (IllegalAccessException e11) {
            throw new AssertionError(e11);
        } catch (NullPointerException e12) {
            if (Intrinsics.areEqual(e12.getMessage(), "ssl == null")) {
                return null;
            }
            throw e12;
        } catch (InvocationTargetException e13) {
            throw new AssertionError(e13);
        }
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: d */
    public X509TrustManager mo64552d(SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        return InterfaceC20147k.a.m64581b(this, sslSocketFactory);
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: e */
    public boolean mo64553e(SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        return InterfaceC20147k.a.m64580a(this, sslSocketFactory);
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: f */
    public void mo64554f(SSLSocket sslSocket, String str, List protocols) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        if (mo64550b(sslSocket)) {
            try {
                this.f59084a.invoke(sslSocket, Boolean.TRUE);
                if (str != null) {
                    this.f59085b.invoke(sslSocket, str);
                }
                this.f59087d.invoke(sslSocket, C19634h.f57590c.m62708c(protocols));
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            } catch (InvocationTargetException e12) {
                throw new AssertionError(e12);
            }
        }
    }
}
