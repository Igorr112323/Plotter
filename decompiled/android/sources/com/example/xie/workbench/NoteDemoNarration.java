package com.example.xie.workbench;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NoteDemoNarration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010/\u001a\u0002002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0001\u0010\u0010\u001a\u00020\u0011J\u000e\u00101\u001a\u0002002\u0006\u0010\u001c\u001a\u00020\u0005J\u000e\u00102\u001a\u0002002\u0006\u0010\u001d\u001a\u00020\u0005J\u0006\u00103\u001a\u000200J\b\u00104\u001a\u000200H\u0002J\b\u00105\u001a\u000200H\u0002J\u0010\u00106\u001a\u0002002\u0006\u00107\u001a\u00020\u000fH\u0002J\u0010\u00108\u001a\u0002002\u0006\u00107\u001a\u00020\u000fH\u0002J\u0010\u00109\u001a\u0002002\u0006\u0010:\u001a\u00020\u0011H\u0002J\u0010\u0010;\u001a\u0002002\u0006\u0010<\u001a\u00020\u0016H\u0002J\b\u0010=\u001a\u000200H\u0002R\u0016\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \t*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \t*\u0004\u0018\u00010\u00180\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R/\u0010#\u001a\u0004\u0018\u00010\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R+\u0010*\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b+\u0010!\"\u0004\b,\u0010-¨\u0006>"}, m444d2 = {"Lcom/example/xie/workbench/NoteDemoNarration;", "", "context", "Landroid/content/Context;", "initiallyEnabled", "", "<init>", "(Landroid/content/Context;Z)V", "applicationContext", "kotlin.jvm.PlatformType", "main", "Landroid/os/Handler;", "audioAttributes", "Landroid/media/AudioAttributes;", "player", "Landroid/media/MediaPlayer;", "chineseVoice", "", "engine", "Landroid/speech/tts/TextToSpeech;", "ready", "caption", "", "locale", "Ljava/util/Locale;", "utteranceNumber", "", "activeUtterance", "enabled", "foreground", "closed", "useRecordedVoice", "getUseRecordedVoice", "()Z", "<set-?>", "error", "getError", "()Ljava/lang/String;", "setError", "(Ljava/lang/String;)V", "error$delegate", "Landroidx/compose/runtime/MutableState;", "preparing", "getPreparing", "setPreparing", "(Z)V", "preparing$delegate", "showStep", "", "setEnabled", "setForeground", "close", "play", "playRecordedVoice", "release", "current", "onRecordedVoiceError", "onInitialized", NotificationCompat.CATEGORY_STATUS, "onPlaybackError", "id", "stop", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class NoteDemoNarration {
    public static final int $stable = 8;
    private String activeUtterance;
    private final Context applicationContext;
    private final AudioAttributes audioAttributes;
    private String caption;
    private int chineseVoice;
    private boolean closed;
    private boolean enabled;
    private TextToSpeech engine;

    /* JADX INFO: renamed from: error$delegate, reason: from kotlin metadata */
    private final MutableState error;
    private boolean foreground;
    private Locale locale;
    private final Handler main;
    private MediaPlayer player;

    /* JADX INFO: renamed from: preparing$delegate, reason: from kotlin metadata */
    private final MutableState preparing;
    private boolean ready;
    private long utteranceNumber;

    public NoteDemoNarration(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.applicationContext = context.getApplicationContext();
        this.main = new Handler(Looper.getMainLooper());
        this.audioAttributes = new AudioAttributes.Builder().setUsage(1).setContentType(1).build();
        this.caption = "";
        this.locale = Locale.SIMPLIFIED_CHINESE;
        this.enabled = z;
        this.error = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.preparing = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private final boolean getUseRecordedVoice() {
        return Intrinsics.areEqual(this.locale.getLanguage(), Locale.CHINESE.getLanguage());
    }

    private final void setError(String str) {
        this.error.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getError() {
        return (String) this.error.getValue();
    }

    private final void setPreparing(boolean z) {
        this.preparing.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getPreparing() {
        return ((Boolean) this.preparing.getValue()).booleanValue();
    }

    public final void showStep(String caption, Locale locale, int chineseVoice) {
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.caption = caption;
        this.locale = locale;
        this.chineseVoice = chineseVoice;
        play();
    }

    public final void setEnabled(boolean enabled) {
        this.enabled = enabled;
        play();
    }

    public final void setForeground(boolean foreground) {
        if (this.foreground == foreground) {
            return;
        }
        this.foreground = foreground;
        play();
    }

    public final void close() {
        this.closed = true;
        stop();
        TextToSpeech textToSpeech = this.engine;
        if (textToSpeech != null) {
            textToSpeech.shutdown();
        }
        this.engine = null;
        this.main.removeCallbacksAndMessages(null);
    }

    private final void play() {
        if (this.closed) {
            return;
        }
        stop();
        setError(null);
        if (this.enabled && this.foreground && !StringsKt.isBlank(this.caption)) {
            if (getUseRecordedVoice()) {
                playRecordedVoice();
                return;
            }
            if (!this.ready) {
                setPreparing(true);
                if (this.engine == null) {
                    this.engine = new TextToSpeech(this.applicationContext, new TextToSpeech.OnInitListener() { // from class: com.example.xie.workbench.NoteDemoNarration$$ExternalSyntheticLambda0
                        @Override // android.speech.tts.TextToSpeech.OnInitListener
                        public final void onInit(int i) {
                            NoteDemoNarration noteDemoNarration = this.f$0;
                            noteDemoNarration.main.post(new Runnable() { // from class: com.example.xie.workbench.NoteDemoNarration$$ExternalSyntheticLambda3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    noteDemoNarration.onInitialized(i);
                                }
                            });
                        }
                    });
                    return;
                }
                return;
            }
            TextToSpeech textToSpeech = this.engine;
            if (textToSpeech == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            if (textToSpeech.setLanguage(this.locale) < 0) {
                setError("请在系统设置中安装当前语言的语音包");
                return;
            }
            long j = this.utteranceNumber + 1;
            this.utteranceNumber = j;
            String strValueOf = String.valueOf(j);
            this.activeUtterance = strValueOf;
            if (textToSpeech.speak(this.caption, 0, null, strValueOf) != 0) {
                onPlaybackError(strValueOf);
            }
        }
    }

    private final void playRecordedVoice() {
        Object objM8696constructorimpl;
        Object objM8696constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            NoteDemoNarration noteDemoNarration = this;
            objM8696constructorimpl = Result.m8696constructorimpl(MediaPlayer.create(this.applicationContext, this.chineseVoice, this.audioAttributes, 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
            objM8696constructorimpl = null;
        }
        MediaPlayer mediaPlayer = (MediaPlayer) objM8696constructorimpl;
        if (mediaPlayer == null) {
            setError("语音播放失败，点击喇叭重试");
            return;
        }
        this.player = mediaPlayer;
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.example.xie.workbench.NoteDemoNarration$$ExternalSyntheticLambda1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                NoteDemoNarration.playRecordedVoice$lambda$3(this.f$0, mediaPlayer2);
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.example.xie.workbench.NoteDemoNarration$$ExternalSyntheticLambda2
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                return NoteDemoNarration.playRecordedVoice$lambda$4(this.f$0, mediaPlayer2, i, i2);
            }
        });
        try {
            Result.Companion companion3 = Result.INSTANCE;
            NoteDemoNarration noteDemoNarration2 = this;
            mediaPlayer.start();
            objM8696constructorimpl2 = Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM8696constructorimpl2 = Result.m8696constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m8699exceptionOrNullimpl(objM8696constructorimpl2) != null) {
            onRecordedVoiceError(mediaPlayer);
        }
    }

    static final void playRecordedVoice$lambda$3(NoteDemoNarration noteDemoNarration, MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNull(mediaPlayer);
        noteDemoNarration.release(mediaPlayer);
    }

    static final boolean playRecordedVoice$lambda$4(NoteDemoNarration noteDemoNarration, MediaPlayer mediaPlayer, int i, int i2) {
        Intrinsics.checkNotNull(mediaPlayer);
        noteDemoNarration.onRecordedVoiceError(mediaPlayer);
        return true;
    }

    private final void release(MediaPlayer current) {
        if (this.player != current) {
            return;
        }
        this.player = null;
        current.release();
    }

    private final void onRecordedVoiceError(MediaPlayer current) {
        if (this.player != current) {
            return;
        }
        release(current);
        setError("语音播放失败，点击喇叭重试");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInitialized(int status) {
        TextToSpeech textToSpeech = this.engine;
        if (textToSpeech == null) {
            return;
        }
        if (status != 0) {
            textToSpeech.shutdown();
            this.engine = null;
            if (!getUseRecordedVoice() && this.enabled && this.foreground) {
                setPreparing(false);
                setError("请在系统设置中启用文字转语音");
                return;
            }
            return;
        }
        textToSpeech.setAudioAttributes(this.audioAttributes);
        textToSpeech.setOnUtteranceProgressListener(new C19111());
        this.ready = true;
        if (getUseRecordedVoice()) {
            return;
        }
        play();
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.NoteDemoNarration$onInitialized$1 */
    /* JADX INFO: compiled from: NoteDemoNarration.kt */
    @Metadata(m443d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, m444d2 = {"com/example/xie/workbench/NoteDemoNarration$onInitialized$1", "Landroid/speech/tts/UtteranceProgressListener;", "onStart", "", "utteranceId", "", "onDone", "onError", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class C19111 extends UtteranceProgressListener {
        @Override // android.speech.tts.UtteranceProgressListener
        public void onStart(String utteranceId) {
            Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
        }

        C19111() {
        }

        static final void onDone$lambda$0(NoteDemoNarration noteDemoNarration, String str) {
            if (Intrinsics.areEqual(noteDemoNarration.activeUtterance, str)) {
                noteDemoNarration.activeUtterance = null;
            }
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onDone(final String utteranceId) {
            Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
            Handler handler = NoteDemoNarration.this.main;
            final NoteDemoNarration noteDemoNarration = NoteDemoNarration.this;
            handler.post(new Runnable() { // from class: com.example.xie.workbench.NoteDemoNarration$onInitialized$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    NoteDemoNarration.C19111.onDone$lambda$0(noteDemoNarration, utteranceId);
                }
            });
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onError(final String utteranceId) {
            Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
            Handler handler = NoteDemoNarration.this.main;
            final NoteDemoNarration noteDemoNarration = NoteDemoNarration.this;
            handler.post(new Runnable() { // from class: com.example.xie.workbench.NoteDemoNarration$onInitialized$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    noteDemoNarration.onPlaybackError(utteranceId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPlaybackError(String id) {
        if (Intrinsics.areEqual(this.activeUtterance, id)) {
            stop();
            setError("语音播放失败，点击喇叭重试");
        }
    }

    private final void stop() {
        TextToSpeech textToSpeech;
        setPreparing(false);
        this.activeUtterance = null;
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null) {
            release(mediaPlayer);
        }
        if (!this.ready || (textToSpeech = this.engine) == null) {
            return;
        }
        textToSpeech.stop();
    }
}
