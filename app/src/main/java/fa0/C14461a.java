package fa0;

import ga0.C14805a;
import ga0.C14806b;
import ha0.C15080e;
import ha0.C15085j;
import ha0.C15086k;
import ha0.C15090o;
import ha0.InterfaceC15079d;
import ha0.InterfaceC15084i;
import ha0.InterfaceC15088m;
import ha0.InterfaceC15089n;
import io.michaelrocks.libphonenumber.android.InterfaceC16842b;

/* renamed from: fa0.a */
/* loaded from: classes6.dex */
public final class C14461a {

    /* renamed from: i */
    public static final C14461a f42800i = new C14461a();

    /* renamed from: a */
    public final C14806b f42801a;

    /* renamed from: b */
    public final InterfaceC16842b f42802b;

    /* renamed from: c */
    public final InterfaceC15088m f42803c;

    /* renamed from: d */
    public final InterfaceC15084i f42804d;

    /* renamed from: e */
    public final InterfaceC15088m f42805e;

    /* renamed from: f */
    public final InterfaceC15089n f42806f;

    /* renamed from: g */
    public final InterfaceC15088m f42807g;

    /* renamed from: h */
    public final InterfaceC15079d f42808h;

    public C14461a() {
        this(new C14805a());
    }

    /* renamed from: a */
    public C14806b m50921a() {
        return this.f42801a;
    }

    /* renamed from: b */
    public InterfaceC15088m m50922b() {
        return this.f42803c;
    }

    public C14461a(InterfaceC16842b interfaceC16842b) {
        C14806b c14806bM52008c = C14806b.m52008c();
        this.f42801a = c14806bM52008c;
        C15086k c15086k = new C15086k("/io/michaelrocks/libphonenumber/android/data/PhoneNumberMetadataProto");
        this.f42803c = c15086k;
        C15086k c15086k2 = new C15086k("/io/michaelrocks/libphonenumber/android/data/ShortNumberMetadataProto");
        this.f42805e = c15086k2;
        C15086k c15086k3 = new C15086k("/io/michaelrocks/libphonenumber/android/data/PhoneNumberAlternateFormatsProto");
        this.f42807g = c15086k3;
        if (interfaceC16842b == null) {
            throw new IllegalArgumentException("metadataLoader could not be null.");
        }
        this.f42802b = interfaceC16842b;
        this.f42804d = new C15085j(c15086k, interfaceC16842b, c14806bM52008c);
        this.f42806f = new C15090o(c15086k2, interfaceC16842b, c14806bM52008c);
        this.f42808h = new C15080e(c15086k3, interfaceC16842b, c14806bM52008c);
    }
}
