package d00;

import a00.AbstractC0023i;
import android.content.Context;
import android.content.res.Resources;

/* renamed from: d00.o */
/* loaded from: classes.dex */
public class C13916o {

    /* renamed from: a */
    public final Resources f41343a;

    /* renamed from: b */
    public final String f41344b;

    public C13916o(Context context) {
        AbstractC13910m.m49335l(context);
        Resources resources = context.getResources();
        this.f41343a = resources;
        this.f41344b = resources.getResourcePackageName(AbstractC0023i.f40a);
    }

    /* renamed from: a */
    public String m49349a(String str) {
        String str2 = this.f41344b;
        Resources resources = this.f41343a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
