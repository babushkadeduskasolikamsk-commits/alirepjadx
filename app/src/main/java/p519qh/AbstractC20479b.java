package p519qh;

import android.content.Context;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import java.io.IOException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19771z;
import okhttp3.C19769x;
import p815zg.InterfaceC23407a;
import rc0.C20743d;
import tc0.C21841b;

/* renamed from: qh.b */
/* loaded from: classes.dex */
public abstract class AbstractC20479b {

    /* renamed from: qh.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f60223a;

        static {
            int[] iArr = new int[Options.values().length];
            try {
                iArr[Options.NO_REDIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Options.UNIQUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Options.SKIP_AUTHORIZATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Options.SKIP_RETRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f60223a = iArr;
        }
    }

    /* renamed from: b */
    public static final C21841b.a m65474b(Context context, C21841b.a aVar, Set set) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC20480c.m65482b(context, ((Number) it.next()).intValue()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            aVar.m69802b((X509Certificate) it2.next());
        }
        return aVar;
    }

    /* renamed from: c */
    public static final C19769x.a m65475c(Context context_receiver_0, C19769x.a aVar, Set certificatesIds, boolean z11) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(context_receiver_0, "$context_receiver_0");
        Intrinsics.checkNotNullParameter(certificatesIds, "certificatesIds");
        if (!certificatesIds.isEmpty()) {
            final C21841b c21841bM69803c = m65474b(context_receiver_0, new C21841b.a(), certificatesIds).m69801a().m69803c();
            aVar.m63625W(c21841bM69803c.m69799b(), c21841bM69803c.m69800c());
            if (z11) {
                aVar.m63620R(new HostnameVerifier() { // from class: qh.a
                    @Override // javax.net.ssl.HostnameVerifier
                    public final boolean verify(String str, SSLSession sSLSession) {
                        return AbstractC20479b.m65477e(c21841bM69803c, str, sSLSession);
                    }
                });
            }
        }
        return aVar;
    }

    /* renamed from: d */
    public static /* synthetic */ C19769x.a m65476d(Context context, C19769x.a aVar, Set set, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return m65475c(context, aVar, set, z11);
    }

    /* renamed from: e */
    public static final boolean m65477e(C21841b c21841b, String str, SSLSession sSLSession) throws SSLPeerUnverifiedException {
        C20743d c20743d = C20743d.f61321a;
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(sSLSession);
        boolean zVerify = c20743d.verify(str, sSLSession);
        X509Certificate[] acceptedIssuers = c21841b.m69800c().getAcceptedIssuers();
        Intrinsics.checkNotNullExpressionValue(acceptedIssuers, "getAcceptedIssuers(...)");
        int length = acceptedIssuers.length;
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                z11 = true;
                break;
            }
            X509Certificate x509Certificate = acceptedIssuers[i11];
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            Intrinsics.checkNotNullExpressionValue(peerCertificates, "getPeerCertificates(...)");
            if (!ArraysKt.contains((X509Certificate[]) peerCertificates, x509Certificate)) {
                break;
            }
            i11++;
        }
        return zVerify | z11;
    }

    /* renamed from: f */
    public static final AbstractC19771z m65478f(InterfaceC23407a interfaceC23407a, Task task) {
        Intrinsics.checkNotNullParameter(interfaceC23407a, "<this>");
        Intrinsics.checkNotNullParameter(task, "task");
        return AbstractC20483f.m65487a(interfaceC23407a.mo15942c(), task);
    }

    /* renamed from: g */
    public static final C19769x.a m65479g(C19769x.a aVar, Set options) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        Iterator it = options.iterator();
        while (it.hasNext()) {
            int i11 = a.f60223a[((Options) it.next()).ordinal()];
            if (i11 == 1) {
                aVar.m63638l(false);
            } else if (i11 != 2 && i11 != 3 && i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return aVar;
    }

    /* renamed from: h */
    public static final C19769x.a m65480h(C19769x.a aVar, long j11) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        aVar.m63633g(j11, timeUnit);
        aVar.m63626X(j11, timeUnit);
        aVar.m63622T(j11, timeUnit);
        return aVar;
    }
}
