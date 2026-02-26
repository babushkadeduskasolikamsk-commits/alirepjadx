package ab0;

import java.util.Map;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ResponseSource;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.util.C19231e;
import yb0.C23175a;
import yb0.C23177c;

/* renamed from: ab0.a */
/* loaded from: classes3.dex */
public class C0172a {

    /* renamed from: a */
    public Mtop f429a;

    /* renamed from: b */
    public MtopRequest f430b;

    /* renamed from: c */
    public MtopResponse f431c;

    /* renamed from: d */
    public MtopNetworkProp f432d = new MtopNetworkProp();

    /* renamed from: e */
    public InterfaceC19218b f433e;

    /* renamed from: f */
    public ApiID f434f;

    /* renamed from: g */
    public C19231e f435g;

    /* renamed from: h */
    public String f436h;

    /* renamed from: i */
    public Map f437i;

    /* renamed from: j */
    public ResponseSource f438j;

    /* renamed from: k */
    public C23175a f439k;

    /* renamed from: l */
    public String f440l;

    /* renamed from: m */
    public Map f441m;

    /* renamed from: n */
    public C23177c f442n;

    /* renamed from: o */
    public MtopBuilder f443o;

    /* renamed from: p */
    public int f444p;

    /* renamed from: a */
    public String m595a() {
        if (this.f439k == null) {
            return "";
        }
        return ", headerFields=" + this.f439k.f68791c;
    }
}
