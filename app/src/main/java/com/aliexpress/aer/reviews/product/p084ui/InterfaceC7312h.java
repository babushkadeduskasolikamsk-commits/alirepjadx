package com.aliexpress.aer.reviews.product.p084ui;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: com.aliexpress.aer.reviews.product.ui.h */
/* loaded from: classes4.dex */
public interface InterfaceC7312h {

    /* renamed from: a */
    public static final a f22851a = a.f22852a;

    /* renamed from: com.aliexpress.aer.reviews.product.ui.h$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f22852a = new a();

        /* renamed from: a */
        public final List m27831a() {
            return CollectionsKt.listOf((Object[]) new InterfaceC7312h[]{f.f22857b, c.f22854b, b.f22853b, e.f22856b, d.f22855b});
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.ui.h$b */
    public static final class b implements InterfaceC7312h {

        /* renamed from: b */
        public static final b f22853b = new b();

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h
        /* renamed from: a */
        public String mo27830a() {
            return "ReviewBadPhoto";
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h
        public String getStyle() {
            return "cta";
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.ui.h$c */
    public static final class c implements InterfaceC7312h {

        /* renamed from: b */
        public static final c f22854b = new c();

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h
        /* renamed from: a */
        public String mo27830a() {
            return "ReviewClose";
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h
        public String getStyle() {
            return "primary";
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.ui.h$d */
    public static final class d implements InterfaceC7312h {

        /* renamed from: b */
        public static final d f22855b = new d();

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h
        /* renamed from: a */
        public String mo27830a() {
            return "ReviewPhotoUploadErrorPublishTap";
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h
        public String getStyle() {
            return "cta";
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.ui.h$e */
    public static final class e implements InterfaceC7312h {

        /* renamed from: b */
        public static final e f22856b = new e();

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h
        /* renamed from: a */
        public String mo27830a() {
            return "ReviewPhotoUploadErrorReturnTap";
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h
        public String getStyle() {
            return "primary";
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.ui.h$f */
    public static final class f implements InterfaceC7312h {

        /* renamed from: b */
        public static final f f22857b = new f();

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h
        /* renamed from: a */
        public String mo27830a() {
            return "ReviewWriteUp";
        }

        @Override // com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h
        public String getStyle() {
            return "cta";
        }
    }

    /* renamed from: a */
    String mo27830a();

    String getStyle();
}
