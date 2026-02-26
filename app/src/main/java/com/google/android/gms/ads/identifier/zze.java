package com.google.android.gms.ads.identifier;

import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import v00.AbstractC22322g;
import v00.AbstractC22325j;

/* loaded from: classes5.dex */
public final class zze {
    @WorkerThread
    public static final void zza(String str) {
        try {
            AbstractC22325j.m71210b(263);
            URL url = new URL(str);
            int i11 = AbstractC22322g.f66368a;
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            try {
                if (httpURLConnection.getResponseCode() >= 200) {
                }
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (IndexOutOfBoundsException e11) {
            e11.getMessage();
        } catch (IOException | RuntimeException e12) {
            e12.getMessage();
        } finally {
            AbstractC22325j.m71209a();
        }
    }
}
