package com.google.android.gms.measurement.internal;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import com.google.android.gms.internal.measurement.C9556u6;
import d00.AbstractC13910m;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* renamed from: com.google.android.gms.measurement.internal.z5 */
/* loaded from: classes.dex */
public final class C10766z5 extends AbstractC10647rd {
    public C10766z5(C10472ge c10472ge) {
        super(c10472ge);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10647rd
    /* renamed from: l */
    public final boolean mo36860l() {
        return false;
    }

    /* renamed from: m */
    public final boolean m37698m() {
        m37471j();
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f31753a.mo36890d().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* renamed from: n */
    public final void m37699n(String str, C10663sd c10663sd, C9556u6 c9556u6, InterfaceC10719w5 interfaceC10719w5) {
        C10766z5 c10766z5;
        String str2;
        mo36698h();
        m37471j();
        try {
            URL url = new URI(c10663sd.m37560a()).toURL();
            this.f31991b.m36993K0();
            byte[] bArrM35036b = c9556u6.m35036b();
            c10766z5 = this;
            str2 = str;
            try {
                this.f31753a.mo36888b().m36708w(new RunnableC10751y5(c10766z5, str2, url, bArrM35036b, c10663sd.m37561b(), interfaceC10719w5));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                c10766z5.f31753a.mo36887a().m37580o().m37558c("Failed to parse URL. Not uploading MeasurementBatch. appId", C10687u5.m37575x(str2), c10663sd.m37560a());
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            c10766z5 = this;
            str2 = str;
        }
    }

    /* renamed from: o */
    public final void m37700o(C10384b6 c10384b6, Map map, InterfaceC10719w5 interfaceC10719w5) {
        C10766z5 c10766z5;
        mo36698h();
        m37471j();
        AbstractC13910m.m49335l(c10384b6);
        AbstractC13910m.m49335l(interfaceC10719w5);
        C10679td c10679tdM36979C0 = this.f31991b.m36979C0();
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) AbstractC10734x4.f32387f.m37656b(null)).encodedAuthority((String) AbstractC10734x4.f32390g.m37656b(null)).path("config/app/".concat(String.valueOf(c10384b6.m36817r0()))).appendQueryParameter("platform", ConstantDeviceInfo.APP_PLATFORM);
        c10679tdM36979C0.f31753a.m36904w().m37135A();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(130000L)).appendQueryParameter("runtime_version", "0");
        String string = builder.build().toString();
        try {
            URL url = new URI(string).toURL();
            c10766z5 = this;
            try {
                this.f31753a.mo36888b().m36708w(new RunnableC10751y5(c10766z5, c10384b6.m36811o0(), url, null, map, interfaceC10719w5));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                c10766z5.f31753a.mo36887a().m37580o().m37558c("Failed to parse config URL. Not fetching. appId", C10687u5.m37575x(c10384b6.m36811o0()), string);
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            c10766z5 = this;
        }
    }
}
