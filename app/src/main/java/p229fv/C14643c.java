package p229fv;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.C8319g;
import com.bumptech.glide.load.data.InterfaceC8316d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: fv.c */
/* loaded from: classes4.dex */
public class C14643c implements InterfaceC8316d {

    /* renamed from: a */
    public final Uri f43482a;

    /* renamed from: b */
    public final C14645e f43483b;

    /* renamed from: c */
    public InputStream f43484c;

    /* renamed from: fv.c$a */
    public static class a implements InterfaceC14644d {

        /* renamed from: b */
        public static final String[] f43485b = {"_data"};

        /* renamed from: a */
        public final ContentResolver f43486a;

        public a(ContentResolver contentResolver) {
            this.f43486a = contentResolver;
        }

        @Override // p229fv.InterfaceC14644d
        /* renamed from: a */
        public Cursor mo51619a(Uri uri) {
            return this.f43486a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f43485b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* renamed from: fv.c$b */
    public static class b implements InterfaceC14644d {

        /* renamed from: b */
        public static final String[] f43487b = {"_data"};

        /* renamed from: a */
        public final ContentResolver f43488a;

        public b(ContentResolver contentResolver) {
            this.f43488a = contentResolver;
        }

        @Override // p229fv.InterfaceC14644d
        /* renamed from: a */
        public Cursor mo51619a(Uri uri) {
            return this.f43488a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f43487b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public C14643c(Uri uri, C14645e c14645e) {
        this.f43482a = uri;
        this.f43483b = c14645e;
    }

    /* renamed from: a */
    public static C14643c m51615a(Context context, Uri uri, InterfaceC14644d interfaceC14644d) {
        return new C14643c(uri, new C14645e(ComponentCallbacks2C8299c.m31203c(context).m31221l().m31188g(), interfaceC14644d, ComponentCallbacks2C8299c.m31203c(context).m31216e(), context.getContentResolver()));
    }

    /* renamed from: b */
    public static C14643c m51616b(Context context, Uri uri) {
        return m51615a(context, uri, new a(context.getContentResolver()));
    }

    /* renamed from: c */
    public static C14643c m51617c(Context context, Uri uri) {
        return m51615a(context, uri, new b(context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void cleanup() throws IOException {
        InputStream inputStream = this.f43484c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: d */
    public final InputStream m51618d() throws Throwable {
        InputStream inputStreamM51623d = this.f43483b.m51623d(this.f43482a);
        int iM51620a = inputStreamM51623d != null ? this.f43483b.m51620a(this.f43482a) : -1;
        return iM51620a != -1 ? new C8319g(inputStreamM51623d, iM51620a) : inputStreamM51623d;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public Class getDataClass() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void loadData(Priority priority, InterfaceC8316d.a aVar) throws Throwable {
        try {
            InputStream inputStreamM51618d = m51618d();
            this.f43484c = inputStreamM51618d;
            aVar.onDataReady(inputStreamM51618d);
        } catch (FileNotFoundException e11) {
            Log.isLoggable("MediaStoreThumbFetcher", 3);
            aVar.onLoadFailed(e11);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void cancel() {
    }
}
