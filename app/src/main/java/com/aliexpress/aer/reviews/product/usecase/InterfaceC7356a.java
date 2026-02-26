package com.aliexpress.aer.reviews.product.usecase;

import com.aliexpress.aer.core.mediapicker.model.MediaSource;
import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import com.aliexpress.aer.reviews.product.viewmodel.data.ProductState;
import com.aliexpress.aer.reviews.product.viewmodel.model.Photo;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: com.aliexpress.aer.reviews.product.usecase.a */
/* loaded from: classes4.dex */
public interface InterfaceC7356a {

    /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$a */
    public interface a extends InterfaceC7356a {

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$a$a, reason: collision with other inner class name */
        public static final class C23665a implements a {

            /* renamed from: a */
            public final Exception f22944a;

            public C23665a(Exception exc) {
                this.f22944a = exc;
            }

            /* renamed from: a */
            public final Exception m27897a() {
                return this.f22944a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23665a) && Intrinsics.areEqual(this.f22944a, ((C23665a) obj).f22944a);
            }

            public int hashCode() {
                Exception exc = this.f22944a;
                if (exc == null) {
                    return 0;
                }
                return exc.hashCode();
            }

            public String toString() {
                return "Error(exception=" + this.f22944a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$a$b */
        public static final class b implements a {

            /* renamed from: a */
            public static final b f22945a = new b();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 2074574204;
            }

            public String toString() {
                return "Load";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$a$c */
        public static final class c implements a {

            /* renamed from: a */
            public final ConfigResult f22946a;

            public c(ConfigResult data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.f22946a = data;
            }

            /* renamed from: a */
            public final ConfigResult m27898a() {
                return this.f22946a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f22946a, ((c) obj).f22946a);
            }

            public int hashCode() {
                return this.f22946a.hashCode();
            }

            public String toString() {
                return "Restored(data=" + this.f22946a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$a$d */
        public static final class d implements a {

            /* renamed from: a */
            public final ConfigResult f22947a;

            public d(ConfigResult data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.f22947a = data;
            }

            /* renamed from: a */
            public final ConfigResult m27899a() {
                return this.f22947a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f22947a, ((d) obj).f22947a);
            }

            public int hashCode() {
                return this.f22947a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f22947a + ")";
            }
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$b */
    public static final class b implements InterfaceC7356a {

        /* renamed from: a */
        public final ConfigResult f22948a;

        /* renamed from: b */
        public final ProductState.Rating f22949b;

        /* renamed from: c */
        public final ProductState.SendButton f22950c;

        public b(ConfigResult config, ProductState.Rating rating, ProductState.SendButton sendButton) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(rating, "rating");
            Intrinsics.checkNotNullParameter(sendButton, "sendButton");
            this.f22948a = config;
            this.f22949b = rating;
            this.f22950c = sendButton;
        }

        /* renamed from: a */
        public final ConfigResult m27900a() {
            return this.f22948a;
        }

        /* renamed from: b */
        public final ProductState.Rating m27901b() {
            return this.f22949b;
        }

        /* renamed from: c */
        public final ProductState.SendButton m27902c() {
            return this.f22950c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f22948a, bVar.f22948a) && Intrinsics.areEqual(this.f22949b, bVar.f22949b) && Intrinsics.areEqual(this.f22950c, bVar.f22950c);
        }

        public int hashCode() {
            return (((this.f22948a.hashCode() * 31) + this.f22949b.hashCode()) * 31) + this.f22950c.hashCode();
        }

        public String toString() {
            return "ConfigInit(config=" + this.f22948a + ", rating=" + this.f22949b + ", sendButton=" + this.f22950c + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$c */
    public static final class c implements InterfaceC7356a {

        /* renamed from: a */
        public final ConfigResult f22951a;

        public c(ConfigResult config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.f22951a = config;
        }

        /* renamed from: a */
        public final ConfigResult m27903a() {
            return this.f22951a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.f22951a, ((c) obj).f22951a);
        }

        public int hashCode() {
            return this.f22951a.hashCode();
        }

        public String toString() {
            return "ConfigRestore(config=" + this.f22951a + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$d */
    public interface d extends InterfaceC7356a {

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$d$a */
        public static final class a implements d {

            /* renamed from: a */
            public static final a f22952a = new a();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return 1507325348;
            }

            public String toString() {
                return "GooglePlayNotRequested";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$d$b */
        public static final class b implements d {

            /* renamed from: a */
            public final float f22953a;

            public b(float f11) {
                this.f22953a = f11;
            }

            /* renamed from: a */
            public final float m27904a() {
                return this.f22953a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Float.compare(this.f22953a, ((b) obj).f22953a) == 0;
            }

            public int hashCode() {
                return Float.floatToIntBits(this.f22953a);
            }

            public String toString() {
                return "OpenGooglePlayReview(reviewRating=" + this.f22953a + ")";
            }
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$e */
    public interface e extends InterfaceC7356a {

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$e$a */
        public static final class a implements e {

            /* renamed from: a */
            public static final a f22954a = new a();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return 1958977447;
            }

            public String toString() {
                return "DetailizationGatewayEnd";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$e$b */
        public static final class b implements e {

            /* renamed from: a */
            public final long f22955a;

            public b(long j11) {
                this.f22955a = j11;
            }

            /* renamed from: a */
            public final long m27905a() {
                return this.f22955a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.f22955a == ((b) obj).f22955a;
            }

            public int hashCode() {
                return AbstractC0051k.m126a(this.f22955a);
            }

            public String toString() {
                return "SendDetailization(reviewId=" + this.f22955a + ")";
            }
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$f */
    public static final class f implements InterfaceC7356a {

        /* renamed from: a */
        public static final f f22956a = new f();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof f);
        }

        public int hashCode() {
            return 2036673079;
        }

        public String toString() {
            return "DetailizationEnd";
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$g */
    public interface g extends InterfaceC7356a {

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$g$a */
        public static final class a implements g {

            /* renamed from: a */
            public final List f22957a;

            public a(List problems) {
                Intrinsics.checkNotNullParameter(problems, "problems");
                this.f22957a = problems;
            }

            /* renamed from: a */
            public final List m27906a() {
                return this.f22957a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f22957a, ((a) obj).f22957a);
            }

            public int hashCode() {
                return this.f22957a.hashCode();
            }

            public String toString() {
                return "MediaProblems(problems=" + this.f22957a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$g$b */
        public static final class b implements g {

            /* renamed from: a */
            public static final b f22958a = new b();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 1022512767;
            }

            public String toString() {
                return "NoAvailableSlots";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$g$c */
        public static final class c implements g {

            /* renamed from: a */
            public static final c f22959a = new c();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return 504385431;
            }

            public String toString() {
                return "NothingToUpload";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$g$d */
        public static final class d implements g {

            /* renamed from: a */
            public final Photo f22960a;

            public d(Photo photo) {
                Intrinsics.checkNotNullParameter(photo, "photo");
                this.f22960a = photo;
            }

            /* renamed from: a */
            public final Photo m27907a() {
                return this.f22960a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f22960a, ((d) obj).f22960a);
            }

            public int hashCode() {
                return this.f22960a.hashCode();
            }

            public String toString() {
                return "PhotoStatusUpdate(photo=" + this.f22960a + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$g$e */
        public static final class e implements g {

            /* renamed from: a */
            public final List f22961a;

            /* renamed from: b */
            public final MediaSource f22962b;

            public e(List files, MediaSource source) {
                Intrinsics.checkNotNullParameter(files, "files");
                Intrinsics.checkNotNullParameter(source, "source");
                this.f22961a = files;
                this.f22962b = source;
            }

            /* renamed from: a */
            public final List m27908a() {
                return this.f22961a;
            }

            /* renamed from: b */
            public final MediaSource m27909b() {
                return this.f22962b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return Intrinsics.areEqual(this.f22961a, eVar.f22961a) && this.f22962b == eVar.f22962b;
            }

            public int hashCode() {
                return (this.f22961a.hashCode() * 31) + this.f22962b.hashCode();
            }

            public String toString() {
                return "ReadyToUpload(files=" + this.f22961a + ", source=" + this.f22962b + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$g$f */
        public static final class f implements g {

            /* renamed from: a */
            public static final f f22963a = new f();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof f);
            }

            public int hashCode() {
                return -271638308;
            }

            public String toString() {
                return "Restore";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$g$g, reason: collision with other inner class name */
        public static final class C23666g implements g {

            /* renamed from: a */
            public static final C23666g f22964a = new C23666g();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23666g);
            }

            public int hashCode() {
                return 400404556;
            }

            public String toString() {
                return "UploadComplete";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$g$h */
        public static final class h implements g {

            /* renamed from: a */
            public final Pair f22965a;

            public h(Pair mediaJob) {
                Intrinsics.checkNotNullParameter(mediaJob, "mediaJob");
                this.f22965a = mediaJob;
            }

            /* renamed from: a */
            public final Pair m27910a() {
                return this.f22965a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof h) && Intrinsics.areEqual(this.f22965a, ((h) obj).f22965a);
            }

            public int hashCode() {
                return this.f22965a.hashCode();
            }

            public String toString() {
                return "UploadStart(mediaJob=" + this.f22965a + ")";
            }
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$h */
    public interface h extends InterfaceC7356a {

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$h$a */
        public static final class a implements h {

            /* renamed from: a */
            public static final a f22966a = new a();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return -943291831;
            }

            public String toString() {
                return "ReviewError";
            }
        }

        /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$h$b */
        public static final class b implements h {

            /* renamed from: a */
            public final long f22967a;

            public b(long j11) {
                this.f22967a = j11;
            }

            /* renamed from: a */
            public final long m27911a() {
                return this.f22967a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.f22967a == ((b) obj).f22967a;
            }

            public int hashCode() {
                return AbstractC0051k.m126a(this.f22967a);
            }

            public String toString() {
                return "ReviewSent(reviewId=" + this.f22967a + ")";
            }
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.product.usecase.a$i */
    public static final class i implements InterfaceC7356a {

        /* renamed from: a */
        public static final i f22968a = new i();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof i);
        }

        public int hashCode() {
            return -1172506721;
        }

        public String toString() {
            return "ReviewSent";
        }
    }
}
