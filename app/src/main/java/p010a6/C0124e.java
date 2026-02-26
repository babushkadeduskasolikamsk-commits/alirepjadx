package p010a6;

import android.text.TextUtils;
import anet.channel.request.BodyEntry;
import anetwork.channel.entity.BodyHandlerEntry;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p616t5.InterfaceC21756b;
import p616t5.InterfaceC21766l;

/* renamed from: a6.e */
/* loaded from: classes3.dex */
public class C0124e implements InterfaceC21766l {

    /* renamed from: a */
    public String f263a;

    /* renamed from: c */
    public List f265c;

    /* renamed from: e */
    public List f267e;

    /* renamed from: i */
    public int f271i;

    /* renamed from: j */
    public int f272j;

    /* renamed from: k */
    public String f273k;

    /* renamed from: l */
    public String f274l;

    /* renamed from: m */
    public Map f275m;

    /* renamed from: b */
    public boolean f264b = true;

    /* renamed from: d */
    public String f266d = "GET";

    /* renamed from: f */
    public int f268f = 2;

    /* renamed from: g */
    public String f269g = OConstant.UTF_8;

    /* renamed from: h */
    public BodyEntry f270h = null;

    public C0124e(String str) {
        this.f263a = str;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: a */
    public int mo421a() {
        return this.f271i;
    }

    @Override // p616t5.InterfaceC21766l
    public void addHeader(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        if (this.f265c == null) {
            this.f265c = new ArrayList();
        }
        this.f265c.add(new C0120a(str, str2));
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: b */
    public void mo422b(InterfaceC21756b interfaceC21756b) {
        this.f270h = new BodyHandlerEntry(interfaceC21756b);
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: c */
    public void mo423c(int i11) {
        this.f271i = i11;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: d */
    public void mo424d(String str) {
        this.f274l = str;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: e */
    public void mo425e(String str) {
        this.f269g = str;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: f */
    public void mo426f(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f275m == null) {
            this.f275m = new HashMap();
        }
        this.f275m.put(str, str2);
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: g */
    public void mo427g(boolean z11) {
        mo426f("EnableCookie", z11 ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
    }

    @Override // p616t5.InterfaceC21766l
    public String getBizId() {
        return this.f273k;
    }

    @Override // p616t5.InterfaceC21766l
    public List getHeaders() {
        return this.f265c;
    }

    @Override // p616t5.InterfaceC21766l
    public String getMethod() {
        return this.f266d;
    }

    @Override // p616t5.InterfaceC21766l
    public List getParams() {
        return this.f267e;
    }

    @Override // p616t5.InterfaceC21766l
    public int getReadTimeout() {
        return this.f272j;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: h */
    public boolean mo428h() {
        return this.f264b;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: i */
    public void mo429i(boolean z11) {
        this.f264b = z11;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: j */
    public int mo430j() {
        return this.f268f;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: k */
    public void mo431k(List list) {
        this.f267e = list;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: l */
    public String mo432l() {
        return this.f263a;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: m */
    public Map mo433m() {
        return this.f275m;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: n */
    public void mo434n(String str) {
        this.f273k = str;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: o */
    public void mo435o(BodyEntry bodyEntry) {
        this.f270h = bodyEntry;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: p */
    public void mo436p(int i11) {
        this.f273k = String.valueOf(i11);
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: q */
    public String mo437q() {
        return this.f269g;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: r */
    public void mo438r(int i11) {
        this.f272j = i11;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: s */
    public BodyEntry mo439s() {
        return this.f270h;
    }

    @Override // p616t5.InterfaceC21766l
    public void setMethod(String str) {
        this.f266d = str;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: t */
    public String mo440t() {
        return this.f274l;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: u */
    public String mo441u(String str) {
        Map map = this.f275m;
        if (map == null) {
            return null;
        }
        return (String) map.get(str);
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: v */
    public void mo442v(List list) {
        this.f265c = list;
    }

    @Override // p616t5.InterfaceC21766l
    /* renamed from: w */
    public void mo443w(int i11) {
        this.f268f = i11;
    }
}
