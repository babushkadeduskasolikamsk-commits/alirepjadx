package coil.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import okio.AbstractC19801k;
import okio.C19778c0;

/* renamed from: coil.util.e */
/* loaded from: classes3.dex */
public abstract class AbstractC3821e {
    /* renamed from: a */
    public static final void m16519a(AbstractC19801k abstractC19801k, C19778c0 c19778c0) throws IOException {
        if (abstractC19801k.m63969j(c19778c0)) {
            return;
        }
        AbstractC3826j.m16532c(abstractC19801k.m63972r(c19778c0));
    }

    /* renamed from: b */
    public static final void m16520b(AbstractC19801k abstractC19801k, C19778c0 c19778c0) throws IOException {
        try {
            IOException iOException = null;
            for (C19778c0 c19778c02 : abstractC19801k.mo63887k(c19778c0)) {
                try {
                    if (abstractC19801k.m63970m(c19778c02).m63962f()) {
                        m16520b(abstractC19801k, c19778c02);
                    }
                    abstractC19801k.m63968h(c19778c02);
                } catch (IOException e11) {
                    if (iOException == null) {
                        iOException = e11;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }
}
