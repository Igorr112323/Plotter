package com.example.xie.workbench;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import com.example.xie.C1825R;
import com.example.xie.workbench.localization.DeviceLanguageStore;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompletionSound.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0005H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m444d2 = {"Lcom/example/xie/workbench/CompletionSound;", "", "<init>", "()V", "player", "Landroid/media/MediaPlayer;", "play", "", "context", "Landroid/content/Context;", "play$app", "resourceFor", "", "locale", "Ljava/util/Locale;", "resourceFor$app", "release", "completed", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class CompletionSound {
    private static MediaPlayer player;
    public static final CompletionSound INSTANCE = new CompletionSound();
    public static final int $stable = 8;

    private CompletionSound() {
    }

    public final void play$app(Context context) throws Exception {
        Object objM8696constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        MediaPlayer mediaPlayer = player;
        if (mediaPlayer != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                mediaPlayer.stop();
                Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            mediaPlayer.release();
            player = null;
        }
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(1).build();
        try {
            Result.Companion companion3 = Result.INSTANCE;
            CompletionSound completionSound = this;
            objM8696constructorimpl = Result.m8696constructorimpl(new DeviceLanguageStore(context).load().getLocale());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th2));
        }
        Locale locale = Locale.SIMPLIFIED_CHINESE;
        if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
            objM8696constructorimpl = locale;
        }
        Locale locale2 = (Locale) objM8696constructorimpl;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(locale2);
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(applicationContext, resourceFor$app(locale2), audioAttributesBuild, 0);
        if (mediaPlayerCreate == null) {
            throw new IllegalStateException("Jason completion narration is unavailable".toString());
        }
        player = mediaPlayerCreate;
        try {
            mediaPlayerCreate.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.example.xie.workbench.CompletionSound$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    CompletionSound.play$lambda$3(mediaPlayer2);
                }
            });
            mediaPlayerCreate.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.example.xie.workbench.CompletionSound$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                    return CompletionSound.play$lambda$4(mediaPlayer2, i, i2);
                }
            });
            mediaPlayerCreate.start();
        } catch (Exception e) {
            release(mediaPlayerCreate);
            throw e;
        }
    }

    static final void play$lambda$3(MediaPlayer mediaPlayer) {
        CompletionSound completionSound = INSTANCE;
        Intrinsics.checkNotNull(mediaPlayer);
        completionSound.release(mediaPlayer);
    }

    static final boolean play$lambda$4(MediaPlayer mediaPlayer, int i, int i2) {
        CompletionSound completionSound = INSTANCE;
        Intrinsics.checkNotNull(mediaPlayer);
        completionSound.release(mediaPlayer);
        return true;
    }

    public final int resourceFor$app(Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        String language = locale.getLanguage();
        if (language != null) {
            int iHashCode = language.hashCode();
            if (iHashCode != 3201) {
                if (iHashCode != 3241) {
                    if (iHashCode != 3276) {
                        if (iHashCode != 3371) {
                            if (iHashCode != 3383) {
                                if (iHashCode == 3651 && language.equals("ru")) {
                                    return C1825R.raw.task_done_ru;
                                }
                            } else if (language.equals("ja")) {
                                return C1825R.raw.task_done_ja;
                            }
                        } else if (language.equals("it")) {
                            return C1825R.raw.task_done_it;
                        }
                    } else if (language.equals("fr")) {
                        return C1825R.raw.task_done_fr;
                    }
                } else if (language.equals("en")) {
                    return C1825R.raw.task_done_en;
                }
            } else if (language.equals("de")) {
                return C1825R.raw.task_done_de;
            }
        }
        return C1825R.raw.task_done;
    }

    private final void release(MediaPlayer completed) {
        if (player == completed) {
            player = null;
        }
        completed.release();
    }
}
