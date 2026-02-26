package mg0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import jg0.InterfaceC17503b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;
import pg0.InterfaceC20185a;

/* renamed from: mg0.a */
/* loaded from: classes6.dex */
public final class C19167a implements InterfaceC20185a {

    /* renamed from: a */
    public final Context f55892a;

    /* renamed from: b */
    public final InterfaceC17503b f55893b;

    public C19167a(Context context, InterfaceC17503b interfaceC17503b) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f55892a = context;
        this.f55893b = interfaceC17503b;
    }

    @Override // pg0.InterfaceC20185a
    public final String get() {
        String string;
        try {
            InterfaceC17503b interfaceC17503b = this.f55893b;
            if (interfaceC17503b != null) {
                interfaceC17503b.mo52120d("IDV2Provider", "Try to read android_id");
            }
            Cursor cursorQuery = this.f55892a.getContentResolver().query(Uri.parse("content://com.google.android.gsf.gservices"), null, null, new String[]{"android_id"}, null);
            if (cursorQuery != null && (!cursorQuery.moveToFirst() || cursorQuery.getColumnCount() < 2)) {
                if (!cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                InterfaceC17503b interfaceC17503b2 = this.f55893b;
                if (interfaceC17503b2 != null) {
                    interfaceC17503b2.mo52121e("IDV2Provider", "Failed to read android_id; Cursor is closed");
                }
                return null;
            }
            if (cursorQuery == null) {
                return null;
            }
            try {
                try {
                    string = cursorQuery.getString(1);
                } catch (Exception e11) {
                    InterfaceC17503b interfaceC17503b3 = this.f55893b;
                    if (interfaceC17503b3 != null) {
                        interfaceC17503b3.mo52122e("IDV2Provider", "Failed to read android_id", e11);
                    }
                    string = null;
                }
                CloseableKt.closeFinally(cursorQuery, null);
                return string;
            } finally {
            }
        } catch (Exception e12) {
            InterfaceC17503b interfaceC17503b4 = this.f55893b;
            if (interfaceC17503b4 != null) {
                interfaceC17503b4.mo52122e("IDV2Provider", "Failed to read android_id", e12);
            }
            return null;
        }
    }
}
