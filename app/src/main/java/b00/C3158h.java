package b00;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import d00.AbstractC13910m;

/* renamed from: b00.h */
/* loaded from: classes5.dex */
public class C3158h {

    /* renamed from: a */
    public final Object f11441a;

    public C3158h(Activity activity) {
        AbstractC13910m.m49336m(activity, "Activity must not be null");
        this.f11441a = activity;
    }

    /* renamed from: a */
    public final boolean m14715a() {
        return this.f11441a instanceof FragmentActivity;
    }

    /* renamed from: b */
    public final boolean m14716b() {
        return this.f11441a instanceof Activity;
    }

    /* renamed from: c */
    public final Activity m14717c() {
        return (Activity) this.f11441a;
    }

    /* renamed from: d */
    public final FragmentActivity m14718d() {
        return (FragmentActivity) this.f11441a;
    }
}
