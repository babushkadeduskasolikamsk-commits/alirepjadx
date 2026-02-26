package h90;

import android.media.MediaPlayer;
import android.widget.VideoView;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import fusion.biz.video.C14571a;
import kotlin.jvm.internal.Intrinsics;
import uy.C22297a;
import uy.InterfaceC22299c;

/* renamed from: h90.d */
/* loaded from: classes3.dex */
public final class C15073d extends ViewRendering {

    /* renamed from: d */
    public static final C15073d f44614d = new C15073d();

    /* renamed from: T */
    public static final boolean m52654T(VideoView view, MediaPlayer mediaPlayer, int i11, int i12) {
        Intrinsics.checkNotNullParameter(view, "$view");
        if (i11 != 3) {
            return true;
        }
        view.setBackgroundColor(0);
        return false;
    }

    /* renamed from: U */
    public static final void m52655U(MediaPlayer mediaPlayer) {
        mediaPlayer.setLooping(true);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public VideoView mo22295B(FusionView fusionView, C14571a node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        return new VideoView(fusionView.getContext());
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public void mo32580V(final VideoView view, C14571a node, FusionView fusionView) {
        String str;
        InterfaceC22299c interfaceC22299cM71148b;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        if (!node.m51184B().mo33159c() || (str = (String) node.m51184B().getValue()) == null) {
            return;
        }
        C22297a c22297aM33359g = node.m33359g();
        Long lValueOf = (c22297aM33359g == null || (interfaceC22299cM71148b = c22297aM33359g.m71148b()) == null) ? null : Long.valueOf(interfaceC22299cM71148b.mo71154a());
        if (lValueOf != null) {
            view.setBackgroundColor((int) lValueOf.longValue());
            view.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: h90.b
                @Override // android.media.MediaPlayer.OnInfoListener
                public final boolean onInfo(MediaPlayer mediaPlayer, int i11, int i12) {
                    return C15073d.m52654T(view, mediaPlayer, i11, i12);
                }
            });
        }
        view.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: h90.c
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                C15073d.m52655U(mediaPlayer);
            }
        });
        view.setVideoPath(str);
        view.start();
    }
}
