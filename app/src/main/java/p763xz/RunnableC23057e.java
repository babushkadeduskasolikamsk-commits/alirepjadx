package p763xz;

import b00.C3206t;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.google.android.gms.common.api.AbstractC8912f;
import com.google.android.gms.common.api.AbstractC8913g;
import com.google.android.gms.common.api.Status;
import d00.AbstractC13910m;
import g00.C14674a;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* renamed from: xz.e */
/* loaded from: classes5.dex */
public final class RunnableC23057e implements Runnable {

    /* renamed from: c */
    public static final C14674a f68435c = new C14674a("RevokeAccessOperation", new String[0]);

    /* renamed from: a */
    public final String f68436a;

    /* renamed from: b */
    public final C3206t f68437b = new C3206t(null);

    public RunnableC23057e(String str) {
        this.f68436a = AbstractC13910m.m49329f(str);
    }

    /* renamed from: a */
    public static AbstractC8912f m73039a(String str) {
        if (str == null) {
            return AbstractC8913g.m34069a(new Status(4), null);
        }
        RunnableC23057e runnableC23057e = new RunnableC23057e(str);
        new Thread(runnableC23057e).start();
        return runnableC23057e.f68437b;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        Status status = Status.f28135h;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f68436a).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", MimeType.FORM);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f28133f;
            } else {
                f68435c.m51757b("Unable to revoke access!", new Object[0]);
            }
            f68435c.m51756a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e11) {
            f68435c.m51757b("IOException when revoking access: ".concat(String.valueOf(e11.toString())), new Object[0]);
        } catch (Exception e12) {
            f68435c.m51757b("Exception when revoking access: ".concat(String.valueOf(e12.toString())), new Object[0]);
        }
        this.f68437b.m34076i(status);
    }
}
