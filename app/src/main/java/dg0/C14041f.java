package dg0;

import p315j$.util.Objects;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: dg0.f */
/* loaded from: classes6.dex */
public class C14041f implements Gsonable {
    private String device_id;
    private String system_id;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14041f)) {
            return false;
        }
        C14041f c14041f = (C14041f) obj;
        return Objects.equals(this.device_id, c14041f.device_id) && Objects.equals(this.system_id, c14041f.system_id);
    }

    public final int hashCode() {
        return Objects.hash(this.device_id, this.system_id);
    }
}
