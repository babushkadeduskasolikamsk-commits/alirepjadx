package com.aliexpress.aer.reviews.product.viewmodel.repository;

/* renamed from: com.aliexpress.aer.reviews.product.viewmodel.repository.f */
/* loaded from: classes4.dex */
public interface InterfaceC7387f {

    /* renamed from: com.aliexpress.aer.reviews.product.viewmodel.repository.f$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m28079a(InterfaceC7387f interfaceC7387f, Long l11, String str, String str2, int i11, int i12, int i13, int i14, Object obj) {
            int i15;
            int i16;
            String str3;
            int i17;
            Long l12;
            String str4;
            InterfaceC7387f interfaceC7387f2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackReviewPublishStatusLT");
            }
            if ((i14 & 1) != 0) {
                l11 = null;
            }
            if ((i14 & 8) != 0) {
                i11 = 0;
            }
            if ((i14 & 16) != 0) {
                i12 = 0;
            }
            if ((i14 & 32) != 0) {
                i15 = 0;
                i17 = i11;
                i16 = i12;
                str4 = str;
                str3 = str2;
                interfaceC7387f2 = interfaceC7387f;
                l12 = l11;
            } else {
                i15 = i13;
                i16 = i12;
                str3 = str2;
                i17 = i11;
                l12 = l11;
                str4 = str;
                interfaceC7387f2 = interfaceC7387f;
            }
            interfaceC7387f2.mo28060g(l12, str4, str3, i17, i16, i15);
        }
    }

    /* renamed from: g */
    void mo28060g(Long l11, String str, String str2, int i11, int i12, int i13);

    /* renamed from: i */
    void mo28063i();

    /* renamed from: n */
    void mo28071n();
}
