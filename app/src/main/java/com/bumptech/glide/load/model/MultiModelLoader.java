package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.InterfaceC1611f;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC8316d;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.model.ModelLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p197ev.C14301e;
import p197ev.InterfaceC14298b;
import tv.AbstractC21945k;

/* loaded from: classes.dex */
class MultiModelLoader<Model, Data> implements ModelLoader<Model, Data> {
    private final InterfaceC1611f exceptionListPool;
    private final List<ModelLoader<Model, Data>> modelLoaders;

    public static class MultiFetcher<Data> implements InterfaceC8316d, InterfaceC8316d.a {
        private InterfaceC8316d.a callback;
        private int currentIndex;

        @Nullable
        private List<Throwable> exceptions;
        private final List<InterfaceC8316d> fetchers;
        private boolean isCancelled;
        private Priority priority;
        private final InterfaceC1611f throwableListPool;

        public MultiFetcher(@NonNull List<InterfaceC8316d> list, @NonNull InterfaceC1611f interfaceC1611f) {
            this.throwableListPool = interfaceC1611f;
            AbstractC21945k.m70052c(list);
            this.fetchers = list;
            this.currentIndex = 0;
        }

        private void startNextOrFail() {
            if (this.isCancelled) {
                return;
            }
            if (this.currentIndex < this.fetchers.size() - 1) {
                this.currentIndex++;
                loadData(this.priority, this.callback);
            } else {
                AbstractC21945k.m70053d(this.exceptions);
                this.callback.onLoadFailed(new GlideException("Fetch failed", new ArrayList(this.exceptions)));
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8316d
        public void cancel() {
            this.isCancelled = true;
            Iterator<InterfaceC8316d> it = this.fetchers.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8316d
        public void cleanup() {
            List<Throwable> list = this.exceptions;
            if (list != null) {
                this.throwableListPool.mo7159a(list);
            }
            this.exceptions = null;
            Iterator<InterfaceC8316d> it = this.fetchers.iterator();
            while (it.hasNext()) {
                it.next().cleanup();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8316d
        @NonNull
        public Class<Data> getDataClass() {
            return this.fetchers.get(0).getDataClass();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8316d
        @NonNull
        public DataSource getDataSource() {
            return this.fetchers.get(0).getDataSource();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8316d
        public void loadData(@NonNull Priority priority, @NonNull InterfaceC8316d.a aVar) {
            this.priority = priority;
            this.callback = aVar;
            this.exceptions = (List) this.throwableListPool.mo7160b();
            this.fetchers.get(this.currentIndex).loadData(priority, this);
            if (this.isCancelled) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8316d.a
        public void onDataReady(@Nullable Data data) {
            if (data != null) {
                this.callback.onDataReady(data);
            } else {
                startNextOrFail();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8316d.a
        public void onLoadFailed(@NonNull Exception exc) {
            ((List) AbstractC21945k.m70053d(this.exceptions)).add(exc);
            startNextOrFail();
        }
    }

    public MultiModelLoader(@NonNull List<ModelLoader<Model, Data>> list, @NonNull InterfaceC1611f interfaceC1611f) {
        this.modelLoaders = list;
        this.exceptionListPool = interfaceC1611f;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public ModelLoader.LoadData<Data> buildLoadData(@NonNull Model model, int i11, int i12, @NonNull C14301e c14301e) {
        ModelLoader.LoadData<Data> loadDataBuildLoadData;
        int size = this.modelLoaders.size();
        ArrayList arrayList = new ArrayList(size);
        InterfaceC14298b interfaceC14298b = null;
        for (int i13 = 0; i13 < size; i13++) {
            ModelLoader<Model, Data> modelLoader = this.modelLoaders.get(i13);
            if (modelLoader.handles(model) && (loadDataBuildLoadData = modelLoader.buildLoadData(model, i11, i12, c14301e)) != null) {
                interfaceC14298b = loadDataBuildLoadData.sourceKey;
                arrayList.add(loadDataBuildLoadData.fetcher);
            }
        }
        if (arrayList.isEmpty() || interfaceC14298b == null) {
            return null;
        }
        return new ModelLoader.LoadData<>(interfaceC14298b, new MultiFetcher(arrayList, this.exceptionListPool));
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public boolean handles(@NonNull Model model) {
        Iterator<ModelLoader<Model, Data>> it = this.modelLoaders.iterator();
        while (it.hasNext()) {
            if (it.next().handles(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.modelLoaders.toArray()) + '}';
    }
}
