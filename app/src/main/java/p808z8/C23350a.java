package p808z8;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import p326j9.AbstractC17461k;
import p326j9.C17475y;
import p773y8.C23156d;
import p808z8.C23353d;

/* renamed from: z8.a */
/* loaded from: classes4.dex */
public class C23350a implements C23353d.a {

    /* renamed from: z8.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f69520a;

        /* renamed from: b */
        public final /* synthetic */ boolean f69521b;

        public a(Context context, boolean z11) {
            this.f69520a = context;
            this.f69521b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.f69520a;
            if (context == null) {
                return;
            }
            try {
                File fileStreamPath = context.getFileStreamPath("3c9b584e65e6c983");
                if (fileStreamPath.exists()) {
                    if (this.f69521b) {
                        return;
                    }
                    fileStreamPath.delete();
                } else if (this.f69521b) {
                    fileStreamPath.createNewFile();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public C23350a() {
        m73897c(C23353d.m73898h().m73902g("audid"));
    }

    @Override // p808z8.C23353d.a
    /* renamed from: a */
    public void mo49524a(String str, String str2) {
        m73897c(str2);
    }

    /* renamed from: b */
    public final void m73896b(Context context, boolean z11) {
        C17475y.m57107c().m57110f(new a(context, z11));
    }

    /* renamed from: c */
    public final void m73897c(String str) {
        AbstractC17461k.m57049f("AudidConfigListener", "parseConfig value", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("0".equalsIgnoreCase(str)) {
            m73896b(C23156d.m73331o().m73373k(), true);
        } else {
            m73896b(C23156d.m73331o().m73373k(), false);
        }
    }
}
