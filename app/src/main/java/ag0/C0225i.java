package ag0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: ag0.i */
/* loaded from: classes6.dex */
public class C0225i implements Gsonable, InterfaceC0230n {

    /* renamed from: a */
    public transient String f557a;
    private String data;
    private String tag;

    private C0225i() {
        this.data = null;
    }

    /* renamed from: a */
    public final String m724a() {
        return this.data;
    }

    @Override // ag0.InterfaceC0230n
    public final String getId() {
        if (this.tag == null) {
            return this.data;
        }
        if (this.f557a == null) {
            this.f557a = this.data + this.tag;
        }
        return this.f557a;
    }

    public C0225i(@NonNull String str, @Nullable String str2) {
        this.data = str;
        this.tag = str2;
    }
}
