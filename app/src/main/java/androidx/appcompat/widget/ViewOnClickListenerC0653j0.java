package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import p145d3.AbstractC13960c;
import p315j$.util.Objects;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18820f;

/* renamed from: androidx.appcompat.widget.j0 */
/* loaded from: classes3.dex */
public class ViewOnClickListenerC0653j0 extends AbstractC13960c implements View.OnClickListener {

    /* renamed from: l */
    public final SearchView f2377l;

    /* renamed from: m */
    public final SearchableInfo f2378m;

    /* renamed from: n */
    public final Context f2379n;

    /* renamed from: o */
    public final WeakHashMap f2380o;

    /* renamed from: p */
    public final int f2381p;

    /* renamed from: q */
    public boolean f2382q;

    /* renamed from: r */
    public int f2383r;

    /* renamed from: s */
    public ColorStateList f2384s;

    /* renamed from: t */
    public int f2385t;

    /* renamed from: u */
    public int f2386u;

    /* renamed from: v */
    public int f2387v;

    /* renamed from: w */
    public int f2388w;

    /* renamed from: x */
    public int f2389x;

    /* renamed from: y */
    public int f2390y;

    /* renamed from: androidx.appcompat.widget.j0$a */
    public static final class a {

        /* renamed from: a */
        public final TextView f2391a;

        /* renamed from: b */
        public final TextView f2392b;

        /* renamed from: c */
        public final ImageView f2393c;

        /* renamed from: d */
        public final ImageView f2394d;

        /* renamed from: e */
        public final ImageView f2395e;

        public a(View view) {
            this.f2391a = (TextView) view.findViewById(R.id.text1);
            this.f2392b = (TextView) view.findViewById(R.id.text2);
            this.f2393c = (ImageView) view.findViewById(R.id.icon1);
            this.f2394d = (ImageView) view.findViewById(R.id.icon2);
            this.f2395e = (ImageView) view.findViewById(AbstractC18820f.f54593s);
        }
    }

