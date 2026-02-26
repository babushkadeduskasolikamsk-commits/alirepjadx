package pf0;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.mail.libverify.p576k.C21149q;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: pf0.c */
/* loaded from: classes6.dex */
public abstract class AbstractC20178c implements Gsonable {

    @NotNull
    public static final c Companion = new c();

    @NotNull
    private final C21149q.b route;

    /* renamed from: pf0.c$a */
    public static final class a extends AbstractC20178c implements Gsonable {

        @NotNull
        public static final C23812a Companion = new C23812a();
        private final int fallbackTimeout;
        private final boolean isDisableDirectCall;
        private final boolean isIvr;

        @NotNull
        private final String phone;
        private final int totalFallbackTimeout;

        /* renamed from: pf0.c$a$a, reason: collision with other inner class name */
        public static final class C23812a {
        }

        public a() {
            this(0, 0, null, false, false, 31, null);
        }

        /* renamed from: b */
        public final int m64624b() {
            return this.fallbackTimeout;
        }

        /* renamed from: c */
        public final String m64625c() {
            return this.phone;
        }

        /* renamed from: d */
        public final int m64626d() {
            return this.totalFallbackTimeout;
        }

        /* renamed from: e */
        public final boolean m64627e() {
            return this.isDisableDirectCall;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.fallbackTimeout == aVar.fallbackTimeout && this.totalFallbackTimeout == aVar.totalFallbackTimeout && Intrinsics.areEqual(this.phone, aVar.phone) && this.isDisableDirectCall == aVar.isDisableDirectCall && this.isIvr == aVar.isIvr;
        }

        /* renamed from: f */
        public final boolean m64628f() {
            return this.isIvr;
        }

