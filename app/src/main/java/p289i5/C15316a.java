package p289i5;

import anet.channel.util.ALog;
import com.taobao.tlog.adapter.AdapterForTLog;

/* renamed from: i5.a */
/* loaded from: classes3.dex */
public class C15316a implements ALog.InterfaceC3057a {
    @Override // anet.channel.util.ALog.InterfaceC3057a
    /* renamed from: a */
    public boolean mo14366a(int i11) {
        return i11 >= m53291b(AdapterForTLog.getLogLevel().charAt(0));
    }

    /* renamed from: b */
    public final int m53291b(char c11) {
        if (c11 == 'D') {
            return 1;
        }
        if (c11 == 'E') {
            return 4;
        }
        if (c11 == 'I') {
            return 2;
        }
        if (c11 != 'V') {
            return c11 != 'W' ? 5 : 3;
        }
        return 0;
    }

    @Override // anet.channel.util.ALog.InterfaceC3057a
    /* renamed from: c */
    public void mo14367c(String str, String str2, Throwable th2) {
        AdapterForTLog.logw(str, str2, th2);
    }

    @Override // anet.channel.util.ALog.InterfaceC3057a
    /* renamed from: d */
    public void mo14368d(String str, String str2) {
        AdapterForTLog.logd(str, str2);
    }

    @Override // anet.channel.util.ALog.InterfaceC3057a
    /* renamed from: e */
    public void mo14369e(String str, String str2) {
        AdapterForTLog.loge(str, str2);
    }

    @Override // anet.channel.util.ALog.InterfaceC3057a
    /* renamed from: i */
    public void mo14371i(String str, String str2) {
        AdapterForTLog.logi(str, str2);
    }

    @Override // anet.channel.util.ALog.InterfaceC3057a
    public boolean isValid() {
        return AdapterForTLog.isValid();
    }

    @Override // anet.channel.util.ALog.InterfaceC3057a
    /* renamed from: w */
    public void mo14372w(String str, String str2) {
        AdapterForTLog.logw(str, str2);
    }

    @Override // anet.channel.util.ALog.InterfaceC3057a
    /* renamed from: e */
    public void mo14370e(String str, String str2, Throwable th2) {
        AdapterForTLog.loge(str, str2);
    }
}
