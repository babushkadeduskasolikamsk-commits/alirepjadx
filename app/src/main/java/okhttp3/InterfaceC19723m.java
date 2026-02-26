package okhttp3;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okhttp3.m */
/* loaded from: classes3.dex */
public interface InterfaceC19723m {

    /* renamed from: b */
    public static final a f58138b = new a(null);

    /* renamed from: a */
    public static final InterfaceC19723m f58137a = new a.C23799a();

    /* renamed from: okhttp3.m$a */
    public static final class a {

        /* renamed from: okhttp3.m$a$a, reason: collision with other inner class name */
        public static final class C23799a implements InterfaceC19723m {
            @Override // okhttp3.InterfaceC19723m
            /* renamed from: a */
            public List mo20240a(C19730t url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return CollectionsKt.emptyList();
            }

            @Override // okhttp3.InterfaceC19723m
            /* renamed from: b */
            public void mo20241b(C19730t url, List cookies) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(cookies, "cookies");
            }
        }

        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: a */
    List mo20240a(C19730t c19730t);

    /* renamed from: b */
    void mo20241b(C19730t c19730t, List list);
}
