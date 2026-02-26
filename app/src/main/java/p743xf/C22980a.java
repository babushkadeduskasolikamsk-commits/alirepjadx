package p743xf;

import android.view.View;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.core.mediapicker.AbstractC4933q;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: xf.a */
/* loaded from: classes4.dex */
public final class C22980a implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f68246a;

    /* renamed from: b */
    public final C22982c f68247b;

    /* renamed from: c */
    public final C22982c f68248c;

    /* renamed from: d */
    public final Flow f68249d;

    /* renamed from: e */
    public final ConstraintLayout f68250e;

    /* renamed from: f */
    public final C22982c f68251f;

    public C22980a(ConstraintLayout constraintLayout, C22982c c22982c, C22982c c22982c2, Flow flow, ConstraintLayout constraintLayout2, C22982c c22982c3) {
        this.f68246a = constraintLayout;
        this.f68247b = c22982c;
        this.f68248c = c22982c2;
        this.f68249d = flow;
        this.f68250e = constraintLayout2;
        this.f68251f = c22982c3;
    }

    /* renamed from: a */
    public static C22980a m72835a(View view) {
        int i11 = AbstractC4933q.f17463b;
        View viewM56959a = AbstractC17430b.m56959a(view, i11);
        if (viewM56959a != null) {
            C22982c c22982cM72839a = C22982c.m72839a(viewM56959a);
            i11 = AbstractC4933q.f17464c;
            View viewM56959a2 = AbstractC17430b.m56959a(view, i11);
            if (viewM56959a2 != null) {
                C22982c c22982cM72839a2 = C22982c.m72839a(viewM56959a2);
                i11 = AbstractC4933q.f17466e;
                Flow flow = (Flow) AbstractC17430b.m56959a(view, i11);
                if (flow != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i11 = AbstractC4933q.f17475n;
                    View viewM56959a3 = AbstractC17430b.m56959a(view, i11);
                    if (viewM56959a3 != null) {
                        return new C22980a(constraintLayout, c22982cM72839a, c22982cM72839a2, flow, constraintLayout, C22982c.m72839a(viewM56959a3));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f68246a;
    }
}
