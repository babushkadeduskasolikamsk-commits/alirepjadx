package p617t6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p669v6.AbstractC22411d;

/* renamed from: t6.a */
/* loaded from: classes3.dex */
public class C21772a implements InterfaceC21774c {

    /* renamed from: a */
    public final HttpURLConnection f64209a;

    public C21772a(HttpURLConnection httpURLConnection) {
        this.f64209a = httpURLConnection;
    }

    @Override // p617t6.InterfaceC21774c
    /* renamed from: B0 */
    public boolean mo69626B0() {
        try {
            return this.f64209a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public final String m69627a(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb2.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f64209a.disconnect();
    }

    @Override // p617t6.InterfaceC21774c
    /* renamed from: e0 */
    public String mo69628e0() {
        return this.f64209a.getContentType();
    }

    @Override // p617t6.InterfaceC21774c
    /* renamed from: m0 */
    public InputStream mo69629m0() {
        return this.f64209a.getInputStream();
    }

    @Override // p617t6.InterfaceC21774c
    /* renamed from: q1 */
    public String mo69630q1() {
        try {
            if (mo69626B0()) {
                return null;
            }
            return "Unable to fetch " + this.f64209a.getURL() + ". Failed with " + this.f64209a.getResponseCode() + "\n" + m69627a(this.f64209a);
        } catch (IOException e11) {
            AbstractC22411d.m71479d("get error failed ", e11);
            return e11.getMessage();
        }
    }
}
