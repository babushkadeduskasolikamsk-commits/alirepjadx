package p239g4;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: g4.k */
/* loaded from: classes3.dex */
public class C14727k {

    /* renamed from: b */
    public View f43593b;

    /* renamed from: a */
    public final Map f43592a = new HashMap();

    /* renamed from: c */
    public final ArrayList f43594c = new ArrayList();

    public C14727k(View view) {
        this.f43593b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C14727k)) {
            return false;
        }
        C14727k c14727k = (C14727k) obj;
        return this.f43593b == c14727k.f43593b && this.f43592a.equals(c14727k.f43592a);
    }

    public int hashCode() {
        return (this.f43593b.hashCode() * 31) + this.f43592a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f43593b + "\n") + "    values:";
        for (String str2 : this.f43592a.keySet()) {
            str = str + "    " + str2 + ": " + this.f43592a.get(str2) + "\n";
        }
        return str;
    }
}
