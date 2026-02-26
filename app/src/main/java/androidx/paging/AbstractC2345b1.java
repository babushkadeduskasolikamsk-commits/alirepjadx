package androidx.paging;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.paging.b1 */
/* loaded from: classes3.dex */
public abstract class AbstractC2345b1 {

    /* renamed from: a */
    public final CopyOnWriteArrayList f8467a = new CopyOnWriteArrayList();

    /* renamed from: b */
    public final AtomicBoolean f8468b = new AtomicBoolean(false);

    /* renamed from: androidx.paging.b1$a */
    public static abstract class a {

        /* renamed from: c */
        public static final b f8469c = new b(null);

        /* renamed from: a */
        public final int f8470a;

        /* renamed from: b */
        public final boolean f8471b;

        /* renamed from: androidx.paging.b1$a$a, reason: collision with other inner class name */
        public static final class C23502a extends a {

            /* renamed from: d */
            public final Object f8472d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C23502a(Object key, int i11, boolean z11) {
                super(i11, z11, null);
                Intrinsics.checkNotNullParameter(key, "key");
                this.f8472d = key;
            }

            @Override // androidx.paging.AbstractC2345b1.a
            /* renamed from: a */
            public Object mo11169a() {
                return this.f8472d;
            }
        }

        /* renamed from: androidx.paging.b1$a$b */
        public static final class b {
            public b() {
            }

            /* renamed from: a */
            public final a m11172a(LoadType loadType, Object obj, int i11, boolean z11) {
                Intrinsics.checkNotNullParameter(loadType, "loadType");
                int i12 = AbstractC2348c1.f8485a[loadType.ordinal()];
                if (i12 == 1) {
                    return new d(obj, i11, z11);
                }
                if (i12 == 2) {
                    if (obj != null) {
                        return new c(obj, i11, z11);
                    }
                    throw new IllegalArgumentException("key cannot be null for prepend");
                }
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (obj != null) {
                    return new C23502a(obj, i11, z11);
                }
                throw new IllegalArgumentException("key cannot be null for append");
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* renamed from: androidx.paging.b1$a$c */
        public static final class c extends a {

            /* renamed from: d */
            public final Object f8473d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Object key, int i11, boolean z11) {
                super(i11, z11, null);
                Intrinsics.checkNotNullParameter(key, "key");
                this.f8473d = key;
            }

            @Override // androidx.paging.AbstractC2345b1.a
            /* renamed from: a */
            public Object mo11169a() {
                return this.f8473d;
            }
        }

        /* renamed from: androidx.paging.b1$a$d */
        public static final class d extends a {

            /* renamed from: d */
            public final Object f8474d;

            public d(Object obj, int i11, boolean z11) {
                super(i11, z11, null);
                this.f8474d = obj;
            }

            @Override // androidx.paging.AbstractC2345b1.a
            /* renamed from: a */
            public Object mo11169a() {
                return this.f8474d;
            }
        }

        public a(int i11, boolean z11) {
            this.f8470a = i11;
            this.f8471b = z11;
        }

        /* renamed from: a */
        public abstract Object mo11169a();

        /* renamed from: b */
        public final int m11170b() {
            return this.f8470a;
        }

        /* renamed from: c */
        public final boolean m11171c() {
            return this.f8471b;
        }

        public /* synthetic */ a(int i11, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
            this(i11, z11);
        }
    }

    /* renamed from: androidx.paging.b1$b */
    public static abstract class b {

        /* renamed from: androidx.paging.b1$b$a */
        public static final class a extends b {

            /* renamed from: a */
            public final Throwable f8475a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Throwable throwable) {
                super(null);
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.f8475a = throwable;
            }

            /* renamed from: a */
            public final Throwable m11173a() {
                return this.f8475a;
            }

            public boolean equals(Object obj) {
                if (this != obj) {
                    return (obj instanceof a) && Intrinsics.areEqual(this.f8475a, ((a) obj).f8475a);
                }
                return true;
            }

            public int hashCode() {
                Throwable th2 = this.f8475a;
                if (th2 != null) {
                    return th2.hashCode();
                }
                return 0;
            }

