package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.data.InterfaceC8316d;
import java.util.Collections;
import java.util.List;
import p197ev.C14301e;
import p197ev.InterfaceC14298b;
import tv.AbstractC21945k;

/* loaded from: classes.dex */
public interface ModelLoader<Model, Data> {

    public static class LoadData<Data> {
        public final List<InterfaceC14298b> alternateKeys;
        public final InterfaceC8316d fetcher;
        public final InterfaceC14298b sourceKey;

        public LoadData(@NonNull InterfaceC14298b interfaceC14298b, @NonNull InterfaceC8316d interfaceC8316d) {
            this(interfaceC14298b, Collections.EMPTY_LIST, interfaceC8316d);
        }

        public LoadData(@NonNull InterfaceC14298b interfaceC14298b, @NonNull List<InterfaceC14298b> list, @NonNull InterfaceC8316d interfaceC8316d) {
            this.sourceKey = (InterfaceC14298b) AbstractC21945k.m70053d(interfaceC14298b);
            this.alternateKeys = (List) AbstractC21945k.m70053d(list);
            this.fetcher = (InterfaceC8316d) AbstractC21945k.m70053d(interfaceC8316d);
        }
    }

    @Nullable
    LoadData<Data> buildLoadData(@NonNull Model model, int i11, int i12, @NonNull C14301e c14301e);

    boolean handles(@NonNull Model model);
}
