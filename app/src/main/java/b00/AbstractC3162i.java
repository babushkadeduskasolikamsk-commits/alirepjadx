package b00;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import d00.AbstractC13910m;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: b00.i */
/* loaded from: classes.dex */
public abstract class AbstractC3162i {

    /* renamed from: a */
    public final InterfaceC3166j f11446a;

    public AbstractC3162i(InterfaceC3166j interfaceC3166j) {
        this.f11446a = interfaceC3166j;
    }

    /* renamed from: c */
    public static InterfaceC3166j m14720c(Activity activity) {
        return m14721d(new C3158h(activity));
    }

    /* renamed from: d */
    public static InterfaceC3166j m14721d(C3158h c3158h) {
        if (c3158h.m14715a()) {
            return C3137b3.m14600M4(c3158h.m14718d());
        }
        if (c3158h.m14716b()) {
            return FragmentC3229y2.m14889a(c3158h.m14717c());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    /* renamed from: b */
    public Activity m14723b() {
        Activity activityMo14603s1 = this.f11446a.mo14603s1();
        AbstractC13910m.m49335l(activityMo14603s1);
        return activityMo14603s1;
    }

    /* renamed from: e */
    public abstract void mo14724e(int i11, int i12, Intent intent);

    /* renamed from: g */
    public void m14726g() {
    }

    /* renamed from: h */
    public void mo14727h() {
    }

    /* renamed from: j */
    public void mo14729j() {
    }

    /* renamed from: k */
    public void mo14730k() {
    }

    /* renamed from: f */
    public void mo14725f(Bundle bundle) {
    }

    /* renamed from: i */
    public void mo14728i(Bundle bundle) {
    }

    /* renamed from: a */
    public void mo14722a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
