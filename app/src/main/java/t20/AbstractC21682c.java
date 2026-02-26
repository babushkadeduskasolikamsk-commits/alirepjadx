package t20;

import android.app.PendingIntent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* renamed from: t20.c */
/* loaded from: classes5.dex */
public abstract class AbstractC21682c {
    /* renamed from: l */
    public static AbstractC21682c m69477l(Bundle bundle) {
        return new C21686e(bundle.getInt("session_id"), bundle.getInt("status"), bundle.getInt("error_code"), bundle.getLong("bytes_downloaded"), bundle.getLong("total_bytes_to_download"), bundle.getStringArrayList("module_names"), bundle.getStringArrayList("languages"), (PendingIntent) bundle.getParcelable("user_confirmation_intent"), bundle.getParcelableArrayList("split_file_intents"));
    }

    /* renamed from: a */
    public abstract long mo69478a();

    /* renamed from: b */
    public abstract int mo69479b();

    /* renamed from: c */
    public List m69480c() {
        return mo69486i() != null ? new ArrayList(mo69486i()) : new ArrayList();
    }

    /* renamed from: d */
    public List m69481d() {
        return mo69487j() != null ? new ArrayList(mo69487j()) : new ArrayList();
    }

    /* renamed from: e */
    public abstract PendingIntent mo69482e();

    /* renamed from: f */
    public abstract int mo69483f();

    /* renamed from: g */
    public abstract int mo69484g();

    /* renamed from: h */
    public abstract long mo69485h();

    /* renamed from: i */
    public abstract List mo69486i();

    /* renamed from: j */
    public abstract List mo69487j();

    /* renamed from: k */
    public abstract List mo69488k();
}
