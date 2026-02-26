package af;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p707we.AbstractC22737a;

/* renamed from: af.a */
/* loaded from: classes4.dex */
public final class C0205a implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f482a;

    /* renamed from: b */
    public final TextView f483b;

    /* renamed from: c */
    public final TextView f484c;

    /* renamed from: d */
    public final Button f485d;

    /* renamed from: e */
    public final Switch f486e;

    /* renamed from: f */
    public final Switch f487f;

    /* renamed from: g */
    public final EditText f488g;

    /* renamed from: h */
    public final EditText f489h;

    /* renamed from: i */
    public final Button f490i;

    /* renamed from: j */
    public final Switch f491j;

    public C0205a(LinearLayout linearLayout, TextView textView, TextView textView2, Button button, Switch r52, Switch r62, EditText editText, EditText editText2, Button button2, Switch r102) {
        this.f482a = linearLayout;
        this.f483b = textView;
        this.f484c = textView2;
        this.f485d = button;
        this.f486e = r52;
        this.f487f = r62;
        this.f488g = editText;
        this.f489h = editText2;
        this.f490i = button2;
        this.f491j = r102;
    }

    /* renamed from: a */
    public static C0205a m674a(View view) {
        int i11 = AbstractC22737a.f67560a;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC22737a.f67561b;
            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView2 != null) {
                i11 = AbstractC22737a.f67563d;
                Button button = (Button) AbstractC17430b.m56959a(view, i11);
                if (button != null) {
                    i11 = AbstractC22737a.f67564e;
                    Switch r72 = (Switch) AbstractC17430b.m56959a(view, i11);
                    if (r72 != null) {
                        i11 = AbstractC22737a.f67565f;
                        Switch r82 = (Switch) AbstractC17430b.m56959a(view, i11);
                        if (r82 != null) {
                            i11 = AbstractC22737a.f67566g;
                            EditText editText = (EditText) AbstractC17430b.m56959a(view, i11);
                            if (editText != null) {
                                i11 = AbstractC22737a.f67567h;
                                EditText editText2 = (EditText) AbstractC17430b.m56959a(view, i11);
                                if (editText2 != null) {
                                    i11 = AbstractC22737a.f67568i;
                                    Button button2 = (Button) AbstractC17430b.m56959a(view, i11);
                                    if (button2 != null) {
                                        i11 = AbstractC22737a.f67571l;
                                        Switch r12 = (Switch) AbstractC17430b.m56959a(view, i11);
                                        if (r12 != null) {
                                            return new C0205a((LinearLayout) view, textView, textView2, button, r72, r82, editText, editText2, button2, r12);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f482a;
    }
}
