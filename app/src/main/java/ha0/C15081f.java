package ha0;

import io.michaelrocks.libphonenumber.android.Phonemetadata$PhoneMetadata;
import java.util.concurrent.ConcurrentMap;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: ha0.f */
/* loaded from: classes6.dex */
public final class C15081f implements InterfaceC15083h {

    /* renamed from: a */
    public final ConcurrentMap f44642a = new ConcurrentHashMap();

    /* renamed from: b */
    public final c f44643b;

    /* renamed from: ha0.f$a */
    public class a implements c {
        @Override // ha0.C15081f.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo52676a(Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata) {
            return phonemetadata$PhoneMetadata.getId();
        }
    }

    /* renamed from: ha0.f$b */
    public class b implements c {
        @Override // ha0.C15081f.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer mo52676a(Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata) {
            return Integer.valueOf(phonemetadata$PhoneMetadata.getCountryCode());
        }
    }

    /* renamed from: ha0.f$c */
    public interface c {
        /* renamed from: a */
        Object mo52676a(Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata);
    }

    public C15081f(c cVar) {
        this.f44643b = cVar;
    }

    /* renamed from: b */
    public static C15081f m52672b() {
        return new C15081f(new b());
    }

    /* renamed from: c */
    public static C15081f m52673c() {
        return new C15081f(new a());
    }

    @Override // ha0.InterfaceC15083h
    /* renamed from: a */
    public void mo52669a(Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata) {
        this.f44642a.put(this.f44643b.mo52676a(phonemetadata$PhoneMetadata), phonemetadata$PhoneMetadata);
    }

    /* renamed from: d */
    public c m52674d() {
        return this.f44643b;
    }

    /* renamed from: e */
    public Phonemetadata$PhoneMetadata m52675e(Object obj) {
        if (obj != null) {
            return (Phonemetadata$PhoneMetadata) this.f44642a.get(obj);
        }
        return null;
    }
}
