package z40;

import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import java.util.regex.Pattern;
import org.apache.http.Header;
import org.apache.http.HttpMessage;
import org.apache.http.HttpResponse;
import w40.C22673a;
import x40.C22913g;

/* renamed from: z40.h */
/* loaded from: classes.dex */
public abstract class AbstractC23333h {

    /* renamed from: a */
    public static final Pattern f69455a = Pattern.compile("(^|.*\\s)datatransport/\\S+ android/($|\\s.*)");

    /* renamed from: a */
    public static Long m73852a(HttpMessage httpMessage) {
        try {
            Header firstHeader = httpMessage.getFirstHeader("content-length");
            if (firstHeader != null) {
                return Long.valueOf(Long.parseLong(firstHeader.getValue()));
            }
            return null;
        } catch (NumberFormatException unused) {
            C22673a.m72213e().m72214a("The content-length value is not a valid number");
            return null;
        }
    }

    /* renamed from: b */
    public static String m73853b(HttpResponse httpResponse) {
        String value;
        Header firstHeader = httpResponse.getFirstHeader(AerWebViewHeaders.HEADER_KEY_CONTENT_TYPE);
        if (firstHeader == null || (value = firstHeader.getValue()) == null) {
            return null;
        }
        return value;
    }

    /* renamed from: c */
    public static boolean m73854c(String str) {
        return str == null || !f69455a.matcher(str).matches();
    }

    /* renamed from: d */
    public static void m73855d(C22913g c22913g) {
        if (!c22913g.m72578f()) {
            c22913g.m72581l();
        }
        c22913g.m72575b();
    }
}
