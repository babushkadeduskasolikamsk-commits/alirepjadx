package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC8316d;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.b */
/* loaded from: classes4.dex */
public abstract class AbstractC8314b implements InterfaceC8316d {

    /* renamed from: a */
    public final String f25609a;

    /* renamed from: b */
    public final AssetManager f25610b;

    /* renamed from: c */
    public Object f25611c;

    public AbstractC8314b(AssetManager assetManager, String str) {
        this.f25610b = assetManager;
        this.f25609a = str;
    }

    /* renamed from: a */
    public abstract void mo31364a(Object obj);

    /* renamed from: b */
    public abstract Object mo31365b(AssetManager assetManager, String str);

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void cleanup() {
        Object obj = this.f25611c;
        if (obj == null) {
            return;
        }
        try {
            mo31364a(obj);
        } catch (IOException unused) {
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void loadData(Priority priority, InterfaceC8316d.a aVar) {
        try {
            Object objMo31365b = mo31365b(this.f25610b, this.f25609a);
            this.f25611c = objMo31365b;
            aVar.onDataReady(objMo31365b);
        } catch (IOException e11) {
            Log.isLoggable("AssetPathFetcher", 3);
            aVar.onLoadFailed(e11);
        }
    }
}
