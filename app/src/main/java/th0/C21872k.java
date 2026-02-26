package th0;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Build;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.ByteStreamsKt;
import kotlin.p369io.CloseableKt;
import kotlin.text.StringsKt;
import oh0.AbstractC19673b;

/* renamed from: th0.k */
/* loaded from: classes6.dex */
public final class C21872k implements InterfaceC21863b {

    /* renamed from: f */
    public static final a f64960f = new a(null);

    /* renamed from: a */
    public final Context f64961a;

    /* renamed from: b */
    public final String f64962b;

    /* renamed from: c */
    public final int f64963c;

    /* renamed from: d */
    public final int f64964d;

    /* renamed from: e */
    public final int f64965e;

    /* renamed from: th0.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C21872k(Context context, String str, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f64961a = context;
        this.f64962b = str;
        this.f64963c = i11;
        this.f64964d = i12;
        this.f64965e = i13;
    }

    @Override // th0.InterfaceC21863b
    /* renamed from: a */
    public C21870i mo69875a(C21868g request) throws IOException {
        String str;
        BufferedInputStream bufferedInputStream;
        byte[] bytes;
        Intrinsics.checkNotNullParameter(request, "request");
        String strM69892b = request.m69892b();
        String strM69893c = request.m69893c();
        InterfaceC21869h interfaceC21869hM69891a = request.m69891a();
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(strM69893c).openConnection());
        Intrinsics.checkNotNull(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        if (httpURLConnection instanceof HttpsURLConnection) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(AbstractC19673b.m62807c(AbstractC19673b.m62808d(this.f64961a)));
        }
        try {
            httpURLConnection.setRequestMethod(strM69892b);
            String str2 = this.f64962b;
            if (str2 != null) {
                httpURLConnection.setRequestProperty("User-Agent", str2);
            }
            if (interfaceC21869hM69891a != null) {
                httpURLConnection.setRequestProperty("Content-Type", interfaceC21869hM69891a.getContentType());
                httpURLConnection.setDoOutput(true);
                if (interfaceC21869hM69891a.getContentLength() >= 0) {
                    httpURLConnection.setFixedLengthStreamingMode(interfaceC21869hM69891a.getContentLength());
                } else {
                    httpURLConnection.setChunkedStreamingMode(4096);
                }
            }
            m69900b(httpURLConnection, this.f64963c, this.f64964d, this.f64965e);
            if (interfaceC21869hM69891a != null) {
                OutputStream it = httpURLConnection.getOutputStream();
                try {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    interfaceC21869hM69891a.writeTo(it);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(it, null);
                } finally {
                }
            }
            int iM69901c = m69901c(httpURLConnection);
            String responseMessage = httpURLConnection.getResponseMessage();
            List<String> list = httpURLConnection.getHeaderFields().get("Content-Type");
            if (list == null || (str = (String) CollectionsKt.firstOrNull((List) list)) == null) {
                str = "application/octet-stream";
            }
            if (iM69901c < 400) {
                InputStream inputStream = httpURLConnection.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "conn.inputStream");
                bufferedInputStream = inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192);
                try {
                    bytes = ByteStreamsKt.readBytes(bufferedInputStream);
                    CloseableKt.closeFinally(bufferedInputStream, null);
                } finally {
                }
            } else {
                InputStream errorStream = httpURLConnection.getErrorStream();
                Intrinsics.checkNotNullExpressionValue(errorStream, "conn.errorStream");
                bufferedInputStream = errorStream instanceof BufferedInputStream ? (BufferedInputStream) errorStream : new BufferedInputStream(errorStream, 8192);
                try {
                    bytes = ByteStreamsKt.readBytes(bufferedInputStream);
                    CloseableKt.closeFinally(bufferedInputStream, null);
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            Intrinsics.checkNotNullExpressionValue(responseMessage, "responseMessage");
            return new C21870i(iM69901c, responseMessage, new C21862a(str, bytes));
        } catch (IOException e11) {
            httpURLConnection.disconnect();
            throw e11;
        }
    }

    /* renamed from: b */
    public final void m69900b(HttpURLConnection httpURLConnection, int i11, int i12, int i13) {
        int threadStatsTag;
        if (i11 != -1) {
            threadStatsTag = TrafficStats.getThreadStatsTag();
            TrafficStats.setThreadStatsTag(i11);
        } else {
            threadStatsTag = -1;
        }
        try {
            if (i12 > 0) {
                try {
                    try {
                        try {
                            httpURLConnection.setConnectTimeout(i12);
                        } catch (IllegalArgumentException e11) {
                            if (Build.VERSION.SDK_INT <= 23 && Intrinsics.areEqual("timeout < 0", e11.getMessage())) {
                                throw new IOException(e11);
                            }
                            throw e11;
                        }
                    } catch (SecurityException e12) {
                        Throwable cause = e12.getCause();
                        if (cause == null) {
                            throw e12;
                        }
                        String name = cause.getClass().getName();
                        if (!Intrinsics.areEqual(name, "libcore.io.GaiException") && !Intrinsics.areEqual(name, "android.system.GaiException")) {
                            throw e12;
                        }
                        throw new UnknownHostException();
                    }
                } catch (NullPointerException e13) {
                    if (Build.VERSION.SDK_INT <= 23 && Intrinsics.areEqual("ssl_session == null", e13.getMessage())) {
                        throw new IOException(e13);
                    }
                    throw e13;
                }
            }
            if (i13 > 0) {
                httpURLConnection.setReadTimeout(i13);
            }
            httpURLConnection.connect();
            if (threadStatsTag != -1) {
                TrafficStats.setThreadStatsTag(threadStatsTag);
            }
        } catch (Throwable th2) {
            if (threadStatsTag != -1) {
                TrafficStats.setThreadStatsTag(threadStatsTag);
            }
            throw th2;
        }
    }

    /* renamed from: c */
    public final int m69901c(HttpURLConnection httpURLConnection) throws IOException {
        try {
            return httpURLConnection.getResponseCode();
        } catch (ArrayIndexOutOfBoundsException e11) {
            throw new IOException(e11);
        } catch (NullPointerException e12) {
            String message = e12.getMessage();
            if (message == null || !StringsKt.startsWith$default(message, "Attempt to read from field 'int com.android.okhttp.okio.Segment.limit'", false, 2, (Object) null)) {
                throw e12;
            }
            throw new IOException(e12);
        }
    }

    public /* synthetic */ C21872k(Context context, String str, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? -1 : i11, (i14 & 8) != 0 ? 0 : i12, (i14 & 16) != 0 ? 0 : i13);
    }
}
