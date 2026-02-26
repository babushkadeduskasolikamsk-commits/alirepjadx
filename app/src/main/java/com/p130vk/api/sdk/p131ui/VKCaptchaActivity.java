package com.p130vk.api.sdk.p131ui;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.p125uc.webview.export.extension.UCCore;
import com.p130vk.api.sdk.AbstractC13306c;
import com.p130vk.api.sdk.VKScheduler;
import com.p130vk.api.sdk.p131ui.VKCaptchaActivity;
import com.p130vk.api.sdk.utils.C13371h;
import com.p130vk.api.sdk.utils.C13373j;
import com.p130vk.api.sdk.utils.VKUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m57991d2 = {"Lcom/vk/api/sdk/ui/VKCaptchaActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "onDestroy", "k", "Landroid/graphics/Bitmap;", "bitmap", "i", "(Landroid/graphics/Bitmap;)V", "h", "g", "Landroid/widget/EditText;", "a", "Landroid/widget/EditText;", "input", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "image", "Landroid/widget/ProgressBar;", "c", "Landroid/widget/ProgressBar;", UCCore.EVENT_PROGRESS, "d", "core_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class VKCaptchaActivity extends Activity {

    /* renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static String f39775e;

    /* renamed from: a, reason: from kotlin metadata */
    public EditText input;

    /* renamed from: b, reason: from kotlin metadata */
    public ImageView image;

    /* renamed from: c, reason: from kotlin metadata */
    public ProgressBar progress;

    /* renamed from: com.vk.api.sdk.ui.VKCaptchaActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static final void m47705d(Context context, String img) {
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(img, "$img");
            Intent intentPutExtra = new Intent(context, (Class<?>) VKCaptchaActivity.class).addFlags(268435456).putExtra("key_url", img);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent(context, VKCaptch…  .putExtra(KEY_URL, img)");
            context.startActivity(intentPutExtra);
        }

        /* renamed from: b */
        public final String m47706b() {
            return VKCaptchaActivity.f39775e;
        }

        /* renamed from: c */
        public final void m47707c(final Context context, final String img) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(img, "img");
            VKScheduler.m47510e(new Runnable() { // from class: g60.f
                @Override // java.lang.Runnable
                public final void run() {
                    VKCaptchaActivity.Companion.m47705d(context, img);
                }
            }, 0L, 2, null);
        }

        public Companion() {
        }
    }

    /* renamed from: j */
    public static final void m47695j(VKCaptchaActivity this$0, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        ImageView imageView = this$0.image;
        ProgressBar progressBar = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("image");
            imageView = null;
        }
        imageView.setImageBitmap(bitmap);
        ProgressBar progressBar2 = this$0.progress;
        if (progressBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(UCCore.EVENT_PROGRESS);
        } else {
            progressBar = progressBar2;
        }
        progressBar.setVisibility(8);
    }

    /* renamed from: l */
    public static final void m47696l(String url, VKCaptchaActivity this$0) throws Throwable {
        Intrinsics.checkNotNullParameter(url, "$url");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        byte[] bArrM47792a = C13371h.f39820a.m47792a(url);
        if (bArrM47792a == null) {
            return;
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM47792a, 0, bArrM47792a.length);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray, "decodeByteArray(data, 0, data.size)");
        this$0.m47702i(bitmapDecodeByteArray);
    }

    /* renamed from: m */
    public static final void m47697m(VKCaptchaActivity this$0, DialogInterface dialogInterface, int i11) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m47701h();
    }

    /* renamed from: n */
    public static final void m47698n(VKCaptchaActivity this$0, DialogInterface dialogInterface, int i11) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m47700g();
    }

    /* renamed from: o */
    public static final void m47699o(VKCaptchaActivity this$0, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m47700g();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    /* renamed from: g */
    public final void m47700g() {
        f39775e = null;
        C13373j.f39822a.m47794b();
        setResult(0);
        finish();
    }

    /* renamed from: h */
    public final void m47701h() {
        EditText editText = this.input;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("input");
            editText = null;
        }
        f39775e = editText.getText().toString();
        C13373j.f39822a.m47794b();
        finish();
    }

    /* renamed from: i */
    public final void m47702i(final Bitmap bitmap) {
        VKScheduler.m47510e(new Runnable() { // from class: g60.e
            @Override // java.lang.Runnable
            public final void run() {
                VKCaptchaActivity.m47695j(this.f43659a, bitmap);
            }
        }, 0L, 2, null);
    }

    /* renamed from: k */
    public final void m47703k() {
        final String stringExtra = getIntent().getStringExtra("key_url");
        if (stringExtra == null) {
            return;
        }
        VKScheduler.f39631a.m47512c().submit(new Runnable() { // from class: g60.d
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                VKCaptchaActivity.m47696l(stringExtra, this);
            }
        });
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(0, 0);
        setContentView(new FrameLayout(this));
        LinearLayout linearLayout = new LinearLayout(this);
        VKUtils vKUtils = VKUtils.f39800a;
        int iM47765c = vKUtils.m47765c(12);
        int iMax = (int) (Math.max(1.0f, vKUtils.m47764b()) * 130.0f);
        int iMax2 = (int) (Math.max(1.0f, vKUtils.m47764b()) * 50.0f);
        linearLayout.setPadding(iM47765c, iM47765c, iM47765c, iM47765c);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        FrameLayout frameLayout = new FrameLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iMax, iMax2);
        layoutParams.bottomMargin = iM47765c;
        frameLayout.setLayoutParams(layoutParams);
        this.progress = new ProgressBar(this);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        ProgressBar progressBar = this.progress;
        EditText editText = null;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException(UCCore.EVENT_PROGRESS);
            progressBar = null;
        }
        progressBar.setLayoutParams(layoutParams2);
        ProgressBar progressBar2 = this.progress;
        if (progressBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(UCCore.EVENT_PROGRESS);
            progressBar2 = null;
        }
        frameLayout.addView(progressBar2);
        this.image = new ImageView(this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 17;
        ImageView imageView = this.image;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("image");
            imageView = null;
        }
        imageView.setLayoutParams(layoutParams3);
        ImageView imageView2 = this.image;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("image");
            imageView2 = null;
        }
        frameLayout.addView(imageView2);
        linearLayout.addView(frameLayout);
        EditText editText2 = new EditText(this);
        this.input = editText2;
        editText2.setInputType(176);
        EditText editText3 = this.input;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("input");
            editText3 = null;
        }
        editText3.setSingleLine(true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iMax, -2);
        EditText editText4 = this.input;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("input");
            editText4 = null;
        }
        editText4.setLayoutParams(layoutParams4);
        View view = this.input;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("input");
            view = null;
        }
        linearLayout.addView(view);
        new AlertDialog.Builder(this, 5).setView(linearLayout).setTitle(AbstractC13306c.f39638a).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: g60.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                VKCaptchaActivity.m47697m(this.f43654a, dialogInterface, i11);
            }
        }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: g60.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                VKCaptchaActivity.m47698n(this.f43655a, dialogInterface, i11);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: g60.c
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                VKCaptchaActivity.m47699o(this.f43656a, dialogInterface);
            }
        }).show();
        EditText editText5 = this.input;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("input");
        } else {
            editText = editText5;
        }
        editText.requestFocus();
        m47703k();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        C13373j.f39822a.m47794b();
        super.onDestroy();
    }
}
