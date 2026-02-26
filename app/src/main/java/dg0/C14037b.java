package dg0;

import java.util.Arrays;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: dg0.b */
/* loaded from: classes6.dex */
public class C14037b implements Gsonable {
    private String[] call_fragment_template;

    /* renamed from: a */
    public final String[] m49639a() {
        return this.call_fragment_template;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14037b) {
            return Arrays.equals(this.call_fragment_template, ((C14037b) obj).call_fragment_template);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.call_fragment_template);
    }
}
