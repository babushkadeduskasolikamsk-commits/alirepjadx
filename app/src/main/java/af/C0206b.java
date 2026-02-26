package af;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Switch;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p707we.AbstractC22737a;

/* renamed from: af.b */
/* loaded from: classes4.dex */
public final class C0206b implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f492a;

    /* renamed from: b */
    public final Button f493b;

    /* renamed from: c */
    public final Switch f494c;

    /* renamed from: d */
    public final Switch f495d;

    /* renamed from: e */
    public final EditText f496e;

    /* renamed from: f */
    public final Button f497f;

    /* renamed from: g */
    public final EditText f498g;

    /* renamed from: h */
    public final EditText f499h;

    /* renamed from: i */
    public final EditText f500i;

    public C0206b(LinearLayout linearLayout, Button button, Switch r32, Switch r42, EditText editText, Button button2, EditText editText2, EditText editText3, EditText editText4) {
        this.f492a = linearLayout;
        this.f493b = button;
        this.f494c = r32;
        this.f495d = r42;
        this.f496e = editText;
        this.f497f = button2;
        this.f498g = editText2;
        this.f499h = editText3;
        this.f500i = editText4;
    }

    /* renamed from: a */
    public static C0206b m676a(View view) {
        int i11 = AbstractC22737a.f67562c;
        Button button = (Button) AbstractC17430b.m56959a(view, i11);
        if (button != null) {
            i11 = AbstractC22737a.f67564e;
            Switch r52 = (Switch) AbstractC17430b.m56959a(view, i11);
            if (r52 != null) {
                i11 = AbstractC22737a.f67565f;
                Switch r62 = (Switch) AbstractC17430b.m56959a(view, i11);
                if (r62 != null) {
                    i11 = AbstractC22737a.f67570k;
                    EditText editText = (EditText) AbstractC17430b.m56959a(view, i11);
                    if (editText != null) {
                        i11 = AbstractC22737a.f67572m;
                        Button button2 = (Button) AbstractC17430b.m56959a(view, i11);
                        if (button2 != null) {
                            i11 = AbstractC22737a.f67573n;
                            EditText editText2 = (EditText) AbstractC17430b.m56959a(view, i11);
                            if (editText2 != null) {
                                i11 = AbstractC22737a.f67574o;
                                EditText editText3 = (EditText) AbstractC17430b.m56959a(view, i11);
                                if (editText3 != null) {
                                    i11 = AbstractC22737a.f67576q;
                                    EditText editText4 = (EditText) AbstractC17430b.m56959a(view, i11);
                                    if (editText4 != null) {
                                        return new C0206b((LinearLayout) view, button, r52, r62, editText, button2, editText2, editText3, editText4);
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
        return this.f492a;
    }
}
