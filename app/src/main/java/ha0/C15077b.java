package ha0;

import ga0.C14806b;
import io.michaelrocks.libphonenumber.android.InterfaceC16842b;
import io.michaelrocks.libphonenumber.android.Phonemetadata$PhoneMetadata;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: ha0.b */
/* loaded from: classes6.dex */
public final class C15077b implements InterfaceC15082g {

    /* renamed from: a */
    public final InterfaceC16842b f44634a;

    /* renamed from: b */
    public final C14806b f44635b;

    /* renamed from: c */
    public final InterfaceC15083h f44636c;

    /* renamed from: d */
    public final Map f44637d = new ConcurrentHashMap();

    public C15077b(InterfaceC16842b interfaceC16842b, C14806b c14806b, InterfaceC15083h interfaceC15083h) {
        this.f44634a = interfaceC16842b;
        this.f44635b = c14806b;
        this.f44636c = interfaceC15083h;
    }

    @Override // ha0.InterfaceC15082g
    /* renamed from: a */
    public InterfaceC15083h mo52666a(String str) {
        if (!this.f44637d.containsKey(str)) {
            m52667b(str);
        }
        return this.f44636c;
    }

    /* renamed from: b */
    public final synchronized void m52667b(String str) {
        try {
            if (this.f44637d.containsKey(str)) {
                return;
            }
            Iterator it = m52668c(str).iterator();
            while (it.hasNext()) {
                this.f44636c.mo52669a((Phonemetadata$PhoneMetadata) it.next());
            }
            this.f44637d.put(str, str);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public final Collection m52668c(String str) {
        try {
            return this.f44635b.m52011d(this.f44634a.mo52007a(str));
        } catch (IllegalArgumentException | IllegalStateException e11) {
            throw new IllegalStateException("Failed to read file " + str, e11);
        }
    }
}
