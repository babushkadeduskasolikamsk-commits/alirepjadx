package th0;

import java.io.OutputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: th0.h */
/* loaded from: classes6.dex */
public interface InterfaceC21869h {

    /* renamed from: o0 */
    public static final a f64955o0 = a.f64956a;

    /* renamed from: th0.h$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f64956a = new a();

        /* renamed from: c */
        public static /* synthetic */ InterfaceC21869h m69894c(a aVar, String str, String str2, Charset charset, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                charset = Charsets.UTF_8;
            }
            return aVar.m69896b(str, str2, charset);
        }

        /* renamed from: a */
        public final InterfaceC21869h m69895a(String contentType, byte[] content) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(content, "content");
            return new C21862a(contentType, content);
        }

        /* renamed from: b */
        public final InterfaceC21869h m69896b(String contentType, String content, Charset charset) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(charset, "charset");
            byte[] bytes = content.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return new C21862a(contentType, bytes);
        }
    }

    long getContentLength();

    String getContentType();

    void writeTo(OutputStream outputStream);
}
