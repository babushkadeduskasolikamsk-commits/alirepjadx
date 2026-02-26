package dg0;

import androidx.annotation.NonNull;
import java.util.List;
import ru.mail.libverify.api.common.Status;
import ru.mail.libverify.p571g.C21127a;
import ru.mail.libverify.p577l.C21150f;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: dg0.e */
/* loaded from: classes6.dex */
public final class C14040e extends C14038c {
    private final List<a> items;

    /* renamed from: dg0.e$a */
    public static class a implements Gsonable {
        private C21150f fetcher_info;
        private String key;
        private String message;
        private C21127a server_info;
        private Status status;

        /* renamed from: b */
        public final C21150f m49650b() {
            return this.fetcher_info;
        }

        /* renamed from: c */
        public final String m49651c() {
            return this.key;
        }

        /* renamed from: d */
        public final String m49652d() {
            return this.message;
        }

        /* renamed from: e */
        public final C21127a m49653e() {
            return this.server_info;
        }
    }

    public C14040e(@NonNull List<a> list) {
        this.items = list;
    }

    @Override // dg0.C14038c
    /* renamed from: j */
    public final Status mo49643j() {
        Status status;
        for (a aVar : this.items) {
            if (aVar != null && (status = aVar.status) != Status.OK) {
                return status;
            }
        }
        return Status.OK;
    }

    /* renamed from: k */
    public final List m49648k() {
        return this.items;
    }
}