    public ViewOnClickListenerC0653j0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f2382q = false;
        this.f2383r = 1;
        this.f2385t = -1;
        this.f2386u = -1;
        this.f2387v = -1;
        this.f2388w = -1;
        this.f2389x = -1;
        this.f2390y = -1;
        this.f2377l = searchView;
        this.f2378m = searchableInfo;
        this.f2381p = searchView.getSuggestionCommitIconResId();
        this.f2379n = context;
        this.f2380o = weakHashMap;
    }

    /* renamed from: n */
    public static String m2284n(Cursor cursor, String str) {
        return m2285v(cursor, cursor.getColumnIndex(str));
    }

    /* renamed from: v */
    public static String m2285v(Cursor cursor, int i11) {
        if (i11 == -1) {
            return null;
        }
        try {
            return cursor.getString(i11);
        } catch (Exception e11) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e11);
            return null;
        }
    }

    /* renamed from: A */
    public final void m2286A(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // p145d3.AbstractC13958a, p145d3.C13959b.a
    /* renamed from: a */
    public void mo2287a(Cursor cursor) {
        if (this.f2382q) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.mo2287a(cursor);
            if (cursor != null) {
                this.f2385t = cursor.getColumnIndex("suggest_text_1");
                this.f2386u = cursor.getColumnIndex("suggest_text_2");
                this.f2387v = cursor.getColumnIndex("suggest_text_2_url");
                this.f2388w = cursor.getColumnIndex("suggest_icon_1");
                this.f2389x = cursor.getColumnIndex("suggest_icon_2");
                this.f2390y = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e11) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e11);
        }
    }

    @Override // p145d3.C13959b.a
    /* renamed from: b */
    public Cursor mo2288b(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f2377l.getVisibility() == 0 && this.f2377l.getWindowVisibility() == 0) {
            try {
                Cursor cursorM2301u = m2301u(this.f2378m, string, 50);
                if (cursorM2301u != null) {
                    cursorM2301u.getCount();
                    return cursorM2301u;
                }
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // p145d3.AbstractC13958a, p145d3.C13959b.a
    public CharSequence convertToString(Cursor cursor) {
        String strM2284n;
        String strM2284n2;
        if (cursor == null) {
            return null;
        }
        String strM2284n3 = m2284n(cursor, "suggest_intent_query");
        if (strM2284n3 != null) {
            return strM2284n3;
        }
        if (this.f2378m.shouldRewriteQueryFromData() && (strM2284n2 = m2284n(cursor, "suggest_intent_data")) != null) {
            return strM2284n2;
        }
        if (!this.f2378m.shouldRewriteQueryFromText() || (strM2284n = m2284n(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strM2284n;
    }

    @Override // p145d3.AbstractC13958a
    /* renamed from: d */
    public void mo2289d(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i11 = this.f2390y;
        int i12 = i11 != -1 ? cursor.getInt(i11) : 0;
        if (aVar.f2391a != null) {
            m2304y(aVar.f2391a, m2285v(cursor, this.f2385t));
        }
        if (aVar.f2392b != null) {
            String strM2285v = m2285v(cursor, this.f2387v);
            CharSequence charSequenceM2292k = strM2285v != null ? m2292k(strM2285v) : m2285v(cursor, this.f2386u);
            if (TextUtils.isEmpty(charSequenceM2292k)) {
                TextView textView = aVar.f2391a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f2391a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f2391a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f2391a.setMaxLines(1);
                }
            }
            m2304y(aVar.f2392b, charSequenceM2292k);
        }
        ImageView imageView = aVar.f2393c;
        if (imageView != null) {
            m2303x(imageView, m2299s(cursor), 4);
        }
        ImageView imageView2 = aVar.f2394d;
        if (imageView2 != null) {
            m2303x(imageView2, m2300t(cursor), 8);
        }
        int i13 = this.f2383r;
        if (i13 != 2 && (i13 != 1 || (i12 & 1) == 0)) {
            aVar.f2395e.setVisibility(8);
            return;
        }
        aVar.f2395e.setVisibility(0);
        aVar.f2395e.setTag(aVar.f2391a.getText());
        aVar.f2395e.setOnClickListener(this);
    }

    @Override // p145d3.AbstractC13960c, p145d3.AbstractC13958a
    /* renamed from: g */
    public View mo2290g(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewMo2290g = super.mo2290g(context, cursor, viewGroup);
        viewMo2290g.setTag(new a(viewMo2290g));
        ((ImageView) viewMo2290g.findViewById(AbstractC18820f.f54593s)).setImageResource(this.f2381p);
        return viewMo2290g;
    }

    @Override // p145d3.AbstractC13958a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i11, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i11, view, viewGroup);
        } catch (RuntimeException e11) {
            View viewMo49430f = mo49430f(this.f2379n, mo49428c(), viewGroup);
            if (viewMo49430f != null) {
                ((a) viewMo49430f.getTag()).f2391a.setText(e11.toString());
            }
            return viewMo49430f;
        }
    }

    @Override // p145d3.AbstractC13958a, android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i11, view, viewGroup);
        } catch (RuntimeException e11) {
            View viewMo2290g = mo2290g(this.f2379n, mo49428c(), viewGroup);
            if (viewMo2290g != null) {
                ((a) viewMo2290g.getTag()).f2391a.setText(e11.toString());
            }
            return viewMo2290g;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    /* renamed from: j */
    public final Drawable m2291j(String str) {
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f2380o.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* renamed from: k */
    public final CharSequence m2292k(CharSequence charSequence) {
        if (this.f2384s == null) {
            TypedValue typedValue = new TypedValue();
            this.f2379n.getTheme().resolveAttribute(AbstractC18815a.f54457L, typedValue, true);
            this.f2384s = this.f2379n.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f2384s, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* renamed from: l */
    public final Drawable m2293l(ComponentName componentName) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = this.f2379n.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            componentName.flattenToShortString();
            return null;
        } catch (PackageManager.NameNotFoundException e11) {
            e11.toString();
            return null;
        }
    }

    /* renamed from: m */
    public final Drawable m2294m(ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f2380o.containsKey(strFlattenToShortString)) {
            Drawable drawableM2293l = m2293l(componentName);
            this.f2380o.put(strFlattenToShortString, drawableM2293l != null ? drawableM2293l.getConstantState() : null);
            return drawableM2293l;
        }
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f2380o.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f2379n.getResources());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m2286A(mo49428c());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m2286A(mo49428c());
    }

    /* renamed from: o */
    public final Drawable m2295o() throws PackageManager.NameNotFoundException {
        Drawable drawableM2294m = m2294m(this.f2378m.getSearchActivity());
        return drawableM2294m != null ? drawableM2294m : this.f2379n.getPackageManager().getDefaultActivityIcon();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f2377l.m2033P((CharSequence) tag);
        }
    }

    /* renamed from: p */
    public final Drawable m2296p(Uri uri) throws IOException {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m2297q(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f2379n.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    return drawableCreateFromStream;
                } catch (IOException e11) {
                    return drawableCreateFromStream;
                }
            } finally {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e112) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e112);
                }
            }
        } catch (FileNotFoundException e12) {
            Objects.toString(uri);
            e12.getMessage();
            return null;
        }
        Objects.toString(uri);
        e12.getMessage();
        return null;
    }

    /* renamed from: q */
    public Drawable m2297q(Uri uri) throws PackageManager.NameNotFoundException, NumberFormatException, FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f2379n.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* renamed from: r */
    public final Drawable m2298r(String str) throws NumberFormatException, IOException {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i11 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f2379n.getPackageName() + "/" + i11;
            Drawable drawableM2291j = m2291j(str2);
            if (drawableM2291j != null) {
                return drawableM2291j;
            }
            Drawable drawableM6903g = ContextCompat.m6903g(this.f2379n, i11);
            m2305z(str2, drawableM6903g);
            return drawableM6903g;
        } catch (Resources.NotFoundException unused) {
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableM2291j2 = m2291j(str);
            if (drawableM2291j2 != null) {
                return drawableM2291j2;
            }
            Drawable drawableM2296p = m2296p(Uri.parse(str));
            m2305z(str, drawableM2296p);
            return drawableM2296p;
        }
    }

    /* renamed from: s */
    public final Drawable m2299s(Cursor cursor) throws NumberFormatException, IOException {
        int i11 = this.f2388w;
        if (i11 == -1) {
            return null;
        }
        Drawable drawableM2298r = m2298r(cursor.getString(i11));
        return drawableM2298r != null ? drawableM2298r : m2295o();
    }

    /* renamed from: t */
    public final Drawable m2300t(Cursor cursor) {
        int i11 = this.f2389x;
        if (i11 == -1) {
            return null;
        }
        return m2298r(cursor.getString(i11));
    }

    /* renamed from: u */
    public Cursor m2301u(SearchableInfo searchableInfo, String str, int i11) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i11 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i11));
        }
        return this.f2379n.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    /* renamed from: w */
    public void m2302w(int i11) {
        this.f2383r = i11;
    }

    /* renamed from: x */
    public final void m2303x(ImageView imageView, Drawable drawable, int i11) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i11);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    /* renamed from: y */
    public final void m2304y(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    /* renamed from: z */
    public final void m2305z(String str, Drawable drawable) {
        if (drawable != null) {
            this.f2380o.put(str, drawable.getConstantState());
        }
    }
}
