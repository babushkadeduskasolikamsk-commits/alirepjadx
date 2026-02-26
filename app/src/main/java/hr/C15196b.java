package hr;

import android.content.Context;
import android.content.SharedPreferences;
import com.aliexpress.framework.manager.shipTo.ShipTo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ra0.AbstractC20722a;
import va0.AbstractC22443a;

/* renamed from: hr.b */
/* loaded from: classes.dex */
public final class C15196b {

    /* renamed from: b */
    public static final a f44968b = new a(null);

    /* renamed from: a */
    public final SharedPreferences f44969a;

    /* renamed from: hr.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C15196b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f44969a = context.getSharedPreferences("ShipToStore", 0);
    }

    /* renamed from: a */
    public final ShipTo m52996a() {
        try {
            String string = this.f44969a.getString("ShipToKey", null);
            if (string == null) {
                return null;
            }
            AbstractC22443a.a aVar = AbstractC22443a.f66721d;
            aVar.mo65355a();
            return (ShipTo) aVar.mo65389c(ShipTo.INSTANCE.serializer(), string);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public final void m52997b(ShipTo shipTo) {
        AbstractC22443a.a aVar = AbstractC22443a.f66721d;
        aVar.mo65355a();
        String strMo65388b = aVar.mo65388b(AbstractC20722a.m66310u(ShipTo.INSTANCE.serializer()), shipTo);
        SharedPreferences sharedPrefs = this.f44969a;
        Intrinsics.checkNotNullExpressionValue(sharedPrefs, "sharedPrefs");
        SharedPreferences.Editor editorEdit = sharedPrefs.edit();
        editorEdit.putString("ShipToKey", strMo65388b);
        editorEdit.apply();
    }
}
