package android.taobao.windvane.extra.p020uc;

import com.p125uc.webview.export.internal.interfaces.INetLogger;
import p235g0.AbstractC14671l;

/* renamed from: android.taobao.windvane.extra.uc.f */
/* loaded from: classes3.dex */
public class C0345f implements INetLogger {

    /* renamed from: a */
    public boolean f902a = true;

    /* renamed from: b */
    public int f903b = 0;

    @Override // com.p125uc.webview.export.internal.interfaces.INetLogger
    /* renamed from: d */
    public void mo1041d(String str, String str2) {
        if ("cancel_log".equals(str)) {
            AbstractC14671l.m51722d("alinetwork", "cancel reason:" + str2);
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetLogger
    /* renamed from: e */
    public void mo1042e(String str, String str2) {
        if ("cancel_log".equals(str)) {
            AbstractC14671l.m51722d("alinetwork", "cancel reason:" + str2);
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetLogger
    public boolean getEnable() {
        return this.f902a;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetLogger
    public int getLogLevel() {
        return this.f903b;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetLogger
    /* renamed from: i */
    public void mo1043i(String str, String str2) {
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetLogger
    public void setEnable(boolean z11) {
        this.f902a = z11;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetLogger
    public void setLogLevel(int i11) {
        this.f903b = i11;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetLogger
    /* renamed from: w */
    public void mo1044w(String str, String str2) {
    }
}
