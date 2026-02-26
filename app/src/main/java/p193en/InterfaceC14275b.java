package p193en;

import androidx.paging.AbstractC2394o;
import com.aliexpress.aer.core.mediapicker.model.MediaSource;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: en.b */
/* loaded from: classes4.dex */
public interface InterfaceC14275b {

    /* renamed from: en.b$a */
    public interface a extends InterfaceC14275b {

        /* renamed from: en.b$a$a, reason: collision with other inner class name */
        public static final class C23712a implements a {

            /* renamed from: a */
            public final boolean f42160a;

            public C23712a(boolean z11) {
                this.f42160a = z11;
            }

            /* renamed from: a */
            public final boolean m50397a() {
                return this.f42160a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23712a) && this.f42160a == ((C23712a) obj).f42160a;
            }

            public int hashCode() {
                return AbstractC2394o.m11299a(this.f42160a);
            }

            public String toString() {
                return "AnonymousSwitch(value=" + this.f42160a + ")";
            }
        }

        /* renamed from: en.b$a$b */
        public static final class b implements a {

            /* renamed from: a */
            public static final b f42161a = new b();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -669157327;
            }

            public String toString() {
                return "CloseScreen";
            }
        }

        /* renamed from: en.b$a$c */
        public static final class c implements a {

            /* renamed from: a */
            public final String f42162a;

            public c(String str) {
                this.f42162a = str;
            }

            /* renamed from: a */
            public final String m50398a() {
                return this.f42162a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f42162a, ((c) obj).f42162a);
            }

            public int hashCode() {
                String str = this.f42162a;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "CommentChanged(comment=" + this.f42162a + ")";
            }
        }

        /* renamed from: en.b$a$d */
        public static final class d implements a {

            /* renamed from: a */
            public static final d f42163a = new d();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof d);
            }

            public int hashCode() {
                return 877569522;
            }

            public String toString() {
                return "CommentTouched";
            }
        }

        /* renamed from: en.b$a$e */
        public static final class e implements a {

            /* renamed from: a */
            public static final e f42164a = new e();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof e);
            }

            public int hashCode() {
                return 1207385051;
            }

            public String toString() {
                return "GooglePlayDialogFinish";
            }
        }

        /* renamed from: en.b$a$f */
        public static final class f implements a {

            /* renamed from: a */
            public final float f42165a;

            public f(float f11) {
                this.f42165a = f11;
            }

            /* renamed from: a */
            public final float m50399a() {
                return this.f42165a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && Float.compare(this.f42165a, ((f) obj).f42165a) == 0;
            }

            public int hashCode() {
                return Float.floatToIntBits(this.f42165a);
            }

            public String toString() {
                return "RatingUpdate(value=" + this.f42165a + ")";
            }
        }
    }

    /* renamed from: en.b$b */
    public interface b extends InterfaceC14275b {

        /* renamed from: en.b$b$a */
        public static final class a implements b {

            /* renamed from: a */
            public final long f42166a;

            /* renamed from: b */
            public final int f42167b;

            public a(long j11, int i11) {
                this.f42166a = j11;
                this.f42167b = i11;
            }

            /* renamed from: a */
            public final long m50400a() {
                return this.f42166a;
            }

            /* renamed from: b */
            public final int m50401b() {
                return this.f42167b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f42166a == aVar.f42166a && this.f42167b == aVar.f42167b;
            }

            public int hashCode() {
                return (AbstractC0051k.m126a(this.f42166a) * 31) + this.f42167b;
            }

            public String toString() {
                return "DetailRatingUpdate(id=" + this.f42166a + ", value=" + this.f42167b + ")";
            }
        }

        /* renamed from: en.b$b$b, reason: collision with other inner class name */
        public static final class C23713b implements b {

            /* renamed from: a */
            public static final C23713b f42168a = new C23713b();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C23713b);
            }

            public int hashCode() {
                return 419292515;
            }

            public String toString() {
                return "NotRecommend";
            }
        }

        /* renamed from: en.b$b$c */
        public static final class c implements b {

            /* renamed from: a */
            public static final c f42169a = new c();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof c);
            }

            public int hashCode() {
                return -226891582;
            }

            public String toString() {
                return "Recommend";
            }
        }
    }

    /* renamed from: en.b$c */
    public interface c extends InterfaceC14275b {

        /* renamed from: en.b$c$a */
        public static final class a implements c {

            /* renamed from: a */
            public static final a f42170a = new a();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return 989932517;
            }

            public String toString() {
                return "AddFromCamera";
            }
        }

        /* renamed from: en.b$c$b */
        public static final class b implements c {

            /* renamed from: a */
            public static final b f42171a = new b();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -122542446;
            }

            public String toString() {
                return "AddFromGallery";
            }
        }

        /* renamed from: en.b$c$c, reason: collision with other inner class name */
        public static final class C23714c implements c {

            /* renamed from: a */
            public final List f42172a;

            /* renamed from: b */
            public final MediaSource f42173b;

            public C23714c(List files, MediaSource source) {
                Intrinsics.checkNotNullParameter(files, "files");
                Intrinsics.checkNotNullParameter(source, "source");
                this.f42172a = files;
                this.f42173b = source;
            }

            /* renamed from: a */
            public final List m50402a() {
                return this.f42172a;
            }

            /* renamed from: b */
            public final MediaSource m50403b() {
                return this.f42173b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23714c)) {
                    return false;
                }
                C23714c c23714c = (C23714c) obj;
                return Intrinsics.areEqual(this.f42172a, c23714c.f42172a) && this.f42173b == c23714c.f42173b;
            }

            public int hashCode() {
                return (this.f42172a.hashCode() * 31) + this.f42173b.hashCode();
            }

            public String toString() {
                return "AddedMedia(files=" + this.f42172a + ", source=" + this.f42173b + ")";
            }
        }

        /* renamed from: en.b$c$d */
        public static final class d implements c {

            /* renamed from: a */
            public final String f42174a;

            public d(String photoId) {
                Intrinsics.checkNotNullParameter(photoId, "photoId");
                this.f42174a = photoId;
            }

            /* renamed from: a */
            public final String m50404a() {
                return this.f42174a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f42174a, ((d) obj).f42174a);
            }

            public int hashCode() {
                return this.f42174a.hashCode();
            }

            public String toString() {
                return "ChoosePhoto(photoId=" + this.f42174a + ")";
            }
        }

        /* renamed from: en.b$c$e */
        public static final class e implements c {

            /* renamed from: a */
            public final String f42175a;

            public e(String photoId) {
                Intrinsics.checkNotNullParameter(photoId, "photoId");
                this.f42175a = photoId;
            }

            /* renamed from: a */
            public final String m50405a() {
                return this.f42175a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && Intrinsics.areEqual(this.f42175a, ((e) obj).f42175a);
            }

            public int hashCode() {
                return this.f42175a.hashCode();
            }

            public String toString() {
                return "Remove(photoId=" + this.f42175a + ")";
            }
        }

        /* renamed from: en.b$c$f */
        public static final class f implements c {

            /* renamed from: a */
            public final String f42176a;

            public f(String photoId) {
                Intrinsics.checkNotNullParameter(photoId, "photoId");
                this.f42176a = photoId;
            }

            /* renamed from: a */
            public final String m50406a() {
                return this.f42176a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && Intrinsics.areEqual(this.f42176a, ((f) obj).f42176a);
            }

            public int hashCode() {
                return this.f42176a.hashCode();
            }

            public String toString() {
                return "Retry(photoId=" + this.f42176a + ")";
            }
        }
    }

    /* renamed from: en.b$d */
    public interface d extends InterfaceC14275b {

        /* renamed from: en.b$d$a */
        public static final class a implements d {

            /* renamed from: a */
            public final boolean f42177a;

            public a(boolean z11) {
                this.f42177a = z11;
            }

            /* renamed from: a */
            public final boolean m50407a() {
                return this.f42177a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && this.f42177a == ((a) obj).f42177a;
            }

            public int hashCode() {
                return AbstractC2394o.m11299a(this.f42177a);
            }

            public String toString() {
                return "Publish(ignorePhotos=" + this.f42177a + ")";
            }

            public /* synthetic */ a(boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? false : z11);
            }
        }
    }
}
