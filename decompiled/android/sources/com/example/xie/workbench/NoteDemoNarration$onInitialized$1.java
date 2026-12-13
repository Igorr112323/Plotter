package com.example.xie.workbench;

import android.os.Handler;
import android.speech.tts.UtteranceProgressListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NoteDemoNarration.kt */
@Metadata(m443d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, m444d2 = {"com/example/xie/workbench/NoteDemoNarration$onInitialized$1", "Landroid/speech/tts/UtteranceProgressListener;", "onStart", "", "utteranceId", "", "onDone", "onError", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NoteDemoNarration$onInitialized$1 extends UtteranceProgressListener {
    final /* synthetic */ NoteDemoNarration this$0;

    @Override // android.speech.tts.UtteranceProgressListener
    public void onStart(String utteranceId) {
        Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
    }

    NoteDemoNarration$onInitialized$1(NoteDemoNarration noteDemoNarration) {
        this.this$0 = noteDemoNarration;
    }

    static final void onDone$lambda$0(NoteDemoNarration noteDemoNarration, String str) {
        String str2;
        str2 = noteDemoNarration.activeUtterance;
        if (Intrinsics.areEqual(str2, str)) {
            noteDemoNarration.activeUtterance = null;
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onDone(final String utteranceId) {
        Handler handler;
        Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
        handler = this.this$0.main;
        final NoteDemoNarration noteDemoNarration = this.this$0;
        handler.post(new Runnable() { // from class: com.example.xie.workbench.NoteDemoNarration$onInitialized$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                NoteDemoNarration$onInitialized$1.onDone$lambda$0(NoteDemoNarration.this, utteranceId);
            }
        });
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onError(final String utteranceId) {
        Handler handler;
        Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
        handler = this.this$0.main;
        final NoteDemoNarration noteDemoNarration = this.this$0;
        handler.post(new Runnable() { // from class: com.example.xie.workbench.NoteDemoNarration$onInitialized$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                NoteDemoNarration.this.onPlaybackError(utteranceId);
            }
        });
    }
}
