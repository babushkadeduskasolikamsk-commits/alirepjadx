package pn;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pn.d */
/* loaded from: classes4.dex */
public final class C20255d {

    /* renamed from: a */
    public final List f59566a = new ArrayList();

    /* renamed from: a */
    public final void m64819a(InterfaceC20256e processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.f59566a.add(processor);
    }

    /* renamed from: b */
    public final void m64820b() {
        this.f59566a.clear();
    }

    /* renamed from: c */
    public final void m64821c(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null) {
            Uri uriMo64816a = Uri.parse(str);
            for (InterfaceC20256e interfaceC20256e : this.f59566a) {
                Intrinsics.checkNotNull(uriMo64816a);
                uriMo64816a = interfaceC20256e.mo64816a(context, uriMo64816a);
            }
        }
    }
}
