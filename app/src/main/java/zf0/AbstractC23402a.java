package zf0;

import android.content.Context;
import android.os.Handler;
import android.widget.BaseAdapter;
import java.text.DateFormat;
import ru.mail.libverify.api.VerificationApi;

/* renamed from: zf0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC23402a extends BaseAdapter {

    /* renamed from: e */
    public static DateFormat f69729e;

    /* renamed from: b */
    public final Context f69731b;

    /* renamed from: c */
    public final VerificationApi f69732c;

    /* renamed from: d */
    public boolean f69733d = false;

    /* renamed from: a */
    public final Handler f69730a = new Handler();

    public AbstractC23402a(Context context, VerificationApi verificationApi) {
        this.f69731b = context;
        this.f69732c = verificationApi;
    }

    /* renamed from: a */
    public abstract void mo74071a();

    /* renamed from: c */
    public abstract void mo74073c();

    /* renamed from: d */
    public final DateFormat m74074d() {
        if (f69729e == null) {
            f69729e = android.text.format.DateFormat.getTimeFormat(this.f69731b);
        }
        return f69729e;
    }

    /* renamed from: e */
    public final void m74075e() {
        this.f69733d = false;
    }

    /* renamed from: f */
    public final void m74076f() {
        this.f69733d = false;
    }

    /* renamed from: g */
    public final void m74077g() {
        if (this.f69733d) {
            return;
        }
        this.f69733d = true;
        mo74078h();
    }

    /* renamed from: h */
    public abstract void mo74078h();

    /* renamed from: b */
    public void mo74072b(int i11) {
    }
}
