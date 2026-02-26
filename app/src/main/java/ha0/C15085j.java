package ha0;

import ga0.C14806b;
import io.michaelrocks.libphonenumber.android.InterfaceC16842b;
import io.michaelrocks.libphonenumber.android.Phonemetadata$PhoneMetadata;
import io.michaelrocks.libphonenumber.android.internal.AbstractC16845a;

/* renamed from: ha0.j */
/* loaded from: classes6.dex */
public final class C15085j implements InterfaceC15084i {

    /* renamed from: a */
    public final InterfaceC15088m f44644a;

    /* renamed from: b */
    public final InterfaceC15082g f44645b;

    public C15085j(InterfaceC15088m interfaceC15088m, InterfaceC15082g interfaceC15082g) {
        this.f44644a = interfaceC15088m;
        this.f44645b = interfaceC15082g;
    }

    @Override // ha0.InterfaceC15089n
    /* renamed from: a */
    public Phonemetadata$PhoneMetadata mo52679a(String str) {
        if (AbstractC16845a.m55778b(str)) {
            return ((C15078c) this.f44645b.mo52666a(this.f44644a.mo52681a(str))).m52671c(str);
        }
        throw new IllegalArgumentException(str + " region code is a non-geo entity");
    }

    @Override // ha0.InterfaceC15087l
    /* renamed from: b */
    public Phonemetadata$PhoneMetadata mo52680b(int i11) {
        if (!AbstractC16845a.m55777a(i11)) {
            return ((C15078c) this.f44645b.mo52666a(this.f44644a.mo52681a(Integer.valueOf(i11)))).m52670b(i11);
        }
        throw new IllegalArgumentException(i11 + " calling code belongs to a geo entity");
    }

    public C15085j(InterfaceC15088m interfaceC15088m, InterfaceC16842b interfaceC16842b, C14806b c14806b) {
        this(interfaceC15088m, new C15077b(interfaceC16842b, c14806b, new C15078c()));
    }
}
