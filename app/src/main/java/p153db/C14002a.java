package p153db;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.dataobjects.TokenFailedInfo;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.aliexpress.service.utils.AbstractC8190i;
import kotlin.Pair;
import p015ab.C0170f;
import p184eb.C14210b;
import p214fb.InterfaceC14462a;

/* renamed from: db.a */
/* loaded from: classes4.dex */
public class C14002a {

    /* renamed from: a */
    public static volatile C14002a f41507a;

    /* renamed from: b */
    public static Handler f41508b = new Handler(Looper.getMainLooper());

    /* renamed from: db.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC14462a f41509a;

        /* renamed from: b */
        public final /* synthetic */ Exception f41510b;

        public a(InterfaceC14462a interfaceC14462a, Exception exc) {
            this.f41509a = interfaceC14462a;
            this.f41510b = exc;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC14462a interfaceC14462a = this.f41509a;
            if (interfaceC14462a != null) {
                Exception exc = this.f41510b;
                if (exc instanceof SkyNeedLoginException) {
                    interfaceC14462a.mo20202a(2, "refresh token need login", null, "", exc.getLocalizedMessage());
                } else {
                    interfaceC14462a.mo20202a(4, "other error", null, "", exc.getLocalizedMessage());
                }
            }
        }
    }

    /* renamed from: a */
    public static C14002a m49571a() {
        if (f41507a == null) {
            synchronized (C14002a.class) {
                try {
                    if (f41507a == null) {
                        f41507a = new C14002a();
                    }
                } finally {
                }
            }
        }
        return f41507a;
    }

    /* renamed from: b */
    public boolean m49572b(int i11, InterfaceC14462a interfaceC14462a) {
        boolean zBooleanValue;
        try {
            C0170f c0170fM557g = C0170f.m557g();
            LoginInfo loginInfoM567h = C0170f.m557g().m567h();
            if (loginInfoM567h == null) {
                return false;
            }
            Pair pairM50269d = C14210b.m50267b().m50269d(loginInfoM567h.refreshToken, String.valueOf(loginInfoM567h.memberSeq), i11, interfaceC14462a);
            zBooleanValue = ((Boolean) pairM50269d.getFirst()).booleanValue();
            try {
                TokenFailedInfo tokenFailedInfo = (TokenFailedInfo) pairM50269d.getSecond();
                if (zBooleanValue || tokenFailedInfo == null) {
                    return zBooleanValue;
                }
                c0170fM557g.m574p(tokenFailedInfo.getServerErrorCode(), tokenFailedInfo.getEagleAyeTraceId(), tokenFailedInfo.getDetailMessage());
                return zBooleanValue;
            } catch (Exception e11) {
                e = e11;
                f41508b.post(new a(interfaceC14462a, e));
                AbstractC8190i.m30866d("", e, new Object[0]);
                return zBooleanValue;
            }
        } catch (Exception e12) {
            e = e12;
            zBooleanValue = false;
        }
    }
}
