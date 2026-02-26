package r40;

import com.google.firebase.perf.FirebasePerformance;
import s40.C21424a;
import w40.C22673a;

/* renamed from: r40.e */
/* loaded from: classes.dex */
public final class C20661e implements C21424a.a {

    /* renamed from: a */
    public static final C22673a f60823a = C22673a.m72213e();

    @Override // s40.C21424a.a
    /* renamed from: a */
    public void mo66100a() {
        try {
            FirebasePerformance.m43676c();
        } catch (IllegalStateException e11) {
            f60823a.m72223k("FirebaseApp is not initialized. Firebase Performance will not be collecting any performance metrics until initialized. %s", e11);
        }
    }
}
