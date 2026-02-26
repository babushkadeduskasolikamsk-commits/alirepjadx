package com.twitter.sdk.android.core.identity;

import a60.AbstractC0127b;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import com.twitter.sdk.android.core.AbstractC13014a;
import com.twitter.sdk.android.core.AbstractC13021h;
import com.twitter.sdk.android.core.AbstractC13022i;
import com.twitter.sdk.android.core.AbstractC13041j;
import com.twitter.sdk.android.core.AbstractC13044m;
import com.twitter.sdk.android.core.C13051p;
import com.twitter.sdk.android.core.C13056u;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public class TwitterLoginButton extends Button {

    /* renamed from: a */
    public final WeakReference f38616a;

    /* renamed from: b */
    public volatile C13032h f38617b;

    /* renamed from: c */
    public View.OnClickListener f38618c;

    /* renamed from: d */
    public AbstractC13014a f38619d;

    /* renamed from: com.twitter.sdk.android.core.identity.TwitterLoginButton$b */
    public class ViewOnClickListenerC13024b implements View.OnClickListener {
        public ViewOnClickListenerC13024b() {
        }

        /* renamed from: a */
        public final void m46693a(Activity activity) {
            if (activity == null || activity.isFinishing()) {
                AbstractC0127b.m457d("Twitter", "TwitterLoginButton requires an activity. Override getActivity to provide the activity for this button.");
            }
        }

        /* renamed from: b */
        public final void m46694b(AbstractC13014a abstractC13014a) {
            if (abstractC13014a == null) {
                AbstractC0127b.m457d("Twitter", "Callback must not be null, did you call setCallback?");
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m46694b(TwitterLoginButton.this.f38619d);
            m46693a((Activity) TwitterLoginButton.this.f38616a.get());
            TwitterLoginButton.this.getTwitterAuthClient().m46723a((Activity) TwitterLoginButton.this.f38616a.get(), TwitterLoginButton.this.f38619d);
            View.OnClickListener onClickListener = TwitterLoginButton.this.f38618c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public TwitterLoginButton(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, null);
    }

    /* renamed from: a */
    public final void m46691a() {
        if (isInEditMode()) {
            return;
        }
        try {
            C13056u.m46791k();
        } catch (IllegalStateException e11) {
            C13051p.m46776g().mo46668e("Twitter", e11.getMessage());
            setEnabled(false);
        }
    }

    /* renamed from: b */
    public final void m46692b() {
        Resources resources = getResources();
        super.setCompoundDrawablesWithIntrinsicBounds(resources.getDrawable(AbstractC13041j.f38667a), (Drawable) null, (Drawable) null, (Drawable) null);
        super.setCompoundDrawablePadding(resources.getDimensionPixelSize(AbstractC13022i.f38609a));
        super.setText(AbstractC13044m.f38672a);
        super.setTextColor(resources.getColor(AbstractC13021h.f38608a));
        super.setTextSize(0, resources.getDimensionPixelSize(AbstractC13022i.f38612d));
        super.setTypeface(Typeface.DEFAULT_BOLD);
        super.setPadding(resources.getDimensionPixelSize(AbstractC13022i.f38610b), 0, resources.getDimensionPixelSize(AbstractC13022i.f38611c), 0);
        super.setBackgroundResource(AbstractC13041j.f38668b);
        super.setOnClickListener(new ViewOnClickListenerC13024b());
        super.setAllCaps(false);
    }

    public Activity getActivity() {
        if ((getContext() instanceof ContextThemeWrapper) && (((ContextThemeWrapper) getContext()).getBaseContext() instanceof Activity)) {
            return (Activity) ((ContextThemeWrapper) getContext()).getBaseContext();
        }
        if (getContext() instanceof Activity) {
            return (Activity) getContext();
        }
        if (isInEditMode()) {
            return null;
        }
        throw new IllegalStateException("TwitterLoginButton requires an activity. Override getActivity to provide the activity for this button.");
    }

    public AbstractC13014a getCallback() {
        return this.f38619d;
    }

    public C13032h getTwitterAuthClient() {
        if (this.f38617b == null) {
            synchronized (TwitterLoginButton.class) {
                try {
                    if (this.f38617b == null) {
                        this.f38617b = new C13032h();
                    }
                } finally {
                }
            }
        }
        return this.f38617b;
    }

    public void setCallback(AbstractC13014a abstractC13014a) {
        if (abstractC13014a == null) {
            throw new IllegalArgumentException("Callback cannot be null");
        }
        this.f38619d = abstractC13014a;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f38618c = onClickListener;
    }

    public TwitterLoginButton(Context context, AttributeSet attributeSet, int i11, C13032h c13032h) {
        super(context, attributeSet, i11);
        this.f38616a = new WeakReference(getActivity());
        this.f38617b = c13032h;
        m46692b();
        m46691a();
    }
}
