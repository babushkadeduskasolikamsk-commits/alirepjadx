package p423n4;

import androidx.webkit.InterfaceC2876b;
import androidx.webkit.WebViewCompat;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebViewStartUpCallbackBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewStartUpResultBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;
import p315j$.util.Objects;

/* renamed from: n4.k */
/* loaded from: classes3.dex */
public class C19385k implements WebViewStartUpCallbackBoundaryInterface {

    /* renamed from: a */
    public final WebViewCompat.InterfaceC2874c f56865a;

    /* renamed from: n4.k$a */
    public class a implements InterfaceC2876b {

        /* renamed from: a */
        public final List f56866a;

        /* renamed from: b */
        public final /* synthetic */ WebViewStartUpResultBoundaryInterface f56867b;

        public a(WebViewStartUpResultBoundaryInterface webViewStartUpResultBoundaryInterface) {
            this.f56867b = webViewStartUpResultBoundaryInterface;
            this.f56866a = m62122a(webViewStartUpResultBoundaryInterface.getBlockingStartUpLocations());
        }

        /* renamed from: a */
        public final List m62122a(List list) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new b((Throwable) it.next()));
            }
            return arrayList;
        }
    }

    /* renamed from: n4.k$b */
    public static class b {

        /* renamed from: a */
        public final Throwable f56869a;

        public b(Throwable th2) {
            this.f56869a = th2;
        }
    }

    public C19385k(WebViewCompat.InterfaceC2874c interfaceC2874c) {
        this.f56865a = interfaceC2874c;
    }

    /* renamed from: a */
    public final InterfaceC2876b m62121a(WebViewStartUpResultBoundaryInterface webViewStartUpResultBoundaryInterface) {
        return new a(webViewStartUpResultBoundaryInterface);
    }

    @Override // org.chromium.support_lib_boundary.WebViewStartUpCallbackBoundaryInterface
    public void onSuccess(InvocationHandler invocationHandler) {
        WebViewStartUpResultBoundaryInterface webViewStartUpResultBoundaryInterface = (WebViewStartUpResultBoundaryInterface) BoundaryInterfaceReflectionUtil.castToSuppLibClass(WebViewStartUpResultBoundaryInterface.class, invocationHandler);
        Objects.requireNonNull(webViewStartUpResultBoundaryInterface);
        this.f56865a.mo13566a(m62121a(webViewStartUpResultBoundaryInterface));
    }
}