            public String toString() {
                return "Error(throwable=" + this.f8475a + ")";
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: androidx.paging.b1$b$b, reason: collision with other inner class name */
        public static final class C23503b extends b {

            /* renamed from: a */
            public final List f8478a;

            /* renamed from: b */
            public final Object f8479b;

            /* renamed from: c */
            public final Object f8480c;

            /* renamed from: d */
            public final int f8481d;

            /* renamed from: e */
            public final int f8482e;

            /* renamed from: g */
            public static final a f8477g = new a(null);

            /* renamed from: f */
            public static final C23503b f8476f = new C23503b(CollectionsKt.emptyList(), null, null, 0, 0);

            /* renamed from: androidx.paging.b1$b$b$a */
            public static final class a {
                public a() {
                }

                public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C23503b(List data, Object obj, Object obj2, int i11, int i12) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                this.f8478a = data;
                this.f8479b = obj;
                this.f8480c = obj2;
                this.f8481d = i11;
                this.f8482e = i12;
                boolean z11 = true;
                if (!(i11 == Integer.MIN_VALUE || i11 >= 0)) {
                    throw new IllegalArgumentException("itemsBefore cannot be negative");
                }
                if (i12 != Integer.MIN_VALUE && i12 < 0) {
                    z11 = false;
                }
                if (!z11) {
                    throw new IllegalArgumentException("itemsAfter cannot be negative");
                }
            }

            /* renamed from: a */
            public final List m11174a() {
                return this.f8478a;
            }

            /* renamed from: b */
            public final int m11175b() {
                return this.f8482e;
            }

            /* renamed from: c */
            public final int m11176c() {
                return this.f8481d;
            }

            /* renamed from: d */
            public final Object m11177d() {
                return this.f8480c;
            }

            /* renamed from: e */
            public final Object m11178e() {
                return this.f8479b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C23503b)) {
                    return false;
                }
                C23503b c23503b = (C23503b) obj;
                return Intrinsics.areEqual(this.f8478a, c23503b.f8478a) && Intrinsics.areEqual(this.f8479b, c23503b.f8479b) && Intrinsics.areEqual(this.f8480c, c23503b.f8480c) && this.f8481d == c23503b.f8481d && this.f8482e == c23503b.f8482e;
            }

            public int hashCode() {
                List list = this.f8478a;
                int iHashCode = (list != null ? list.hashCode() : 0) * 31;
                Object obj = this.f8479b;
                int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
                Object obj2 = this.f8480c;
                return ((((iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f8481d) * 31) + this.f8482e;
            }

            public String toString() {
                return "Page(data=" + this.f8478a + ", prevKey=" + this.f8479b + ", nextKey=" + this.f8480c + ", itemsBefore=" + this.f8481d + ", itemsAfter=" + this.f8482e + ")";
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public C23503b(List data, Object obj, Object obj2) {
                this(data, obj, obj2, Integer.MIN_VALUE, Integer.MIN_VALUE);
                Intrinsics.checkNotNullParameter(data, "data");
            }
        }
    }

    /* renamed from: a */
    public final boolean m11164a() {
        return this.f8468b.get();
    }

    /* renamed from: b */
    public boolean mo10983b() {
        return false;
    }

    /* renamed from: c */
    public boolean m11165c() {
        return false;
    }

    /* renamed from: d */
    public abstract Object mo10984d(C2354e1 c2354e1);

    /* renamed from: e */
    public final void m11166e() {
        if (this.f8468b.compareAndSet(false, true)) {
            Iterator it = this.f8467a.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
        }
    }

    /* renamed from: f */
    public abstract Object mo10985f(a aVar, Continuation continuation);

    /* renamed from: g */
    public final void m11167g(Function0 onInvalidatedCallback) {
        Intrinsics.checkNotNullParameter(onInvalidatedCallback, "onInvalidatedCallback");
        this.f8467a.add(onInvalidatedCallback);
    }

    /* renamed from: h */
    public final void m11168h(Function0 onInvalidatedCallback) {
        Intrinsics.checkNotNullParameter(onInvalidatedCallback, "onInvalidatedCallback");
        this.f8467a.remove(onInvalidatedCallback);
    }
}
