package kh;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: kh.b */
/* loaded from: classes.dex */
public interface InterfaceC17769b {

    /* renamed from: a */
    public static final a f52761a = a.f52762b;

    /* renamed from: kh.b$a */
    public static final class a implements InterfaceC17769b {

        /* renamed from: b */
        public static final /* synthetic */ a f52762b = new a();

        @Override // kh.InterfaceC17769b
        /* renamed from: a */
        public boolean mo57896a(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return StringsKt.endsWith$default(url, "aer-jsonapi/v1/media-kit-api/fullscreenBanner", false, 2, (Object) null);
        }
    }

    /* renamed from: a */
    boolean mo57896a(String str);
}
