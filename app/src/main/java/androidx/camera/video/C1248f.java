package androidx.camera.video;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.video.StreamInfo;

/* renamed from: androidx.camera.video.f */
/* loaded from: classes3.dex */
public final class C1248f extends StreamInfo {

    /* renamed from: d */
    public final int f4335d;

    /* renamed from: e */
    public final StreamInfo.StreamState f4336e;

    /* renamed from: f */
    public final SurfaceRequest.AbstractC0953f f4337f;

    public C1248f(int i11, StreamInfo.StreamState streamState, SurfaceRequest.AbstractC0953f abstractC0953f) {
        this.f4335d = i11;
        if (streamState == null) {
            throw new NullPointerException("Null streamState");
        }
        this.f4336e = streamState;
        this.f4337f = abstractC0953f;
    }

    @Override // androidx.camera.video.StreamInfo
    /* renamed from: a */
    public int mo4928a() {
        return this.f4335d;
    }

    @Override // androidx.camera.video.StreamInfo
    /* renamed from: b */
    public SurfaceRequest.AbstractC0953f mo4929b() {
        return this.f4337f;
    }

    @Override // androidx.camera.video.StreamInfo
    /* renamed from: c */
    public StreamInfo.StreamState mo4930c() {
        return this.f4336e;
    }

    public boolean equals(Object obj) {
        SurfaceRequest.AbstractC0953f abstractC0953f;
        if (obj == this) {
            return true;
        }
        if (obj instanceof StreamInfo) {
            StreamInfo streamInfo = (StreamInfo) obj;
            if (this.f4335d == streamInfo.mo4928a() && this.f4336e.equals(streamInfo.mo4930c()) && ((abstractC0953f = this.f4337f) != null ? abstractC0953f.equals(streamInfo.mo4929b()) : streamInfo.mo4929b() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f4335d ^ 1000003) * 1000003) ^ this.f4336e.hashCode()) * 1000003;
        SurfaceRequest.AbstractC0953f abstractC0953f = this.f4337f;
        return iHashCode ^ (abstractC0953f == null ? 0 : abstractC0953f.hashCode());
    }

    public String toString() {
        return "StreamInfo{id=" + this.f4335d + ", streamState=" + this.f4336e + ", inProgressTransformationInfo=" + this.f4337f + "}";
    }
}
