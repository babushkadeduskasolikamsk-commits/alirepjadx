package androidx.paging;

import androidx.paging.AbstractC2397p;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class PageEvent {

    public static final class Insert extends PageEvent {

        /* renamed from: f */
        public static final Insert f8338f;

        /* renamed from: g */
        public static final C2294a f8339g;

        /* renamed from: a */
        public final LoadType f8340a;

        /* renamed from: b */
        public final List f8341b;

        /* renamed from: c */
        public final int f8342c;

        /* renamed from: d */
        public final int f8343d;

        /* renamed from: e */
        public final C2349d f8344e;

        /* renamed from: androidx.paging.PageEvent$Insert$a */
        public static final class C2294a {
            public C2294a() {
            }

            /* renamed from: a */
            public final Insert m11006a(List pages, int i11, C2349d combinedLoadStates) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                Intrinsics.checkNotNullParameter(combinedLoadStates, "combinedLoadStates");
                return new Insert(LoadType.APPEND, pages, -1, i11, combinedLoadStates, null);
            }

            /* renamed from: b */
            public final Insert m11007b(List pages, int i11, C2349d combinedLoadStates) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                Intrinsics.checkNotNullParameter(combinedLoadStates, "combinedLoadStates");
                return new Insert(LoadType.PREPEND, pages, i11, -1, combinedLoadStates, null);
            }

            /* renamed from: c */
            public final Insert m11008c(List pages, int i11, int i12, C2349d combinedLoadStates) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                Intrinsics.checkNotNullParameter(combinedLoadStates, "combinedLoadStates");
                return new Insert(LoadType.REFRESH, pages, i11, i12, combinedLoadStates, null);
            }

            /* renamed from: d */
            public final Insert m11009d() {
                return Insert.f8338f;
            }

            public /* synthetic */ C2294a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            C2294a c2294a = new C2294a(null);
            f8339g = c2294a;
            List listListOf = CollectionsKt.listOf(C2378m1.f8530f.m11227a());
            AbstractC2397p.c.a aVar = AbstractC2397p.c.f8588d;
            f8338f = c2294a.m11008c(listListOf, 0, 0, new C2349d(aVar.m11310b(), aVar.m11309a(), aVar.m11309a(), new C2402r(aVar.m11310b(), aVar.m11309a(), aVar.m11309a()), null, 16, null));
        }

        public /* synthetic */ Insert(LoadType loadType, List list, int i11, int i12, C2349d c2349d, DefaultConstructorMarker defaultConstructorMarker) {
            this(loadType, list, i11, i12, c2349d);
        }

        /* renamed from: i */
        public static /* synthetic */ Insert m10999i(Insert insert, LoadType loadType, List list, int i11, int i12, C2349d c2349d, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                loadType = insert.f8340a;
            }
            if ((i13 & 2) != 0) {
                list = insert.f8341b;
            }
            if ((i13 & 4) != 0) {
                i11 = insert.f8342c;
            }
            if ((i13 & 8) != 0) {
                i12 = insert.f8343d;
            }
            if ((i13 & 16) != 0) {
                c2349d = insert.f8344e;
            }
            C2349d c2349d2 = c2349d;
            int i14 = i11;
            return insert.m11000h(loadType, list, i14, i12, c2349d2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:17:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00c7  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0124  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0162  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Type inference failed for: r10v8, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r11v9, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r14v5, types: [java.util.Collection] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x009e -> B:18:0x00c1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0108 -> B:27:0x011c). Please report as a decompilation issue!!! */
        @Override // androidx.paging.PageEvent
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object mo10995a(kotlin.jvm.functions.Function2 r19, kotlin.coroutines.Continuation r20) {
            /*
                Method dump skipped, instructions count: 376
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageEvent.Insert.mo10995a(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:17:0x00a3  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0141 A[LOOP:0: B:32:0x0137->B:34:0x0141, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0158  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x016e  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Type inference failed for: r10v8, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r11v9, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r14v6, types: [java.util.Collection] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00a3 -> B:18:0x00c6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0112 -> B:27:0x0120). Please report as a decompilation issue!!! */
        @Override // androidx.paging.PageEvent
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object mo10996c(kotlin.jvm.functions.Function2 r18, kotlin.coroutines.Continuation r19) {
            /*
                Method dump skipped, instructions count: 388
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageEvent.Insert.mo10996c(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0113  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Type inference failed for: r13v8, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r7v10, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r9v8, types: [java.util.Collection] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0091 -> B:18:0x00b4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00e8 -> B:24:0x00f0). Please report as a decompilation issue!!! */
        @Override // androidx.paging.PageEvent
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object mo10997e(kotlin.jvm.functions.Function2 r18, kotlin.coroutines.Continuation r19) {
            /*
                Method dump skipped, instructions count: 297
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageEvent.Insert.mo10997e(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Insert)) {
                return false;
            }
            Insert insert = (Insert) obj;
            return Intrinsics.areEqual(this.f8340a, insert.f8340a) && Intrinsics.areEqual(this.f8341b, insert.f8341b) && this.f8342c == insert.f8342c && this.f8343d == insert.f8343d && Intrinsics.areEqual(this.f8344e, insert.f8344e);
        }

        /* renamed from: h */
        public final Insert m11000h(LoadType loadType, List pages, int i11, int i12, C2349d combinedLoadStates) {
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            Intrinsics.checkNotNullParameter(pages, "pages");
            Intrinsics.checkNotNullParameter(combinedLoadStates, "combinedLoadStates");
            return new Insert(loadType, pages, i11, i12, combinedLoadStates);
        }

        public int hashCode() {
            LoadType loadType = this.f8340a;
            int iHashCode = (loadType != null ? loadType.hashCode() : 0) * 31;
            List list = this.f8341b;
            int iHashCode2 = (((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.f8342c) * 31) + this.f8343d) * 31;
            C2349d c2349d = this.f8344e;
            return iHashCode2 + (c2349d != null ? c2349d.hashCode() : 0);
        }

        /* renamed from: j */
        public final C2349d m11001j() {
            return this.f8344e;
        }

        /* renamed from: k */
        public final LoadType m11002k() {
            return this.f8340a;
        }

        /* renamed from: l */
        public final List m11003l() {
            return this.f8341b;
        }

        /* renamed from: m */
        public final int m11004m() {
            return this.f8343d;
        }

        /* renamed from: n */
        public final int m11005n() {
            return this.f8342c;
        }

        public String toString() {
            return "Insert(loadType=" + this.f8340a + ", pages=" + this.f8341b + ", placeholdersBefore=" + this.f8342c + ", placeholdersAfter=" + this.f8343d + ", combinedLoadStates=" + this.f8344e + ")";
        }

        public Insert(LoadType loadType, List list, int i11, int i12, C2349d c2349d) {
            super(null);
            this.f8340a = loadType;
            this.f8341b = list;
            this.f8342c = i11;
            this.f8343d = i12;
            this.f8344e = c2349d;
            boolean z11 = true;
            if (!(loadType == LoadType.APPEND || i11 >= 0)) {
                throw new IllegalArgumentException(("Prepend insert defining placeholdersBefore must be > 0, but was " + i11).toString());
            }
            if (!(loadType == LoadType.PREPEND || i12 >= 0)) {
                throw new IllegalArgumentException(("Append insert defining placeholdersAfter must be > 0, but was " + i12).toString());
            }
            if (loadType == LoadType.REFRESH && list.isEmpty()) {
                z11 = false;
            }
            if (!z11) {
                throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.");
            }
        }
    }

    /* renamed from: androidx.paging.PageEvent$a */
    public static final class C2295a extends PageEvent {

        /* renamed from: a */
        public final LoadType f8345a;

        /* renamed from: b */
        public final int f8346b;

        /* renamed from: c */
        public final int f8347c;

        /* renamed from: d */
        public final int f8348d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2295a(LoadType loadType, int i11, int i12, int i13) {
            super(null);
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            this.f8345a = loadType;
            this.f8346b = i11;
            this.f8347c = i12;
            this.f8348d = i13;
            if (!(loadType != LoadType.REFRESH)) {
                throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
            }
            if (!(m11013j() > 0)) {
                throw new IllegalArgumentException(("Drop count must be > 0, but was " + m11013j()).toString());
            }
            if (i13 >= 0) {
                return;
            }
            throw new IllegalArgumentException(("Invalid placeholdersRemaining " + i13).toString());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2295a)) {
                return false;
            }
            C2295a c2295a = (C2295a) obj;
            return Intrinsics.areEqual(this.f8345a, c2295a.f8345a) && this.f8346b == c2295a.f8346b && this.f8347c == c2295a.f8347c && this.f8348d == c2295a.f8348d;
        }

        /* renamed from: g */
        public final LoadType m11010g() {
            return this.f8345a;
        }

        /* renamed from: h */
        public final int m11011h() {
            return this.f8347c;
        }

        public int hashCode() {
            LoadType loadType = this.f8345a;
            return ((((((loadType != null ? loadType.hashCode() : 0) * 31) + this.f8346b) * 31) + this.f8347c) * 31) + this.f8348d;
        }

        /* renamed from: i */
        public final int m11012i() {
            return this.f8346b;
        }

        /* renamed from: j */
        public final int m11013j() {
            return (this.f8347c - this.f8346b) + 1;
        }

        /* renamed from: k */
        public final int m11014k() {
            return this.f8348d;
        }

        public String toString() {
            return "Drop(loadType=" + this.f8345a + ", minPageOffset=" + this.f8346b + ", maxPageOffset=" + this.f8347c + ", placeholdersRemaining=" + this.f8348d + ")";
        }
    }

    /* renamed from: androidx.paging.PageEvent$b */
    public static final class C2296b extends PageEvent {

        /* renamed from: d */
        public static final a f8349d = new a(null);

        /* renamed from: a */
        public final LoadType f8350a;

        /* renamed from: b */
        public final boolean f8351b;

        /* renamed from: c */
        public final AbstractC2397p f8352c;

        /* renamed from: androidx.paging.PageEvent$b$a */
        public static final class a {
            public a() {
            }

            /* renamed from: a */
            public final boolean m11018a(AbstractC2397p loadState, boolean z11) {
                Intrinsics.checkNotNullParameter(loadState, "loadState");
                return (loadState instanceof AbstractC2397p.b) || (loadState instanceof AbstractC2397p.a) || z11;
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2296b(LoadType loadType, boolean z11, AbstractC2397p loadState) {
            super(null);
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            Intrinsics.checkNotNullParameter(loadState, "loadState");
            this.f8350a = loadType;
            this.f8351b = z11;
            this.f8352c = loadState;
            if (!((loadType == LoadType.REFRESH && !z11 && (loadState instanceof AbstractC2397p.c) && loadState.m11306a()) ? false : true)) {
                throw new IllegalArgumentException("LoadStateUpdate for local REFRESH may not set endOfPaginationReached = true");
            }
            if (!f8349d.m11018a(loadState, z11)) {
                throw new IllegalArgumentException("LoadStateUpdates cannot be used to dispatch NotLoading unless it is from remote mediator and remote mediator reached end of pagination.");
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2296b)) {
                return false;
            }
            C2296b c2296b = (C2296b) obj;
            return Intrinsics.areEqual(this.f8350a, c2296b.f8350a) && this.f8351b == c2296b.f8351b && Intrinsics.areEqual(this.f8352c, c2296b.f8352c);
        }

        /* renamed from: g */
        public final boolean m11015g() {
            return this.f8351b;
        }

        /* renamed from: h */
        public final AbstractC2397p m11016h() {
            return this.f8352c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            LoadType loadType = this.f8350a;
            int iHashCode = (loadType != null ? loadType.hashCode() : 0) * 31;
            boolean z11 = this.f8351b;
            int i11 = z11;
            if (z11 != 0) {
                i11 = 1;
            }
            int i12 = (iHashCode + i11) * 31;
            AbstractC2397p abstractC2397p = this.f8352c;
            return i12 + (abstractC2397p != null ? abstractC2397p.hashCode() : 0);
        }

        /* renamed from: i */
        public final LoadType m11017i() {
            return this.f8350a;
        }

        public String toString() {
            return "LoadStateUpdate(loadType=" + this.f8350a + ", fromMediator=" + this.f8351b + ", loadState=" + this.f8352c + ")";
        }
    }

    public PageEvent() {
    }

    /* renamed from: b */
    public static /* synthetic */ Object m10992b(PageEvent pageEvent, Function2 function2, Continuation continuation) {
        return pageEvent;
    }

    /* renamed from: d */
    public static /* synthetic */ Object m10993d(PageEvent pageEvent, Function2 function2, Continuation continuation) {
        if (pageEvent != null) {
            return pageEvent;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.paging.PageEvent<R>");
    }

    /* renamed from: f */
    public static /* synthetic */ Object m10994f(PageEvent pageEvent, Function2 function2, Continuation continuation) {
        if (pageEvent != null) {
            return pageEvent;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.paging.PageEvent<R>");
    }

    /* renamed from: a */
    public Object mo10995a(Function2 function2, Continuation continuation) {
        return m10992b(this, function2, continuation);
    }

    /* renamed from: c */
    public Object mo10996c(Function2 function2, Continuation continuation) {
        return m10993d(this, function2, continuation);
    }

    /* renamed from: e */
    public Object mo10997e(Function2 function2, Continuation continuation) {
        return m10994f(this, function2, continuation);
    }

    public /* synthetic */ PageEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
