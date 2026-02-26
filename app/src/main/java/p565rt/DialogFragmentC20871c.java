package p565rt;

import android.app.DialogFragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import at.AbstractC3087b;
import at.AbstractC3089d;

/* renamed from: rt.c */
/* loaded from: classes4.dex */
public class DialogFragmentC20871c extends DialogFragment {
    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, AbstractC3089d.f11275c);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(AbstractC3087b.f11257c, viewGroup);
    }
}
