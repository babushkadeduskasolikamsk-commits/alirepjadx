package dg0;

import androidx.annotation.Nullable;
import cg0.AbstractC3686a;
import ru.mail.libverify.api.common.DetailStatus;
import ru.mail.libverify.api.common.Status;

/* renamed from: dg0.c */
/* loaded from: classes6.dex */
public class C14038c extends AbstractC3686a {
    private String description;
    private DetailStatus detail_status;

    @Nullable
    private Long server_timestamp;
    private Status status;

    /* renamed from: g */
    public final String m49640g() {
        return this.description;
    }

    /* renamed from: h */
    public final DetailStatus m49641h() {
        if (this.detail_status == null) {
            this.detail_status = DetailStatus.UNKNOWN;
        }
        DetailStatus detailStatus = this.detail_status;
        return (detailStatus == DetailStatus.UNSUPPORTED_ROUTES && this.status == Status.ERROR) ? DetailStatus.UNKNOWN : detailStatus;
    }

    /* renamed from: i */
    public final Long m49642i() {
        return this.server_timestamp;
    }

    /* renamed from: j */
    public Status mo49643j() {
        if (this.status == null) {
            this.status = Status.UNKNOWN;
        }
        return (this.detail_status == DetailStatus.UNSUPPORTED_ROUTES && this.status == Status.ERROR) ? Status.UNSUPPORTED_NUMBER : this.status;
    }

    public String toString() {
        return "ClientApiResponseBase{status=" + this.status + ", description='" + this.description + "', detail_status='" + this.detail_status + "'}";
    }
}
