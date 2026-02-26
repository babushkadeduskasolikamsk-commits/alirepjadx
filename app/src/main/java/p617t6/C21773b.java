package p617t6;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* renamed from: t6.b */
/* loaded from: classes3.dex */
public class C21773b implements InterfaceC21776e {
    @Override // p617t6.InterfaceC21776e
    /* renamed from: a */
    public InterfaceC21774c mo69631a(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new C21772a(httpURLConnection);
    }
}
