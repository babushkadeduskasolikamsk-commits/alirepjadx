package p423n4;

import androidx.webkit.C2875a;
import androidx.webkit.WebViewCompat;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;

/* renamed from: n4.e */
/* loaded from: classes3.dex */
public class C19379e implements InterfaceC19383i {

    /* renamed from: a */
    public static final String[] f56785a = new String[0];

    @Override // p423n4.InterfaceC19383i
    /* renamed from: a */
    public void mo62111a(C2875a c2875a, WebViewCompat.InterfaceC2874c interfaceC2874c) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p423n4.InterfaceC19383i
    /* renamed from: b */
    public String[] mo62112b() {
        return f56785a;
    }

    @Override // p423n4.InterfaceC19383i
    public DropDataContentProviderBoundaryInterface getDropDataProvider() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p423n4.InterfaceC19383i
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }
}
