package com.aliexpress.aer.core.mediapicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.view.ComponentActivity;
import com.aliexpress.aer.core.mediapicker.model.GalleryInput;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import p365kj.AbstractC17781e;
import p393lj.C18940l;
import p649uj.AbstractC22255g;
import p818zj.C23423c;
import s30.C21415i;
import tj.C21883c;

/* loaded from: classes4.dex */
public abstract class ExtensionsKt {
    /* renamed from: c */
    public static final void m20346c(Context context, InterfaceC18448n0 scope, AbstractC18385i0 dispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        AbstractC18431j.m59116d(scope, dispatcher, null, new ExtensionsKt$clearTempMedia$1(context, null), 2, null);
    }

    /* renamed from: d */
    public static final C21883c m20347d(final InterfaceC4891d interfaceC4891d, final Context context, List mediaInputTypes, final boolean z11, final InterfaceC4890c interfaceC4890c) {
        Intrinsics.checkNotNullParameter(interfaceC4891d, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaInputTypes, "mediaInputTypes");
        C18940l c18940l = new C18940l(context);
        c18940l.setRightNavigationIcon(AbstractC17781e.f52827c);
        View viewInflate = LayoutInflater.from(context).inflate(AbstractC4934r.f17481e, (ViewGroup) null, false);
        boolean zMo20362e = interfaceC4891d.getMediaRequestLauncher().mo20362e(context, new GalleryInput(z11, false, mediaInputTypes, 2, null));
        View viewFindViewById = viewInflate.findViewById(AbstractC4933q.f17467f);
        Intrinsics.checkNotNull(viewFindViewById);
        AbstractC22255g.m70903c(viewFindViewById, zMo20362e);
        View viewFindViewById2 = viewInflate.findViewById(AbstractC4933q.f17465d);
        C21883c.a aVarM69926c = new C21883c.a().m69926c(c18940l);
        Intrinsics.checkNotNull(viewInflate);
        final C21883c c21883cM69924a = aVarM69926c.m69925b(viewInflate).m69924a();
        c18940l.setOnRightNavigationClick(c21883cM69924a.getClose());
        viewFindViewById.setOnClickListener(new View.OnClickListener(z11, interfaceC4890c, c21883cM69924a) { // from class: com.aliexpress.aer.core.mediapicker.a

            /* renamed from: b */
            public final /* synthetic */ boolean f17402b;

            /* renamed from: c */
            public final /* synthetic */ C21883c f17403c;

            {
                this.f17403c = c21883cM69924a;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExtensionsKt.m20349f(this.f17401a, this.f17402b, null, this.f17403c, view);
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener(context, interfaceC4890c, c21883cM69924a) { // from class: com.aliexpress.aer.core.mediapicker.b

            /* renamed from: b */
            public final /* synthetic */ Context f17405b;

            /* renamed from: c */
            public final /* synthetic */ C21883c f17406c;

            {
                this.f17406c = c21883cM69924a;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExtensionsKt.m20350g(this.f17404a, this.f17405b, null, this.f17406c, view);
            }
        });
        return c21883cM69924a;
    }

    /* renamed from: e */
    public static /* synthetic */ C21883c m20348e(InterfaceC4891d interfaceC4891d, Context context, List list, boolean z11, InterfaceC4890c interfaceC4890c, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        if ((i11 & 8) != 0) {
            interfaceC4890c = null;
        }
        return m20347d(interfaceC4891d, context, list, z11, interfaceC4890c);
    }

    /* renamed from: f */
    public static final void m20349f(InterfaceC4891d interfaceC4891d, boolean z11, InterfaceC4890c interfaceC4890c, C21883c c21883c, View view) {
        interfaceC4891d.getMediaRequestLauncher().mo20358a(new GalleryInput(z11, false, null, 6, null));
        if (interfaceC4890c != null) {
            interfaceC4890c.m20355a();
        }
        c21883c.getClose().invoke();
    }

    /* renamed from: g */
    public static final void m20350g(InterfaceC4891d interfaceC4891d, Context context, InterfaceC4890c interfaceC4890c, C21883c c21883c, View view) {
        try {
            try {
                interfaceC4891d.getMediaRequestLauncher().mo20359b();
            } catch (Exception e11) {
                C23423c.f69808a.m74139c(context, AbstractC4935s.f17482a, true);
                C21415i.m68740b().m68743e(new CameraLaunchException(e11));
                if (interfaceC4890c != null) {
                }
            }
        } finally {
            if (interfaceC4890c != null) {
                interfaceC4890c.m20356b();
            }
            c21883c.getClose().invoke();
        }
    }

    /* renamed from: h */
    public static final void m20351h(InterfaceC4891d interfaceC4891d, Context context) {
        Intrinsics.checkNotNullParameter(interfaceC4891d, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            interfaceC4891d.getMediaRequestLauncher().mo20359b();
        } catch (Exception e11) {
            C23423c.f69808a.m74139c(context, AbstractC4935s.f17482a, true);
            C21415i.m68740b().m68743e(new CameraLaunchException(e11));
        }
    }

    /* renamed from: i */
    public static final void m20352i(InterfaceC4891d interfaceC4891d, boolean z11) {
        Intrinsics.checkNotNullParameter(interfaceC4891d, "<this>");
        interfaceC4891d.getMediaRequestLauncher().mo20358a(new GalleryInput(z11, false, null, 6, null));
    }

    /* renamed from: j */
    public static final InterfaceC4892e m20353j(ComponentActivity componentActivity, InterfaceC4902o listener) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new C4900m(new C4938v(componentActivity), listener);
    }

    /* renamed from: k */
    public static final InterfaceC4892e m20354k(Fragment fragment, InterfaceC4902o listener) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new C4900m(new C4938v(fragment), listener);
    }
}
