package p423n4;

import androidx.webkit.C2875a;
import androidx.webkit.WebViewCompat;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* renamed from: n4.j */
/* loaded from: classes3.dex */
public class C19384j implements InterfaceC19383i {

    /* renamed from: a */
    public final WebViewProviderFactoryBoundaryInterface f56864a;

    public C19384j(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f56864a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // p423n4.InterfaceC19383i
    /* renamed from: a */
    public void mo62111a(C2875a c2875a, WebViewCompat.InterfaceC2874c interfaceC2874c) {
        this.f56864a.startUpWebView(BoundaryInterfaceReflectionUtil.createInvocationHandlerFor(new C19386l(c2875a)), BoundaryInterfaceReflectionUtil.createInvocationHandlerFor(new C19385k(interfaceC2874c)));
    }

    @Override // p423n4.InterfaceC19383i
    /* renamed from: b */
    public String[] mo62112b() {
        return this.f56864a.getSupportedFeatures();
    }

    @Override // p423n4.InterfaceC19383i
    public DropDataContentProviderBoundaryInterface getDropDataProvider() {
        return (DropDataContentProviderBoundaryInterface) BoundaryInterfaceReflectionUtil.castToSuppLibClass(DropDataContentProviderBoundaryInterface.class, this.f56864a.getDropDataProvider());
    }

    @Override // p423n4.InterfaceC19383i
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) BoundaryInterfaceReflectionUtil.castToSuppLibClass(StaticsBoundaryInterface.class, this.f56864a.getStatics());
    }
}
