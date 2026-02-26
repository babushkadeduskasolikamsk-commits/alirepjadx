package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC8316d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.l */
/* loaded from: classes4.dex */
public abstract class AbstractC8324l implements InterfaceC8316d {

    /* renamed from: a */
    public final Uri f25633a;

    /* renamed from: b */
    public final ContentResolver f25634b;

    /* renamed from: c */
    public Object f25635c;

    public AbstractC8324l(ContentResolver contentResolver, Uri uri) {
        this.f25634b = contentResolver;
        this.f25633a = uri;
    }

    /* renamed from: a */
    public abstract void mo31360a(Object obj);

    /* renamed from: b */
    public abstract Object mo31361b(Uri uri, ContentResolver contentResolver);

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void cleanup() {
        Object obj = this.f25635c;
        if (obj != null) {
            try {
                mo31360a(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public final void loadData(Priority priority, InterfaceC8316d.a aVar) {
        try {
            Object objMo31361b = mo31361b(this.f25633a, this.f25634b);
            this.f25635c = objMo31361b;
            aVar.onDataReady(objMo31361b);
        } catch (FileNotFoundException e11) {
            Log.isLoggable("LocalUriFetcher", 3);
            aVar.onLoadFailed(e11);
        }
    }
}
