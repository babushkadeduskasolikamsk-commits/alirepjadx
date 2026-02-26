package androidx.paging;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.paging.p */
/* loaded from: classes3.dex */
public abstract class AbstractC2397p {

    /* renamed from: a */
    public final boolean f8583a;

    /* renamed from: androidx.paging.p$a */
    public static final class a extends AbstractC2397p {

        /* renamed from: b */
        public final Throwable f8584b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable error) {
            super(false, null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.f8584b = error;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m11306a() == aVar.m11306a() && Intrinsics.areEqual(this.f8584b, aVar.f8584b);
        }

        public int hashCode() {
            return AbstractC2394o.m11299a(m11306a()) + this.f8584b.hashCode();
        }

        public String toString() {
            return "Error(endOfPaginationReached=" + m11306a() + ", error=" + this.f8584b + ')';
        }
    }

    /* renamed from: androidx.paging.p$b */
    public static final class b extends AbstractC2397p {

        /* renamed from: b */
        public static final b f8585b = new b();

        public b() {
            super(false, null);
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && m11306a() == ((b) obj).m11306a();
        }

        public int hashCode() {
            return AbstractC2394o.m11299a(m11306a());
        }

        public String toString() {
            return "Loading(endOfPaginationReached=" + m11306a() + ')';
        }
    }

    /* renamed from: androidx.paging.p$c */
    public static final class c extends AbstractC2397p {

        /* renamed from: d */
        public static final a f8588d = new a(null);

        /* renamed from: b */
        public static final c f8586b = new c(true);

        /* renamed from: c */
        public static final c f8587c = new c(false);

        /* renamed from: androidx.paging.p$c$a */
        public static final class a {
            public a() {
            }

            /* renamed from: a */
            public final c m11309a() {
                return c.f8586b;
            }

            /* renamed from: b */
            public final c m11310b() {
                return c.f8587c;
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public c(boolean z11) {
            super(z11, null);
        }

        public boolean equals(Object obj) {
            return (obj instanceof c) && m11306a() == ((c) obj).m11306a();
        }

        public int hashCode() {
            return AbstractC2394o.m11299a(m11306a());
        }

        public String toString() {
            return "NotLoading(endOfPaginationReached=" + m11306a() + ')';
        }
    }

    public AbstractC2397p(boolean z11) {
        this.f8583a = z11;
    }

    /* renamed from: a */
    public final boolean m11306a() {
        return this.f8583a;
    }

    public /* synthetic */ AbstractC2397p(boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11);
    }
}
