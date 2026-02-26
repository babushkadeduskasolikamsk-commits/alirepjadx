package sb;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.ins.bean.InstagramUserInfo;
import com.alibaba.snsauth.user.ins.sdk.model.TokenInfo;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import java.util.TreeMap;
import p622tb.InterfaceC21833a;
import p642ub.C22197a;
import p673vb.AbstractC22474c;
import p673vb.AbstractC22476e;
import p673vb.C22472a;
import p673vb.C22473b;
import p673vb.C22475d;
import p673vb.InterfaceC22477f;

/* renamed from: sb.a */
/* loaded from: classes4.dex */
public abstract class AbstractC21502a {

    /* renamed from: sb.a$a */
    public class a implements InterfaceC22477f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC21833a f63761a;

        public a(InterfaceC21833a interfaceC21833a) {
            this.f63761a = interfaceC21833a;
        }

        @Override // p673vb.InterfaceC22477f
        /* renamed from: a */
        public void mo69014a(C22475d c22475d) {
            AbstractC21502a.m69013d(c22475d, this.f63761a);
        }

        @Override // p673vb.InterfaceC22477f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(TokenInfo tokenInfo) {
            if (tokenInfo != null) {
                this.f63761a.onResult(tokenInfo);
            }
        }
    }

    /* renamed from: sb.a$b */
    public class b implements InterfaceC22477f {

        /* renamed from: a */
        public final /* synthetic */ String f63762a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC21833a f63763b;

        public b(String str, InterfaceC21833a interfaceC21833a) {
            this.f63762a = str;
            this.f63763b = interfaceC21833a;
        }

        @Override // p673vb.InterfaceC22477f
        /* renamed from: a */
        public void mo69014a(C22475d c22475d) {
            AbstractC21502a.m69013d(c22475d, this.f63763b);
        }

        @Override // p673vb.InterfaceC22477f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            JSONObject object = JSON.parseObject(str);
            InstagramUserInfo instagramUserInfo = new InstagramUserInfo();
            instagramUserInfo.from = "instagram";
            instagramUserInfo.name = object.getString(IndieKitDefine.SG_KEY_INDIE_KIT_USERNAME);
            instagramUserInfo.userId = object.getString("ig_id");
            instagramUserInfo.f16258id = object.getString("id");
            instagramUserInfo.accountType = object.getString("account_type");
            instagramUserInfo.accessToken = this.f63762a;
            this.f63763b.onResult(instagramUserInfo);
        }
    }

    /* renamed from: b */
    public static void m69011b(String str, String str2, String str3, String str4, InterfaceC21833a interfaceC21833a) {
        TreeMap treeMap = new TreeMap();
        treeMap.put("client_id", str);
        treeMap.put("client_secret", str2);
        treeMap.put("redirect_uri", str3);
        treeMap.put("grant_type", "authorization_code");
        treeMap.put("code", str4);
        AbstractC22474c.m71750a(AbstractC22476e.m71754b("https://api.instagram.com/oauth/access_token", treeMap), new C22472a(new C22473b(new a(interfaceC21833a), TokenInfo.class)));
    }

    /* renamed from: c */
    public static void m69012c(String str, InterfaceC21833a interfaceC21833a) {
        AbstractC22474c.m71750a(AbstractC22476e.m71753a(AbstractC21503b.m69019c(str), null), new C22472a(new C22473b(new b(str, interfaceC21833a))));
    }

    /* renamed from: d */
    public static void m69013d(C22475d c22475d, InterfaceC21833a interfaceC21833a) {
        String strM71752b = c22475d.m71752b() != null ? c22475d.m71752b() : "";
        int iM71751a = c22475d.m71751a();
        if (iM71751a == -107) {
            interfaceC21833a.mo18855a(new C22197a(-107, strM71752b));
            return;
        }
        if (iM71751a == -3) {
            interfaceC21833a.mo18855a(new C22197a(-106, strM71752b));
        } else if (iM71751a == -2) {
            interfaceC21833a.mo18855a(new C22197a(-104, strM71752b));
        } else {
            if (iM71751a != -1) {
                return;
            }
            interfaceC21833a.mo18855a(new C22197a(-105, strM71752b));
        }
    }
}
