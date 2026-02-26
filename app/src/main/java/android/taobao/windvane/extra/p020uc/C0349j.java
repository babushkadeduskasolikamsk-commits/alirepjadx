package android.taobao.windvane.extra.p020uc;

import android.taobao.windvane.embed.AbstractC0307a;
import android.taobao.windvane.embed.BaseEmbedView;
import android.taobao.windvane.embed.Empty;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.adjust.sdk.AdjustConfig;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.extension.EmbedViewConfig;
import com.p125uc.webview.export.extension.IEmbedView;
import com.p125uc.webview.export.extension.IEmbedViewContainer;
import com.p125uc.webview.export.extension.UCClient;
import java.util.Map;
import org.json.JSONException;
import p235g0.AbstractC14671l;
import p283i.AbstractC15232a;
import p317j0.InterfaceC17370c;
import p502q.C20314a;
import p502q.C20327n;

/* renamed from: android.taobao.windvane.extra.uc.j */
/* loaded from: classes3.dex */
public class C0349j extends UCClient {

    /* renamed from: a */
    public InterfaceC17370c f910a;

    /* renamed from: android.taobao.windvane.extra.uc.j$a */
    public class a implements ValueCallback {

        /* renamed from: a */
        public final /* synthetic */ WebView f911a;

        public a(WebView webView) {
            this.f911a = webView;
        }

        @Override // android.webkit.ValueCallback
        public void onReceiveValue(Object obj) {
            C0353n c0353n = ((WVUCWebView) this.f911a).webViewClient;
            String str = c0353n == null ? "unknow" : c0353n.crashCount != 0 ? "Recover_Success" : "R_Success";
            if (obj instanceof Integer) {
                int iIntValue = ((Integer) obj).intValue();
                if (C20327n.getWvMonitorInterface() != null) {
                    C20327n.getWvMonitorInterface().commitRenderType(this.f911a.getUrl(), str, iIntValue);
                }
                AbstractC14671l.m51727i(AdjustConfig.ENVIRONMENT_SANDBOX, "process mode: " + iIntValue);
            }
        }
    }

    public C0349j(InterfaceC17370c interfaceC17370c) {
        this.f910a = interfaceC17370c;
    }

    @Override // com.p125uc.webview.export.extension.UCClient
    public String getCachedFilePath(String str) {
        return AbstractC15232a.m53090a(str);
    }

    @Override // com.p125uc.webview.export.extension.UCClient
    public IEmbedView getEmbedView(EmbedViewConfig embedViewConfig, IEmbedViewContainer iEmbedViewContainer) throws JSONException {
        Map map = embedViewConfig.mObjectParam;
        if (map.containsKey("viewType")) {
            BaseEmbedView baseEmbedViewM995a = AbstractC0307a.m995a(map.containsKey("bridgeId") ? (String) map.get("bridgeId") : "", (String) map.get("viewType"), this.f910a, embedViewConfig);
            if (baseEmbedViewM995a != null) {
                iEmbedViewContainer.setOnParamChangedListener(baseEmbedViewM995a);
                iEmbedViewContainer.setOnStateChangedListener(baseEmbedViewM995a);
                iEmbedViewContainer.setOnVisibilityChangedListener(baseEmbedViewM995a);
                return baseEmbedViewM995a;
            }
            AbstractC14671l.m51722d("EmbedView", "failed to create embedView");
        } else {
            AbstractC14671l.m51722d("EmbedView", "viewType should not be lost");
        }
        Empty empty = new Empty();
        empty.init("", "empty", this.f910a, null);
        return empty;
    }

    @Override // com.p125uc.webview.export.extension.UCClient
    public void onWebViewEvent(WebView webView, int i11, Object obj) {
        if (i11 == 9) {
            try {
                Integer num = (Integer) obj;
                String url = webView.getUrl();
                if (!TextUtils.isEmpty(url)) {
                    C20314a.commitEmptyPage(url, "TYPEB_" + num.toString());
                } else if (webView instanceof WVUCWebView) {
                    String currentUrl = ((WVUCWebView) webView).getCurrentUrl();
                    if (!TextUtils.isEmpty(currentUrl)) {
                        C20314a.commitEmptyPage(currentUrl, "TYPEA_" + num.toString());
                    }
                }
            } catch (Throwable unused) {
            }
        } else if (i11 == 107) {
            AbstractC14671l.m51727i(AdjustConfig.ENVIRONMENT_SANDBOX, "onRenderProcessReady");
            if ((webView instanceof WVUCWebView) && webView.getUCExtension() != null) {
                webView.getUCExtension().getCoreStatus(1, new a(webView));
            }
        } else if (i11 == 108) {
            AbstractC14671l.m51727i(AdjustConfig.ENVIRONMENT_SANDBOX, "WEBVIEW_EVENT_TYPE_DESTORY_NON_ISOLATE_STATIC_WEBVIEW");
            if (webView instanceof WVUCWebView) {
                WVUCWebView.destroyStaticWebViewIfNeeded();
            }
        } else if (i11 == 109) {
            AbstractC14671l.m51727i(AdjustConfig.ENVIRONMENT_SANDBOX, "WEBVIEW_EVENT_TYPE_CREATE_ISOLATE_STATIC_WEBVIEW");
            if ((webView instanceof WVUCWebView) && webView.getContext() != null) {
                WVUCWebView.createStaticWebViewIfNeeded(webView.getContext());
            }
        }
        super.onWebViewEvent(webView, i11, obj);
    }
}
