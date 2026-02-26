package z30;

import android.content.Context;
import bz.C3490u;
import com.adjust.sdk.Constants;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.AbstractC11986b0;
import com.google.firebase.crashlytics.internal.common.C12010n0;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.settings.InterfaceC12082i;
import java.nio.charset.Charset;
import p797yy.C23271c;
import p797yy.InterfaceC23275g;
import p797yy.InterfaceC23277i;
import p831zy.C23454a;

/* renamed from: z30.b */
/* loaded from: classes.dex */
public class C23320b {

    /* renamed from: c */
    public static final CrashlyticsReportJsonTransform f69401c = new CrashlyticsReportJsonTransform();

    /* renamed from: d */
    public static final String f69402d = m73780d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* renamed from: e */
    public static final String f69403e = m73780d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* renamed from: f */
    public static final InterfaceC23275g f69404f = new InterfaceC23275g() { // from class: z30.a
        @Override // p797yy.InterfaceC23275g
        public final Object apply(Object obj) {
            return C23320b.f69401c.reportToJson((CrashlyticsReport) obj).getBytes(Charset.forName(Constants.ENCODING));
        }
    };

    /* renamed from: a */
    public final C23323e f69405a;

    /* renamed from: b */
    public final InterfaceC23275g f69406b;

    public C23320b(C23323e c23323e, InterfaceC23275g interfaceC23275g) {
        this.f69405a = c23323e;
        this.f69406b = interfaceC23275g;
    }

    /* renamed from: b */
    public static C23320b m73779b(Context context, InterfaceC12082i interfaceC12082i, C12010n0 c12010n0) {
        C3490u.m15452f(context);
        InterfaceC23277i interfaceC23277iM15455g = C3490u.m15450c().m15455g(new C23454a(f69402d, f69403e));
        C23271c c23271cM73650b = C23271c.m73650b("json");
        InterfaceC23275g interfaceC23275g = f69404f;
        return new C23320b(new C23323e(interfaceC23277iM15455g.mo15443a("FIREBASE_CRASHLYTICS_REPORT", CrashlyticsReport.class, c23271cM73650b, interfaceC23275g), interfaceC12082i.mo43430b(), c12010n0), interfaceC23275g);
    }

    /* renamed from: d */
    public static String m73780d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str.length() + str2.length());
        for (int i11 = 0; i11 < str.length(); i11++) {
            sb2.append(str.charAt(i11));
            if (str2.length() > i11) {
                sb2.append(str2.charAt(i11));
            }
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public Task m73781c(AbstractC11986b0 abstractC11986b0, boolean z11) {
        return this.f69405a.m73791i(abstractC11986b0, z11).m53167a();
    }
}
