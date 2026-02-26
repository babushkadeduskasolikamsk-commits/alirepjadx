package p215fc;

import cc.AbstractC3648a;
import cc.AbstractC3652e;
import com.alibaba.snsauth.user.yandex.bean.YandexUserInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.InterfaceC19693e;
import p215fc.C14466c;
import p429nb.C19416b;
import p429nb.C19417c;
import p429nb.InterfaceC19415a;
import p513qb.InterfaceC20439a;

/* renamed from: fc.c */
/* loaded from: classes4.dex */
public final class C14466c {

    /* renamed from: a */
    public static final C14466c f42811a = new C14466c();

    /* renamed from: fc.c$a */
    public static final class a implements InterfaceC19415a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19415a f42812a;

        public a(InterfaceC19415a interfaceC19415a) {
            this.f42812a = interfaceC19415a;
        }

        /* renamed from: e */
        public static final void m50928e(InterfaceC19415a interfaceC19415a, InterfaceC19693e interfaceC19693e, IOException iOException) {
            interfaceC19415a.mo15110a(interfaceC19693e, iOException);
        }

        /* renamed from: g */
        public static final void m50929g(InterfaceC19415a interfaceC19415a, InterfaceC19693e interfaceC19693e, YandexUserInfo yandexUserInfo) {
            interfaceC19415a.mo15111b(interfaceC19693e, yandexUserInfo);
        }

        @Override // p429nb.InterfaceC19415a
        /* renamed from: a */
        public void mo15110a(InterfaceC19693e call, IOException exception) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(exception, "exception");
            final InterfaceC19415a interfaceC19415a = this.f42812a;
            if (interfaceC19415a != null) {
                AbstractC3652e.m15842c(new InterfaceC20439a() { // from class: fc.a
                    @Override // p513qb.InterfaceC20439a
                    /* renamed from: a */
                    public final void mo15108a(Object obj, Object obj2) {
                        C14466c.a.m50928e(interfaceC19415a, (InterfaceC19693e) obj, (IOException) obj2);
                    }
                }, call, exception);
            }
        }

        @Override // p429nb.InterfaceC19415a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo15111b(InterfaceC19693e interfaceC19693e, YandexUserInfo yandexUserInfo) {
            final InterfaceC19415a interfaceC19415a = this.f42812a;
            if (interfaceC19415a != null) {
                AbstractC3652e.m15842c(new InterfaceC20439a() { // from class: fc.b
                    @Override // p513qb.InterfaceC20439a
                    /* renamed from: a */
                    public final void mo15108a(Object obj, Object obj2) {
                        C14466c.a.m50929g(interfaceC19415a, (InterfaceC19693e) obj, (YandexUserInfo) obj2);
                    }
                }, interfaceC19693e, yandexUserInfo);
            }
        }
    }

    /* renamed from: a */
    public final void m50925a(String token, InterfaceC19415a interfaceC19415a) {
        Intrinsics.checkNotNullParameter(token, "token");
        new C19416b().m62233c(AbstractC3648a.m15838a("https://login.yandex.ru/info", new String[]{"oauth_token"}, new String[]{token}), new C19417c(YandexUserInfo.class, new a(interfaceC19415a)));
    }
}