        public final int hashCode() {
            return AbstractC2394o.m11299a(this.isIvr) + ((AbstractC2394o.m11299a(this.isDisableDirectCall) + ((this.phone.hashCode() + ((this.totalFallbackTimeout + (this.fallbackTimeout * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "";
        }

        public /* synthetic */ a(int i11, int i12, String str, boolean z11, boolean z12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : i12, (i13 & 4) != 0 ? "" : str, (i13 & 8) != 0 ? false : z11, (i13 & 16) != 0 ? false : z12);
        }

        public a(int i11, int i12, @NotNull String str, boolean z11, boolean z12) {
            super(C21149q.b.CALLIN, null);
            this.fallbackTimeout = i11;
            this.totalFallbackTimeout = i12;
            this.phone = str;
            this.isDisableDirectCall = z11;
            this.isIvr = z12;
        }
    }

    /* renamed from: pf0.c$b */
    public static final class b extends AbstractC20178c implements Gsonable {

        @NotNull
        public static final a Companion = new a();

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionOptional;
        private final int fallbackTimeout;

        @Nullable
        private final String fragmentStart;

        /* renamed from: pf0.c$b$a */
        public static final class a {
        }

        public b() {
            this(0, null, null, null, 15, null);
        }

        /* renamed from: b */
        public final String m64629b() {
            return this.description;
        }

        /* renamed from: c */
        public final String m64630c() {
            return this.descriptionOptional;
        }

        /* renamed from: d */
        public final int m64631d() {
            return this.fallbackTimeout;
        }

        /* renamed from: e */
        public final String m64632e() {
            return this.fragmentStart;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.fallbackTimeout == bVar.fallbackTimeout && Intrinsics.areEqual(this.fragmentStart, bVar.fragmentStart) && Intrinsics.areEqual(this.description, bVar.description) && Intrinsics.areEqual(this.descriptionOptional, bVar.descriptionOptional);
        }

        public final int hashCode() {
            int i11 = this.fallbackTimeout * 31;
            String str = this.fragmentStart;
            int iHashCode = (i11 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.description;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.descriptionOptional;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            return "";
        }

        public /* synthetic */ b(int i11, String str, String str2, String str3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 0 : i11, (i12 & 2) != 0 ? null : str, (i12 & 4) != 0 ? null : str2, (i12 & 8) != 0 ? null : str3);
        }

        public b(int i11, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            super(C21149q.b.CALLUI, null);
            this.fallbackTimeout = i11;
            this.fragmentStart = str;
            this.description = str2;
            this.descriptionOptional = str3;
        }
    }

    /* renamed from: pf0.c$c */
    public static final class c {

        /* renamed from: pf0.c$c$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f59141a;

            static {
                int[] iArr = new int[C21149q.b.values().length];
                try {
                    iArr[C21149q.b.SMS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[C21149q.b.CALLUI.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[C21149q.b.CALLIN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[C21149q.b.MESSENGER.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f59141a = iArr;
            }
        }
    }

    /* renamed from: pf0.c$d */
    public static final class d extends AbstractC20178c implements Gsonable {

        @NotNull
        public static final a Companion = new a();

        @NotNull
        private final String description;
        private final int fallbackTimeout;

        /* renamed from: id */
        @NotNull
        private final String f59142id;

        @NotNull
        private final String name;

        /* renamed from: pf0.c$d$a */
        public static final class a {
        }

        public d() {
            this(0, null, null, null, 15, null);
        }

        /* renamed from: b */
        public final String m64633b() {
            return this.description;
        }

        /* renamed from: c */
        public final int m64634c() {
            return this.fallbackTimeout;
        }

        /* renamed from: d */
        public final String m64635d() {
            return this.f59142id;
        }

        /* renamed from: e */
        public final String m64636e() {
            return this.name;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.fallbackTimeout == dVar.fallbackTimeout && Intrinsics.areEqual(this.name, dVar.name) && Intrinsics.areEqual(this.f59142id, dVar.f59142id) && Intrinsics.areEqual(this.description, dVar.description);
        }

        public final int hashCode() {
            return this.description.hashCode() + ((this.f59142id.hashCode() + ((this.name.hashCode() + (this.fallbackTimeout * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "";
        }

        public /* synthetic */ d(int i11, String str, String str2, String str3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 0 : i11, (i12 & 2) != 0 ? "" : str, (i12 & 4) != 0 ? "" : str2, (i12 & 8) != 0 ? "" : str3);
        }

        public d(int i11, @NotNull String str, @NotNull String str2, @NotNull String str3) {
            super(C21149q.b.MESSENGER, null);
            this.fallbackTimeout = i11;
            this.name = str;
            this.f59142id = str2;
            this.description = str3;
        }
    }

    /* renamed from: pf0.c$e */
    public static final class e extends AbstractC20178c implements Gsonable {
        private final int fallbackTimeout;
        private int maxRedirects;

        @NotNull
        private String url;

        public e() {
            this(null, 0, 0, 7, null);
        }

        /* renamed from: b */
        public final int m64637b() {
            return this.fallbackTimeout;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return Intrinsics.areEqual(e.class, obj != null ? obj.getClass() : null) && Intrinsics.areEqual(this.url, ((e) obj).url);
        }

        public final int hashCode() {
            return this.url.hashCode();
        }

        public final String toString() {
            return "";
        }

        public /* synthetic */ e(String str, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? "" : str, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? 5000 : i12);
        }

        public e(@NotNull String str, int i11, int i12) {
            super(C21149q.b.MOBILEID, null);
            this.url = str;
            this.maxRedirects = i11;
            this.fallbackTimeout = i12;
        }
    }

    /* renamed from: pf0.c$f */
    public static final class f extends AbstractC20178c implements Gsonable {

        @NotNull
        public static final a Companion = new a();

        @Nullable
        private final Integer fallbackTimeout;

        /* renamed from: pf0.c$f$a */
        public static final class a {
        }

        public f() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: b */
        public final Integer m64638b() {
            return this.fallbackTimeout;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && Intrinsics.areEqual(this.fallbackTimeout, ((f) obj).fallbackTimeout);
        }

        public final int hashCode() {
            Integer num = this.fallbackTimeout;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public final String toString() {
            return "";
        }

        public /* synthetic */ f(Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : num);
        }

        public f(@Nullable Integer num) {
            super(C21149q.b.SMS, null);
            this.fallbackTimeout = num;
        }
    }

    public /* synthetic */ AbstractC20178c(C21149q.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    /* renamed from: a */
    public final C21149q.b m64623a() {
        return this.route;
    }

    private AbstractC20178c(C21149q.b bVar) {
        this.route = bVar;
    }
}
