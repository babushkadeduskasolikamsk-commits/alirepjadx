package com.alibaba.aliexpress.featuremanager;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.alibaba.aliexpress.featuremanager.C4048c;
import com.alibaba.aliexpress.featuremanager.FeatureManager;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.nav.Nav;
import com.taobao.agoo.control.data.BaseDO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J)\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010-\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, m57991d2 = {"Lcom/alibaba/aliexpress/featuremanager/FeatureLoadingActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "", "feature", "", "K2", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "needTrack", "()Z", "getPage", "()Ljava/lang/String;", "getSPM_B", "", "requestCode", BaseDO.JSON_ERRORCODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "finish", "Lcom/alibaba/aliexpress/featuremanager/FeatureManager;", "p0", "Lcom/alibaba/aliexpress/featuremanager/FeatureManager;", "manager", "Lcom/alibaba/aliexpress/featuremanager/PageInstallPresenter;", "q0", "Lcom/alibaba/aliexpress/featuremanager/PageInstallPresenter;", "featureInstallPresenter", "r0", "Landroid/content/Intent;", "targetIntent", "s0", "Ljava/lang/String;", "targetCommandUrl", "t0", "featureName", "u0", "Z", "installed", "v0", "a", "feature-manager_release"}, m57992k = 1, m57993mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class FeatureLoadingActivity extends AEBasicActivity {

    /* renamed from: v0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: p0, reason: from kotlin metadata */
    public final FeatureManager manager = FeatureManager.C4038a.m16901b(FeatureManager.f13703h, this, false, 2, null);

    /* renamed from: q0, reason: from kotlin metadata */
    public PageInstallPresenter featureInstallPresenter;

    /* renamed from: r0, reason: from kotlin metadata */
    public Intent targetIntent;

    /* renamed from: s0, reason: from kotlin metadata */
    public String targetCommandUrl;

    /* renamed from: t0, reason: from kotlin metadata */
    public String featureName;

    /* renamed from: u0, reason: from kotlin metadata */
    public boolean installed;

    /* renamed from: com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        /* renamed from: a */
        public final boolean m16879a(Context context, String command, String url) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(command, "command");
            Intrinsics.checkParameterIsNotNull(url, "url");
            FeatureManager featureManagerM16901b = FeatureManager.C4038a.m16901b(FeatureManager.f13703h, context, false, 2, null);
            featureManagerM16901b.m16894n(command);
            featureManagerM16901b.m16894n(command);
            return false;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity$b */
    public static final class ViewOnClickListenerC4037b implements View.OnClickListener {
        public ViewOnClickListenerC4037b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FeatureLoadingActivity.this.finish();
        }
    }

    /* renamed from: K2 */
    private final void m16877K2(String feature) {
        this.featureName = feature;
        setContentView(AbstractC4051f.f13763a);
        this.manager.m16895o(feature);
        setTitle(getString(AbstractC4052g.f13765b));
        View viewFindViewById = findViewById(AbstractC4050e.f13762e);
        if (!(viewFindViewById instanceof Toolbar)) {
            viewFindViewById = null;
        }
        Toolbar toolbar = (Toolbar) viewFindViewById;
        if (toolbar != null) {
            mo1344e2(toolbar);
            toolbar.setNavigationIcon(AbstractC4049d.f13757a);
            toolbar.setNavigationOnClickListener(new ViewOnClickListenerC4037b());
        }
        this.featureInstallPresenter = new PageInstallPresenter(this, 1, new Function1<C4048c, Unit>() { // from class: com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity$init$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C4048c c4048c) {
                invoke2(c4048c);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C4048c it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                if (it.m16920c() == 0) {
                    this.this$0.installed = true;
                    this.this$0.finish();
                }
            }
        });
        FeatureManager featureManager = this.manager;
        C4048c.a aVarM16930a = C4048c.f13742j.m16938a().m16930a(feature);
        PageInstallPresenter pageInstallPresenter = this.featureInstallPresenter;
        if (pageInstallPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureInstallPresenter");
        }
        featureManager.m16892l(aVarM16930a.m16937h(pageInstallPresenter).m16931b());
    }

    /* renamed from: L2 */
    public static final boolean m16878L2(Context context, String str, String str2) {
        return INSTANCE.m16879a(context, str, str2);
    }

    @Override // android.app.Activity
    public void finish() {
        String str = this.featureName;
        if (str != null) {
            this.manager.m16900u(str, true, this.installed);
        }
        if (this.installed) {
            String str2 = this.featureName;
            if (str2 != null) {
                this.manager.m16895o(str2);
            }
            String str3 = this.targetCommandUrl;
            if (str3 != null) {
                Nav.m30740h(this).m30750D(str3);
            } else {
                Intent intent = this.targetIntent;
                if (intent != null) {
                    startActivity(intent);
                }
            }
        }
        super.finish();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "FeatureLoading";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        return "FeatureLoading";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != 1) {
            super.onActivityResult(requestCode, resultCode, data);
            return;
        }
        PageInstallPresenter pageInstallPresenter = this.featureInstallPresenter;
        if (pageInstallPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureInstallPresenter");
        }
        pageInstallPresenter.m16863i(resultCode, data);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("FeatureLoadingActivity.EXTRA_commandUrl");
            if (stringExtra == null) {
                Intent intent2 = new Intent(intent);
                intent2.setComponent((ComponentName) intent2.getParcelableExtra("FeatureLoadingActivity.EXTRA_target_component"));
                intent2.removeExtra("FeatureLoadingActivity.EXTRA_feature");
                intent2.removeExtra("FeatureLoadingActivity.EXTRA_target_component");
                this.targetIntent = intent2;
                stringExtra = null;
            }
            this.targetCommandUrl = stringExtra;
            String stringExtra2 = intent.getStringExtra("FeatureLoadingActivity.EXTRA_feature");
            if (stringExtra2 != null) {
                m16877K2(stringExtra2);
            } else {
                finish();
            }
        }
    }
}
