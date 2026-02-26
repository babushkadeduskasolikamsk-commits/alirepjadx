package di0;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.p590ok.tracer.lite.TracerLite;
import wh0.InterfaceC22758a;

/* renamed from: di0.a */
/* loaded from: classes6.dex */
public final class C14055a implements InterfaceC22758a {

    /* renamed from: c */
    public static final a f41591c = new a(null);

    /* renamed from: a */
    public final Context f41592a;

    /* renamed from: b */
    public final String f41593b;

    /* renamed from: di0.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C14055a m49703a(TracerLite tracer) {
            Intrinsics.checkNotNullParameter(tracer, "tracer");
            return tracer.m68444i();
        }

        public a() {
        }
    }

    public C14055a(Context context, String libraryPackageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        this.f41592a = context;
        this.f41593b = libraryPackageName;
    }

    @Override // wh0.InterfaceC22758a
    /* renamed from: a */
    public void mo49700a(Long l11, String str, Long l12, String str2, Long l13) {
        boolean z11;
        SharedPreferences.Editor editorEdit = m49701b().edit();
        boolean z12 = true;
        if (l11 == null || l11.longValue() <= 0) {
            z11 = false;
        } else {
            editorEdit.putLong("system.shutdown.until.ts", System.currentTimeMillis() + l11.longValue());
            z11 = true;
        }
        if (str == null || l12 == null || l12.longValue() <= 0) {
            z12 = z11;
        } else {
            editorEdit.putLong("system." + str + ".shutdown.until.ts", System.currentTimeMillis() + l12.longValue());
        }
        if (z12) {
            editorEdit.apply();
        }
    }

    /* renamed from: b */
    public final SharedPreferences m49701b() {
        SharedPreferences sharedPreferences = this.f41592a.getSharedPreferences("tracer-" + this.f41593b, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…e\", Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    /* renamed from: c */
    public boolean m49702c(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < m49701b().getLong("system.shutdown.until.ts", Long.MIN_VALUE)) {
            return true;
        }
        if (str == null) {
            return false;
        }
        SharedPreferences sharedPreferencesM49701b = m49701b();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("system.");
        sb2.append(str);
        sb2.append(".shutdown.until.ts");
        return jCurrentTimeMillis < sharedPreferencesM49701b.getLong(sb2.toString(), Long.MIN_VALUE);
    }
}
