package hd0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import com.aliexpress.service.utils.AbstractC8182a;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import dk.C14059a;
import gq.AbstractC14943b;
import gq.AbstractC14944c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import l90.C18902f;
import m90.C19065d;

/* renamed from: hd0.d */
/* loaded from: classes3.dex */
public final class C15107d extends ViewRendering {

    /* renamed from: d */
    public static final C15107d f44704d = new C15107d();

    /* renamed from: U */
    public static final Unit m52798U(C18902f c18902f, AEVideoPlayerView aEVideoPlayerView) {
        c18902f.m60756B(aEVideoPlayerView.isPlaying(), aEVideoPlayerView.getCurrentPosition() / 1000, aEVideoPlayerView.getMMute());
        return Unit.INSTANCE;
    }

    /* renamed from: V */
    public static final Unit m52799V(AEVideoPlayerView aEVideoPlayerView, C18902f c18902f) {
        c18902f.m60758D(f44704d.m52801S(aEVideoPlayerView) / 1000);
        return Unit.INSTANCE;
    }

    /* renamed from: W */
    public static final Unit m52800W(C18902f c18902f, AEVideoPlayerView aEVideoPlayerView) {
        c18902f.m60757C(aEVideoPlayerView.getMMute(), aEVideoPlayerView.getCurrentPosition() / 1000);
        return Unit.INSTANCE;
    }

    /* renamed from: S */
    public final long m52801S(AEVideoPlayerView aEVideoPlayerView) {
        long currentPosition = aEVideoPlayerView.getCurrentPosition();
        long skipToPosition = aEVideoPlayerView.getSkipToPosition();
        return (currentPosition != 0 || skipToPosition == 0) ? currentPosition : skipToPosition;
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public AEVideoPlayerView mo22295B(FusionView fusionView, final C18902f node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        View viewInflate = LayoutInflater.from(fusionView.getContext()).inflate(AbstractC14944c.f44178e, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.aliexpress.component.media.video.AEVideoPlayerView");
        final AEVideoPlayerView aEVideoPlayerView = (AEVideoPlayerView) viewInflate;
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AEDetailVideoControllerView aEDetailVideoControllerView = new AEDetailVideoControllerView(context);
        Boolean bool = (Boolean) node.m60762H().getValue();
        if (bool != null) {
            aEDetailVideoControllerView.setDisableFullScreen(bool.booleanValue());
        }
        aEDetailVideoControllerView.setVisibility(0);
        aEVideoPlayerView.setMController(aEDetailVideoControllerView);
        aEVideoPlayerView.setEnterFullScreen(new Function0() { // from class: hd0.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C15107d.m52798U(node, aEVideoPlayerView);
            }
        });
        aEVideoPlayerView.setOnPause(new Function0() { // from class: hd0.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C15107d.m52799V(aEVideoPlayerView, node);
            }
        });
        aEVideoPlayerView.setStateController(new C19065d(new C15108e(aEVideoPlayerView, aEDetailVideoControllerView)));
        aEDetailVideoControllerView.setOnMuteButtonTap(new Function0() { // from class: hd0.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C15107d.m52800W(node, aEVideoPlayerView);
            }
        });
        String str = (String) node.m60761G().getValue();
        if (str != null) {
            aEVideoPlayerView.m29532N(str, null);
        }
        String str2 = (String) node.m60760F().getValue();
        if (str2 != null) {
            f44704d.m52803X(aEVideoPlayerView, str2);
        }
        Context context2 = aEVideoPlayerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (m52804Y(aEVideoPlayerView, context2)) {
            Double d11 = (Double) node.m60759E().getValue();
            aEVideoPlayerView.m29533O((long) ((d11 != null ? d11.doubleValue() : 0.0d) * 1000));
        }
        return aEVideoPlayerView;
    }

    /* renamed from: X */
    public final void m52803X(View view, String str) {
        RemoteImageViewExt remoteImageViewExt = (RemoteImageViewExt) view.findViewById(AbstractC14943b.f44169v);
        remoteImageViewExt.m17339n(false);
        remoteImageViewExt.setScaleType(ImageView.ScaleType.FIT_CENTER);
        remoteImageViewExt.m17335j(str);
    }

    /* renamed from: Y */
    public final boolean m52804Y(AEVideoPlayerView aEVideoPlayerView, Context context) {
        return C14059a.m49704b().m49706a("setting_switch_play_video", false) && aEVideoPlayerView.mo29544m() && AbstractC8182a.m30819B(context);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void mo32580V(AEVideoPlayerView view, C18902f node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        if (ViewCompat.m7254c0(view)) {
            C19065d stateController = view.getStateController();
            if (stateController != null) {
                node.m33354a(stateController);
            }
        } else {
            view.addOnAttachStateChangeListener(new a(view, view, node));
        }
        Boolean bool = (Boolean) node.m60763I().getValue();
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            AEBaseVideoControllerView mController = view.getMController();
            if (mController != null) {
                mController.setMute(zBooleanValue);
            }
        }
        Double d11 = (Double) node.m60759E().getValue();
        if (d11 != null) {
            view.setSkipToPosition((long) (d11.doubleValue() * 1000));
        }
        super.mo32580V(view, node, fusionView);
    }

    /* renamed from: hd0.d$a */
    /* loaded from: classes6.dex */
    public static final class a implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f44705a;

        /* renamed from: b */
        public final /* synthetic */ AEVideoPlayerView f44706b;

        /* renamed from: c */
        public final /* synthetic */ C18902f f44707c;

        public a(View view, AEVideoPlayerView aEVideoPlayerView, C18902f c18902f) {
            this.f44705a = view;
            this.f44706b = aEVideoPlayerView;
            this.f44707c = c18902f;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f44705a.removeOnAttachStateChangeListener(this);
            C19065d stateController = this.f44706b.getStateController();
            if (stateController != null) {
                this.f44707c.m33354a(stateController);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
