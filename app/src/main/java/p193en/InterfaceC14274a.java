package p193en;

import androidx.paging.AbstractC2394o;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: en.a */
/* loaded from: classes4.dex */
public interface InterfaceC14274a {

    /* renamed from: en.a$a */
    public static final class a implements InterfaceC14274a {

        /* renamed from: a */
        public static final a f42130a = new a();
    }

    /* renamed from: en.a$b */
    public static final class b implements InterfaceC14274a {

        /* renamed from: a */
        public static final b f42131a = new b();
    }

    /* renamed from: en.a$c */
    public static final class c implements InterfaceC14274a {

        /* renamed from: a */
        public final String f42132a;

        /* renamed from: b */
        public final String f42133b;

        /* renamed from: c */
        public final String f42134c;

        /* renamed from: d */
        public final String f42135d;

        public c(String title, String subtitle, String closeAnywayButton, String abortButton) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(closeAnywayButton, "closeAnywayButton");
            Intrinsics.checkNotNullParameter(abortButton, "abortButton");
            this.f42132a = title;
            this.f42133b = subtitle;
            this.f42134c = closeAnywayButton;
            this.f42135d = abortButton;
        }

        /* renamed from: a */
        public final String m50372a() {
            return this.f42135d;
        }

        /* renamed from: b */
        public final String m50373b() {
            return this.f42134c;
        }

        /* renamed from: c */
        public final String m50374c() {
            return this.f42133b;
        }

