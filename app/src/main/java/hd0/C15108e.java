package hd0;

import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import kotlin.jvm.internal.Intrinsics;
import m90.InterfaceC19066e;

/* renamed from: hd0.e */
/* loaded from: classes6.dex */
public final class C15108e implements InterfaceC19066e {

    /* renamed from: a */
    public final AEVideoPlayerView f44708a;

    /* renamed from: b */
    public final AEDetailVideoControllerView f44709b;

    public C15108e(AEVideoPlayerView video, AEDetailVideoControllerView controller) {
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.f44708a = video;
        this.f44709b = controller;
    }

    @Override // m90.InterfaceC19066e
    public void pause() throws IllegalStateException {
        this.f44708a.pause();
    }

    @Override // m90.InterfaceC19066e
    public void play() {
        this.f44709b.m29576s();
    }
}
