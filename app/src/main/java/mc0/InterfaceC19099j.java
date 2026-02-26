package mc0;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode;
import okio.InterfaceC19785g;

/* renamed from: mc0.j */
/* loaded from: classes3.dex */
public interface InterfaceC19099j {

    /* renamed from: b */
    public static final a f55798b = new a(null);

    /* renamed from: a */
    public static final InterfaceC19099j f55797a = new a.C23791a();

    /* renamed from: mc0.j$a */
    public static final class a {

        /* renamed from: mc0.j$a$a, reason: collision with other inner class name */
        public static final class C23791a implements InterfaceC19099j {
            @Override // mc0.InterfaceC19099j
            /* renamed from: a */
            public void mo61421a(int i11, ErrorCode errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            }

            @Override // mc0.InterfaceC19099j
            /* renamed from: b */
            public boolean mo61422b(int i11, List requestHeaders) {
                Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
                return true;
            }

            @Override // mc0.InterfaceC19099j
            /* renamed from: c */
            public boolean mo61423c(int i11, List responseHeaders, boolean z11) {
                Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
                return true;
            }

            @Override // mc0.InterfaceC19099j
            /* renamed from: d */
            public boolean mo61424d(int i11, InterfaceC19785g source, int i12, boolean z11) {
                Intrinsics.checkNotNullParameter(source, "source");
                source.skip(i12);
                return true;
            }
        }

        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: a */
    void mo61421a(int i11, ErrorCode errorCode);

    /* renamed from: b */
    boolean mo61422b(int i11, List list);

    /* renamed from: c */
    boolean mo61423c(int i11, List list, boolean z11);

    /* renamed from: d */
    boolean mo61424d(int i11, InterfaceC19785g interfaceC19785g, int i12, boolean z11);
}