        /* renamed from: d */
        public final String m50375d() {
            return this.f42132a;
        }
    }

    /* renamed from: en.a$d */
    public static final class d implements InterfaceC14274a {

        /* renamed from: a */
        public static final d f42136a = new d();
    }

    /* renamed from: en.a$e */
    public static final class e implements InterfaceC14274a {

        /* renamed from: a */
        public final String f42137a;

        /* renamed from: b */
        public final String f42138b;

        /* renamed from: c */
        public final String f42139c;

        /* renamed from: d */
        public final String f42140d;

        public e(String title, String description, String publishAnywayButton, String abortButton) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(publishAnywayButton, "publishAnywayButton");
            Intrinsics.checkNotNullParameter(abortButton, "abortButton");
            this.f42137a = title;
            this.f42138b = description;
            this.f42139c = publishAnywayButton;
            this.f42140d = abortButton;
        }

        /* renamed from: a */
        public final String m50376a() {
            return this.f42140d;
        }

        /* renamed from: b */
        public final String m50377b() {
            return this.f42138b;
        }

        /* renamed from: c */
        public final String m50378c() {
            return this.f42139c;
        }

        /* renamed from: d */
        public final String m50379d() {
            return this.f42137a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f42137a, eVar.f42137a) && Intrinsics.areEqual(this.f42138b, eVar.f42138b) && Intrinsics.areEqual(this.f42139c, eVar.f42139c) && Intrinsics.areEqual(this.f42140d, eVar.f42140d);
        }

        public int hashCode() {
            return (((((this.f42137a.hashCode() * 31) + this.f42138b.hashCode()) * 31) + this.f42139c.hashCode()) * 31) + this.f42140d.hashCode();
        }

        public String toString() {
            return "OpenPhotoUploadErrorOnSubmissionDialog(title=" + this.f42137a + ", description=" + this.f42138b + ", publishAnywayButton=" + this.f42139c + ", abortButton=" + this.f42140d + ")";
        }
    }

    /* renamed from: en.a$f */
    public static final class f implements InterfaceC14274a {

        /* renamed from: a */
        public final String f42141a;

        /* renamed from: b */
        public final String f42142b;

        /* renamed from: c */
        public final String f42143c;

        /* renamed from: d */
        public final boolean f42144d;

        public f(String title, String description, String button, boolean z11) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(button, "button");
            this.f42141a = title;
            this.f42142b = description;
            this.f42143c = button;
            this.f42144d = z11;
        }

        /* renamed from: a */
        public final String m50380a() {
            return this.f42143c;
        }

        /* renamed from: b */
        public final String m50381b() {
            return this.f42142b;
        }

        /* renamed from: c */
        public final String m50382c() {
            return this.f42141a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.areEqual(this.f42141a, fVar.f42141a) && Intrinsics.areEqual(this.f42142b, fVar.f42142b) && Intrinsics.areEqual(this.f42143c, fVar.f42143c) && this.f42144d == fVar.f42144d;
        }

        public int hashCode() {
            return (((((this.f42141a.hashCode() * 31) + this.f42142b.hashCode()) * 31) + this.f42143c.hashCode()) * 31) + AbstractC2394o.m11299a(this.f42144d);
        }

        public String toString() {
            return "OpenSubmissionIssueDialog(title=" + this.f42141a + ", description=" + this.f42142b + ", button=" + this.f42143c + ", hasCountLimit=" + this.f42144d + ")";
        }
    }

    /* renamed from: en.a$g */
    public interface g extends InterfaceC14274a {

        /* renamed from: en.a$g$a */
        public static final class a implements g {

            /* renamed from: a */
            public final Long f42145a;

            /* renamed from: b */
            public final long f42146b;

            /* renamed from: c */
            public final int f42147c;

            /* renamed from: d */
            public final String f42148d;

            public a(Long l11, long j11, int i11, String orderId) {
                Intrinsics.checkNotNullParameter(orderId, "orderId");
                this.f42145a = l11;
                this.f42146b = j11;
                this.f42147c = i11;
                this.f42148d = orderId;
            }

            /* renamed from: a */
            public final String m50383a() {
                return this.f42148d;
            }

            /* renamed from: b */
            public final long m50384b() {
                return this.f42146b;
            }

            /* renamed from: c */
            public final int m50385c() {
                return this.f42147c;
            }

            /* renamed from: d */
            public final Long m50386d() {
                return this.f42145a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.areEqual(this.f42145a, aVar.f42145a) && this.f42146b == aVar.f42146b && this.f42147c == aVar.f42147c && Intrinsics.areEqual(this.f42148d, aVar.f42148d);
            }

            public int hashCode() {
                Long l11 = this.f42145a;
                return ((((((l11 == null ? 0 : l11.hashCode()) * 31) + AbstractC0051k.m126a(this.f42146b)) * 31) + this.f42147c) * 31) + this.f42148d.hashCode();
            }

            public String toString() {
                return "OpenDetailization(reviewId=" + this.f42145a + ", productId=" + this.f42146b + ", productSource=" + this.f42147c + ", orderId=" + this.f42148d + ")";
            }
        }

        /* renamed from: en.a$g$b */
        public static final class b implements g {

            /* renamed from: a */
            public final String f42149a;

            /* renamed from: b */
            public final List f42150b;

            /* renamed from: c */
            public final int f42151c;

            /* renamed from: d */
            public final int f42152d;

            public b(String title, List mediaList, int i11, int i12) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(mediaList, "mediaList");
                this.f42149a = title;
                this.f42150b = mediaList;
                this.f42151c = i11;
                this.f42152d = i12;
            }

            /* renamed from: a */
            public final int m50387a() {
                return this.f42152d;
            }

            /* renamed from: b */
            public final List m50388b() {
                return this.f42150b;
            }

            /* renamed from: c */
            public final int m50389c() {
                return this.f42151c;
            }

            /* renamed from: d */
            public final String m50390d() {
                return this.f42149a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f42149a, bVar.f42149a) && Intrinsics.areEqual(this.f42150b, bVar.f42150b) && this.f42151c == bVar.f42151c && this.f42152d == bVar.f42152d;
            }

            public int hashCode() {
                return (((((this.f42149a.hashCode() * 31) + this.f42150b.hashCode()) * 31) + this.f42151c) * 31) + this.f42152d;
            }

            public String toString() {
                return "OpenGallery(title=" + this.f42149a + ", mediaList=" + this.f42150b + ", position=" + this.f42151c + ", count=" + this.f42152d + ")";
            }
        }

        /* renamed from: en.a$g$c */
        public static final class c implements g {

            /* renamed from: a */
            public static final c f42153a = new c();
        }

        /* renamed from: en.a$g$d */
        public static final class d implements g {

            /* renamed from: a */
            public final boolean f42154a;

            /* renamed from: b */
            public final String f42155b;

            public d(boolean z11, String orderId) {
                Intrinsics.checkNotNullParameter(orderId, "orderId");
                this.f42154a = z11;
                this.f42155b = orderId;
            }

            /* renamed from: a */
            public final String m50391a() {
                return this.f42155b;
            }

            /* renamed from: b */
            public final boolean m50392b() {
                return this.f42154a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return this.f42154a == dVar.f42154a && Intrinsics.areEqual(this.f42155b, dVar.f42155b);
            }

            public int hashCode() {
                return (AbstractC2394o.m11299a(this.f42154a) * 31) + this.f42155b.hashCode();
            }

            public String toString() {
                return "OpenRateMoreProducts(isRateMoreProductsDisable=" + this.f42154a + ", orderId=" + this.f42155b + ")";
            }
        }
    }

    /* renamed from: en.a$h */
    public static final class h implements InterfaceC14274a {

        /* renamed from: a */
        public final String f42156a;

        public h(String str) {
            this.f42156a = str;
        }

        /* renamed from: a */
        public final String m50393a() {
            return this.f42156a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && Intrinsics.areEqual(this.f42156a, ((h) obj).f42156a);
        }

        public int hashCode() {
            String str = this.f42156a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "ShowCountIssueToast(message=" + this.f42156a + ")";
        }
    }

    /* renamed from: en.a$i */
    public static final class i implements InterfaceC14274a {

        /* renamed from: a */
        public final String f42157a;

        public i(String str) {
            this.f42157a = str;
        }

        /* renamed from: a */
        public final String m50394a() {
            return this.f42157a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && Intrinsics.areEqual(this.f42157a, ((i) obj).f42157a);
        }

        public int hashCode() {
            String str = this.f42157a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "ShowPartiallyFailedImageUploadToast(message=" + this.f42157a + ")";
        }
    }

    /* renamed from: en.a$j */
    public static final class j implements InterfaceC14274a {

        /* renamed from: a */
        public final String f42158a;

        public j(String str) {
            this.f42158a = str;
        }

        /* renamed from: a */
        public final String m50395a() {
            return this.f42158a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && Intrinsics.areEqual(this.f42158a, ((j) obj).f42158a);
        }

        public int hashCode() {
            String str = this.f42158a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "ShowSubmissionErrorToast(message=" + this.f42158a + ")";
        }
    }

    /* renamed from: en.a$k */
    public static final class k implements InterfaceC14274a {

        /* renamed from: a */
        public final String f42159a;

        public k(String str) {
            this.f42159a = str;
        }

        /* renamed from: a */
        public final String m50396a() {
            return this.f42159a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && Intrinsics.areEqual(this.f42159a, ((k) obj).f42159a);
        }

        public int hashCode() {
            String str = this.f42159a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "ShowSubmissionSuccessToast(message=" + this.f42159a + ")";
        }
    }
}
