package android.taobao.windvane.extra.p020uc;

import com.p125uc.webview.export.internal.interfaces.INetworkDecider;

/* renamed from: android.taobao.windvane.extra.uc.b */
/* loaded from: classes3.dex */
public class C0341b implements INetworkDecider {
    @Override // com.p125uc.webview.export.internal.interfaces.INetworkDecider
    public int chooseNetwork(String str) {
        return (str.startsWith("ws://") || str.startsWith("wss://") || !WVUCWebView.getUseTaobaoNetwork()) ? 0 : 2;
    }
}
