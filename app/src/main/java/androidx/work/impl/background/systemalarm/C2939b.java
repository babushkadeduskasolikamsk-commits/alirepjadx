package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.AbstractC2995m;
import androidx.work.impl.background.systemalarm.C2941d;
import java.util.ArrayList;
import java.util.List;
import p543r4.C20655e;
import p543r4.InterfaceC20653c;
import p667v4.AbstractC22390x;
import p667v4.C22387u;

/* renamed from: androidx.work.impl.background.systemalarm.b */
/* loaded from: classes3.dex */
public class C2939b {

    /* renamed from: e */
    public static final String f10649e = AbstractC2995m.m14049i("ConstraintsCmdHandler");

    /* renamed from: a */
    public final Context f10650a;

    /* renamed from: b */
    public final int f10651b;

    /* renamed from: c */
    public final C2941d f10652c;

    /* renamed from: d */
    public final C20655e f10653d;

    public C2939b(Context context, int i11, C2941d c2941d) {
        this.f10650a = context;
        this.f10651b = i11;
        this.f10652c = c2941d;
        this.f10653d = new C20655e(c2941d.m13873g().m13906t(), (InterfaceC20653c) null);
    }

    /* renamed from: a */
    public void m13857a() {
        List<C22387u> listMo71353d = this.f10652c.m13873g().m13907u().mo13803k0().mo71353d();
        ConstraintProxy.m13834a(this.f10650a, listMo71353d);
        this.f10653d.mo66095a(listMo71353d);
        ArrayList<C22387u> arrayList = new ArrayList(listMo71353d.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (C22387u c22387u : listMo71353d) {
            String str = c22387u.f66478a;
            if (jCurrentTimeMillis >= c22387u.m71341c() && (!c22387u.m71345h() || this.f10653d.m66098d(str))) {
                arrayList.add(c22387u);
            }
        }
        for (C22387u c22387u2 : arrayList) {
            String str2 = c22387u2.f66478a;
            Intent intentM13839b = C2938a.m13839b(this.f10650a, AbstractC22390x.m71375a(c22387u2));
            AbstractC2995m.m14047e().mo14050a(f10649e, "Creating a delay_met command for workSpec with id (" + str2 + ")");
            this.f10652c.m13872f().mo72562a().execute(new C2941d.b(this.f10652c, intentM13839b, this.f10651b));
        }
        this.f10653d.reset();
    }
}
