package androidx.camera.video;

import androidx.annotation.RestrictTo;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.C1068p0;
import androidx.camera.core.impl.InterfaceC1124w1;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public abstract class StreamInfo {

    /* renamed from: a */
    public static final StreamInfo f4286a = m4926d(0, StreamState.INACTIVE);

    /* renamed from: b */
    public static final Set f4287b = Collections.unmodifiableSet(new HashSet(Arrays.asList(0, -1)));

    /* renamed from: c */
    public static final InterfaceC1124w1 f4288c = C1068p0.m4233e(m4926d(0, StreamState.ACTIVE));

    @RestrictTo
    public enum StreamState {
        ACTIVE,
        INACTIVE
    }

    /* renamed from: d */
    public static StreamInfo m4926d(int i11, StreamState streamState) {
        return new C1248f(i11, streamState, null);
    }

    /* renamed from: e */
    public static StreamInfo m4927e(int i11, StreamState streamState, SurfaceRequest.AbstractC0953f abstractC0953f) {
        return new C1248f(i11, streamState, abstractC0953f);
    }

    /* renamed from: a */
    public abstract int mo4928a();

    /* renamed from: b */
    public abstract SurfaceRequest.AbstractC0953f mo4929b();

    /* renamed from: c */
    public abstract StreamState mo4930c();
}
