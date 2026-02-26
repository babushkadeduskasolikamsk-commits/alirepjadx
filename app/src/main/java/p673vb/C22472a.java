package p673vb;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.fastjson.JSON;
import java.io.IOException;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;

/* renamed from: vb.a */
/* loaded from: classes4.dex */
public class C22472a implements InterfaceC19694f {

    /* renamed from: a */
    public final String f66785a = "ecode";

    /* renamed from: b */
    public final int f66786b = 0;

    /* renamed from: c */
    public final String f66787c = "emsg";

    /* renamed from: d */
    public final String f66788d = "";

    /* renamed from: e */
    public Handler f66789e = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    public InterfaceC22477f f66790f;

    /* renamed from: g */
    public Class f66791g;

    /* renamed from: vb.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ IOException f66792a;

        public a(IOException iOException) {
            this.f66792a = iOException;
        }

        @Override // java.lang.Runnable
        public void run() {
            C22472a.this.f66790f.mo69014a(new C22475d(-1, this.f66792a.toString()));
        }
    }

    /* renamed from: vb.a$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f66794a;

        public b(String str) {
            this.f66794a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C22472a.this.m71749e(this.f66794a);
        }
    }

    public C22472a(C22473b c22473b) {
        this.f66790f = c22473b.f66796a;
        this.f66791g = c22473b.f66797b;
    }

    @Override // okhttp3.InterfaceC19694f
    /* renamed from: a */
    public void mo15947a(InterfaceC19693e interfaceC19693e, IOException iOException) {
        this.f66789e.post(new a(iOException));
    }

    @Override // okhttp3.InterfaceC19694f
    /* renamed from: b */
    public void mo15948b(InterfaceC19693e interfaceC19693e, C19687a0 c19687a0) {
        this.f66789e.post(new b(c19687a0.m62859a().m62895k()));
    }

    /* renamed from: e */
    public final void m71749e(Object obj) {
        if (obj == null || obj.toString().trim().equals("")) {
            this.f66790f.mo69014a(new C22475d(-1, ""));
            return;
        }
        try {
            String string = obj.toString();
            if (string.contains("OAuthAccessTokenException")) {
                this.f66790f.mo69014a(new C22475d(-107, "OAuthAccessTokenException"));
                return;
            }
            Class cls = this.f66791g;
            if (cls == null) {
                this.f66790f.onSuccess(string);
                return;
            }
            Object object = JSON.parseObject(string, (Class<Object>) cls);
            if (object != null) {
                this.f66790f.onSuccess(object);
            } else {
                this.f66790f.mo69014a(new C22475d(-2, ""));
            }
        } catch (Exception e11) {
            this.f66790f.mo69014a(new C22475d(-3, e11.getMessage()));
            e11.printStackTrace();
        }
    }
}
