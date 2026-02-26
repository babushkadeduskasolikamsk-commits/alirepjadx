package p249gv;

import android.util.Log;
import cv.C13845a;
import java.io.File;
import java.io.IOException;
import p197ev.InterfaceC14298b;
import p249gv.InterfaceC14963a;
import p315j$.util.Objects;

/* renamed from: gv.e */
/* loaded from: classes.dex */
public class C14967e implements InterfaceC14963a {

    /* renamed from: b */
    public final File f44233b;

    /* renamed from: c */
    public final long f44234c;

    /* renamed from: e */
    public C13845a f44236e;

    /* renamed from: d */
    public final C14965c f44235d = new C14965c();

    /* renamed from: a */
    public final C14972j f44232a = new C14972j();

    public C14967e(File file, long j11) {
        this.f44233b = file;
        this.f44234c = j11;
    }

    /* renamed from: c */
    public static InterfaceC14963a m52366c(File file, long j11) {
        return new C14967e(file, j11);
    }

    @Override // p249gv.InterfaceC14963a
    /* renamed from: a */
    public File mo52359a(InterfaceC14298b interfaceC14298b) throws Throwable {
        String strM52384b = this.f44232a.m52384b(interfaceC14298b);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(interfaceC14298b);
        }
        try {
            C13845a.e eVarM49094K = m52367d().m49094K(strM52384b);
            if (eVarM49094K != null) {
                return eVarM49094K.m49126a(0);
            }
            return null;
        } catch (IOException unused) {
            Log.isLoggable("DiskLruCacheWrapper", 5);
            return null;
        }
    }

    @Override // p249gv.InterfaceC14963a
    /* renamed from: b */
    public void mo52360b(InterfaceC14298b interfaceC14298b, InterfaceC14963a.b bVar) {
        String strM52384b = this.f44232a.m52384b(interfaceC14298b);
        this.f44235d.m52361a(strM52384b);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(interfaceC14298b);
            }
            try {
                C13845a c13845aM52367d = m52367d();
                if (c13845aM52367d.m49094K(strM52384b) == null) {
                    C13845a.c cVarM49092E = c13845aM52367d.m49092E(strM52384b);
                    if (cVarM49092E == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strM52384b);
                    }
                    try {
                        if (bVar.mo31514a(cVarM49092E.m49111f(0))) {
                            cVarM49092E.m49110e();
                        }
                        cVarM49092E.m49109b();
                    } catch (Throwable th2) {
                        cVarM49092E.m49109b();
                        throw th2;
                    }
                }
            } catch (IOException unused) {
                Log.isLoggable("DiskLruCacheWrapper", 5);
            }
        } finally {
            this.f44235d.m52362b(strM52384b);
        }
    }

    /* renamed from: d */
    public final synchronized C13845a m52367d() {
        try {
            if (this.f44236e == null) {
                this.f44236e = C13845a.m49080S(this.f44233b, 1, 1, this.f44234c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f44236e;
    }
}
