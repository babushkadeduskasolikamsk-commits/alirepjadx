package zb0;

import ac0.AbstractC0178a;
import android.content.Context;
import java.io.IOException;
import mb0.C19087b;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.util.AbstractC19230d;
import nb0.C19421d;
import org.json.JSONException;
import p034b6.C3302a;
import p616t5.InterfaceC21757c;
import p805z5.C23334a;
import xb0.AbstractC22957a;
import xb0.InterfaceC22960d;
import yb0.C23175a;
import yb0.C23177c;

/* renamed from: zb0.b */
/* loaded from: classes6.dex */
public class C23384b extends AbstractC22957a {

    /* renamed from: i */
    public InterfaceC21757c f69660i;

    /* renamed from: j */
    public InterfaceC21757c f69661j;

    /* renamed from: k */
    public InterfaceC21757c f69662k;

    /* renamed from: zb0.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC22960d f69663a;

        /* renamed from: b */
        public final /* synthetic */ C23177c f69664b;

        public a(InterfaceC22960d interfaceC22960d, C23177c c23177c) {
            this.f69663a = interfaceC22960d;
            this.f69664b = c23177c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f69663a.mo64518a(C23384b.this, this.f69664b);
            } catch (Exception e11) {
                TBSdkLog.m61548f("mtopsdk.ANetworkCallImpl", C23384b.this.f68137e, "[enqueue]call NetworkCallback.onResponse error.", e11);
            }
        }
    }

    public C23384b(C23175a c23175a, Context context) {
        super(c23175a, context);
        if (C19421d.m62241o().m62246E()) {
            C23334a c23334a = new C23334a(this.f68134b);
            this.f69660i = c23334a;
            this.f69662k = c23334a;
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61551i("mtopsdk.ANetworkCallImpl", this.f68137e, "mNetwork=DegradableNetwork in ANetworkCallImpl");
                return;
            }
            return;
        }
        if (this.f69661j == null) {
            this.f69661j = new C3302a(this.f68134b);
        }
        this.f69662k = this.f69661j;
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61551i("mtopsdk.ANetworkCallImpl", this.f68137e, "mNetwork=HttpNetwork in ANetworkCallImpl");
        }
    }

    @Override // xb0.InterfaceC22959c
    /* renamed from: a */
    public boolean mo72785a(int i11) {
        return i11 == -200;
    }

    @Override // xb0.InterfaceC22958b
    /* renamed from: c */
    public void mo72783c(InterfaceC22960d interfaceC22960d) throws JSONException, IOException {
        C23384b c23384b;
        C19087b c19087bM72781e;
        C23175a c23175aMo72779b = mo72779b();
        if (AbstractC22957a.f68131g && AbstractC22957a.f68130f) {
            c19087bM72781e = m72781e(c23175aMo72779b.f68804p);
            if (c19087bM72781e != null) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m61551i("mtopsdk.ANetworkCallImpl", this.f68137e, "[enqueue]get MockResponse succeed.mockResponse=" + c19087bM72781e);
                }
                C23177c c23177cM72780d = m72780d(c23175aMo72779b, c19087bM72781e.f55568b, null, c19087bM72781e.f55569c, c19087bM72781e.f55570d, null);
                String str = this.f68137e;
                AbstractC19230d.m61687f(str != null ? str.hashCode() : hashCode(), new a(interfaceC22960d, c23177cM72780d));
                return;
            }
            c23384b = this;
        } else {
            c23384b = this;
            c19087bM72781e = null;
        }
        if (c19087bM72781e == null) {
            c23384b.f68136d = c23384b.f69662k.mo69597a(AbstractC0178a.m598b(c23175aMo72779b), c23175aMo72779b.f68803o, null, new C23385c(this, interfaceC22960d, c23175aMo72779b.f68793e));
        }
    }
}
