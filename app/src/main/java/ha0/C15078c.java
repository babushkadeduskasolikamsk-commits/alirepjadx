package ha0;

import io.michaelrocks.libphonenumber.android.Phonemetadata$PhoneMetadata;
import io.michaelrocks.libphonenumber.android.internal.AbstractC16845a;

/* renamed from: ha0.c */
/* loaded from: classes6.dex */
public final class C15078c implements InterfaceC15083h {

    /* renamed from: a */
    public final C15081f f44638a = C15081f.m52672b();

    /* renamed from: b */
    public final C15081f f44639b = C15081f.m52673c();

    @Override // ha0.InterfaceC15083h
    /* renamed from: a */
    public void mo52669a(Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata) {
        if (AbstractC16845a.m55778b((String) this.f44639b.m52674d().mo52676a(phonemetadata$PhoneMetadata))) {
            this.f44639b.mo52669a(phonemetadata$PhoneMetadata);
        } else {
            this.f44638a.mo52669a(phonemetadata$PhoneMetadata);
        }
    }

    /* renamed from: b */
    public Phonemetadata$PhoneMetadata m52670b(int i11) {
        return this.f44638a.m52675e(Integer.valueOf(i11));
    }

    /* renamed from: c */
    public Phonemetadata$PhoneMetadata m52671c(String str) {
        return this.f44639b.m52675e(str);
    }
}
