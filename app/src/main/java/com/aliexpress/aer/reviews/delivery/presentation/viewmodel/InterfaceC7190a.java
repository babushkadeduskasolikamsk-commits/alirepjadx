package com.aliexpress.aer.reviews.delivery.presentation.viewmodel;

import com.aliexpress.aer.reviews.delivery.data.pojo.GetDeliveryReviewConfigResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.a */
/* loaded from: classes4.dex */
public interface InterfaceC7190a {

    /* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.a$a */
    public static final class a implements InterfaceC7190a {

        /* renamed from: a */
        public static final a f22613a = new a();
    }

    /* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.a$b */
    public static final class b implements InterfaceC7190a {

        /* renamed from: a */
        public static final b f22614a = new b();
    }

    /* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.a$c */
    public static final class c implements InterfaceC7190a {

        /* renamed from: a */
        public final GetDeliveryReviewConfigResponse f22615a;

        public c(GetDeliveryReviewConfigResponse config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.f22615a = config;
        }

        /* renamed from: a */
        public final GetDeliveryReviewConfigResponse m27424a() {
            return this.f22615a;
        }
    }
}
