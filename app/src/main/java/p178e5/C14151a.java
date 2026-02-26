package p178e5;

import anet.channel.entity.ConnType;
import anet.channel.strategy.InterfaceC3046b;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;

/* renamed from: e5.a */
/* loaded from: classes.dex */
public class C14151a {

    /* renamed from: a */
    public final InterfaceC3046b f41835a;

    /* renamed from: b */
    public String f41836b;

    /* renamed from: c */
    public String f41837c;

    /* renamed from: d */
    public int f41838d = 0;

    /* renamed from: e */
    public int f41839e = 0;

    public C14151a(String str, String str2, InterfaceC3046b interfaceC3046b) {
        this.f41835a = interfaceC3046b;
        this.f41836b = str;
        this.f41837c = str2;
    }

    /* renamed from: a */
    public ConnType m50078a() {
        InterfaceC3046b interfaceC3046b = this.f41835a;
        return interfaceC3046b != null ? ConnType.m14197l(interfaceC3046b.getProtocol()) : ConnType.f10980d;
    }

    /* renamed from: b */
    public int m50079b() {
        InterfaceC3046b interfaceC3046b = this.f41835a;
        return (interfaceC3046b == null || interfaceC3046b.getConnectionTimeout() == 0) ? SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL : this.f41835a.getConnectionTimeout();
    }

    /* renamed from: c */
    public int m50080c() {
        InterfaceC3046b interfaceC3046b = this.f41835a;
        if (interfaceC3046b != null) {
            return interfaceC3046b.getHeartbeat();
        }
        return 45000;
    }

    /* renamed from: d */
    public String m50081d() {
        return this.f41836b;
    }

    /* renamed from: e */
    public String m50082e() {
        InterfaceC3046b interfaceC3046b = this.f41835a;
        if (interfaceC3046b != null) {
            return interfaceC3046b.getIp();
        }
        return null;
    }

    /* renamed from: f */
    public int m50083f() {
        InterfaceC3046b interfaceC3046b = this.f41835a;
        if (interfaceC3046b != null) {
            return interfaceC3046b.getPort();
        }
        return 0;
    }

    /* renamed from: g */
    public int m50084g() {
        InterfaceC3046b interfaceC3046b = this.f41835a;
        return (interfaceC3046b == null || interfaceC3046b.getReadTimeout() == 0) ? SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL : this.f41835a.getReadTimeout();
    }

    /* renamed from: h */
    public String m50085h() {
        return this.f41837c;
    }

    public String toString() {
        return "ConnInfo [ip=" + m50082e() + ",port=" + m50083f() + ",type=" + m50078a() + ",hb" + m50080c() + "]";
    }
}
