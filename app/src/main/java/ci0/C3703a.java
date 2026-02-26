package ci0;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.taobao.tao.log.TLogInitializer;
import di0.C14055a;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;
import kotlin.text.StringsKt;
import mh0.AbstractC19176a;
import ph0.C20197a;
import ru.p590ok.tracer.lite.C21291b;
import ru.p590ok.tracer.lite.TracerLite;
import ru.p590ok.tracer.lite.crash.report.C21294a;
import ru.p590ok.tracer.lite.upload.AbstractC21301a;
import ru.p590ok.tracer.lite.upload.TracerLiteHttpClientHolder;
import th0.C21865d;
import th0.C21868g;
import th0.C21870i;
import th0.InterfaceC21869h;
import th0.InterfaceC21871j;
import vh0.AbstractC22510b;
import yh0.AbstractC23223a;

/* renamed from: ci0.a */
/* loaded from: classes6.dex */
public final class C3703a {

    /* renamed from: a */
    public final TracerLite f12630a;

    /* renamed from: b */
    public final TracerLiteHttpClientHolder f12631b;

    /* renamed from: c */
    public final C20197a f12632c;

    public C3703a(TracerLite tracer, C14055a limits) {
        Intrinsics.checkNotNullParameter(tracer, "tracer");
        Intrinsics.checkNotNullParameter(limits, "limits");
        this.f12630a = tracer;
        this.f12631b = TracerLiteHttpClientHolder.f63232e.m68497a(tracer);
        this.f12632c = new C20197a.a().m64690e("CRASH_REPORT").m64691f(limits).m64686a();
    }

    /* renamed from: a */
    public final void m16008a(Throwable e11, String str, List logs, List list) {
        String string;
        byte[] bArrMo69874O0;
        List tags = list;
        Intrinsics.checkNotNullParameter(e11, "e");
        Intrinsics.checkNotNullParameter(logs, "logs");
        Intrinsics.checkNotNullParameter(tags, "tags");
        try {
            String strM68441f = this.f12630a.m68441f();
            if (strM68441f == null) {
                throw new IllegalStateException("No lib token");
            }
            String strM61475a = AbstractC19176a.m61475a(this.f12630a.m68438c());
            Context contextM68438c = this.f12630a.m68438c();
            C21291b c21291bM68442g = this.f12630a.m68442g();
            Date date = new Date();
            if (tags.isEmpty()) {
                tags = null;
            }
            String string2 = AbstractC21301a.m68498a(contextM68438c, c21291bM68442g, date, str, tags).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "uploadBean.toString()");
            StringBuilder sb2 = new StringBuilder();
            AbstractC23223a.m73568b(e11, sb2);
            String string3 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "StringBuilder().apply(builderAction).toString()");
            byte[] bArrM71823a = AbstractC22510b.m71823a(string3);
            if (logs.isEmpty()) {
                string = null;
            } else {
                StringBuilder sb3 = new StringBuilder();
                Iterator it = logs.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    ((C21294a) it.next()).m68476a(sb3, i11);
                    i11++;
                }
                string = sb3.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            }
            byte[] bArrM71823a2 = string != null ? AbstractC22510b.m71823a(string) : null;
            Uri.Builder builderAppendQueryParameter = Uri.parse(this.f12630a.m68437b().m68448a()).buildUpon().appendEncodedPath("api/crash/upload").appendQueryParameter("crashToken", strM68441f);
            if (strM61475a != null) {
                builderAppendQueryParameter.appendQueryParameter("crashHostAppToken", strM61475a);
            }
            String string4 = builderAppendQueryParameter.toString();
            Intrinsics.checkNotNullExpressionValue(string4, "tracer.configuration.api…}\n            .toString()");
            C21865d c21865d = new C21865d();
            c21865d.m69878c("type", "NON_FATAL");
            InterfaceC21869h.a aVar = InterfaceC21869h.f64955o0;
            c21865d.m69877a("stackTrace", "stack.gzip", aVar.m69895a("application/octet-stream", bArrM71823a));
            C21865d.m69876b(c21865d, "uploadBean", null, InterfaceC21869h.a.m69894c(aVar, "application/json; charset=utf-8", string2, null, 4, null), 2, null);
            if (bArrM71823a2 != null) {
                c21865d.m69877a(TLogInitializer.DEFAULT_DIR, "logs.gzip", aVar.m69895a("application/octet-stream", bArrM71823a2));
            }
            try {
                C21870i c21870iMo69875a = this.f12631b.m68496d().mo69875a(new C21868g(string4, c21865d.m69879d()));
                try {
                    int iM69899c = c21870iMo69875a.m69899c();
                    String strM69898b = c21870iMo69875a.m69898b();
                    InterfaceC21871j interfaceC21871jM69897a = c21870iMo69875a.m69897a();
                    String contentType = interfaceC21871jM69897a != null ? interfaceC21871jM69897a.getContentType() : null;
                    InterfaceC21871j interfaceC21871jM69897a2 = c21870iMo69875a.m69897a();
                    this.f12632c.m64684a(contentType, (interfaceC21871jM69897a2 == null || (bArrMo69874O0 = interfaceC21871jM69897a2.mo69874O0()) == null) ? null : StringsKt.decodeToString(bArrMo69874O0));
                    if (iM69899c == 200) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(c21870iMo69875a, null);
                        return;
                    }
                    throw new IOException("HTTP " + iM69899c + ' ' + strM69898b);
                } finally {
                }
            } catch (IOException e12) {
                Log.e("ru.ok.tracer", "Tracer crash report failed", e12);
            }
        } catch (Exception unused) {
            Log.e("Tracer", "No lib token");
        }
    }
}
