package d30;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.crypto.tink.C11779a;
import com.google.crypto.tink.C11780b;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import d30.C13963c;
import java.io.FileNotFoundException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.ProviderException;
import x20.AbstractC22879b;
import x20.InterfaceC22878a;
import x20.InterfaceC22889l;
import x20.InterfaceC22890m;

/* renamed from: d30.a */
/* loaded from: classes.dex */
public final class C13961a {

    /* renamed from: d */
    public static final String f41422d = "a";

    /* renamed from: a */
    public final InterfaceC22890m f41423a;

    /* renamed from: b */
    public final InterfaceC22878a f41424b;

    /* renamed from: c */
    public C11780b f41425c;

    /* renamed from: d30.a$b */
    public static final class b {

        /* renamed from: a */
        public InterfaceC22889l f41426a = null;

        /* renamed from: b */
        public InterfaceC22890m f41427b = null;

        /* renamed from: c */
        public String f41428c = null;

        /* renamed from: d */
        public InterfaceC22878a f41429d = null;

        /* renamed from: e */
        public boolean f41430e = true;

        /* renamed from: f */
        public KeyTemplate f41431f = null;

        /* renamed from: g */
        public KeyStore f41432g = null;

        /* renamed from: h */
        public C11780b f41433h;

        /* renamed from: d */
        public synchronized C13961a m49440d() {
            try {
                if (this.f41428c != null) {
                    this.f41429d = m49443g();
                }
                this.f41433h = m49442f();
            } catch (Throwable th2) {
                throw th2;
            }
            return new C13961a(this);
        }

        /* renamed from: e */
        public final C11780b m49441e() {
            InterfaceC22878a interfaceC22878a = this.f41429d;
            if (interfaceC22878a != null) {
                try {
                    return C11780b.m41949j(C11779a.m41940j(this.f41426a, interfaceC22878a));
                } catch (InvalidProtocolBufferException | GeneralSecurityException unused) {
                    String unused2 = C13961a.f41422d;
                }
            }
            return C11780b.m41949j(AbstractC22879b.m72519a(this.f41426a));
        }

        /* renamed from: f */
        public final C11780b m49442f() throws GeneralSecurityException {
            try {
                return m49441e();
            } catch (FileNotFoundException e11) {
                if (Log.isLoggable(C13961a.f41422d, 4)) {
                    String unused = C13961a.f41422d;
                    String.format("keyset not found, will generate a new one. %s", e11.getMessage());
                }
                if (this.f41431f == null) {
                    throw new GeneralSecurityException("cannot read or generate keyset");
                }
                C11780b c11780bM41950a = C11780b.m41948i().m41950a(this.f41431f);
                C11780b c11780bM41957h = c11780bM41950a.m41957h(c11780bM41950a.m41953d().m41943g().m56941M(0).m56954M());
                if (this.f41429d != null) {
                    c11780bM41957h.m41953d().m41946l(this.f41427b, this.f41429d);
                } else {
                    AbstractC22879b.m72520b(c11780bM41957h.m41953d(), this.f41427b);
                }
                return c11780bM41957h;
            }
        }

        /* renamed from: g */
        public final InterfaceC22878a m49443g() throws KeyStoreException {
            if (!C13961a.m49435d()) {
                String unused = C13961a.f41422d;
                return null;
            }
            C13963c c13963cM49457a = this.f41432g != null ? new C13963c.b().m49458b(this.f41432g).m49457a() : new C13963c();
            boolean zM49456e = c13963cM49457a.m49456e(this.f41428c);
            if (!zM49456e) {
                try {
                    C13963c.m49451d(this.f41428c);
                } catch (GeneralSecurityException | ProviderException unused2) {
                    String unused3 = C13961a.f41422d;
                    return null;
                }
            }
            try {
                return c13963cM49457a.mo49455b(this.f41428c);
            } catch (GeneralSecurityException | ProviderException e11) {
                if (zM49456e) {
                    throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.f41428c), e11);
                }
                String unused4 = C13961a.f41422d;
                return null;
            }
        }

        /* renamed from: h */
        public b m49444h(KeyTemplate keyTemplate) {
            this.f41431f = keyTemplate;
            return this;
        }

        /* renamed from: i */
        public b m49445i(String str) {
            if (!str.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            if (!this.f41430e) {
                throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            this.f41428c = str;
            return this;
        }

        /* renamed from: j */
        public b m49446j(Context context, String str, String str2) {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            if (str == null) {
                throw new IllegalArgumentException("need a keyset name");
            }
            this.f41426a = new C13964d(context, str, str2);
            this.f41427b = new C13965e(context, str, str2);
            return this;
        }
    }

    /* renamed from: d */
    public static boolean m49435d() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: c */
    public synchronized C11779a m49436c() {
        return this.f41425c.m41953d();
    }

    public C13961a(b bVar) {
        this.f41423a = bVar.f41427b;
        this.f41424b = bVar.f41429d;
        this.f41425c = bVar.f41433h;
    }
}
