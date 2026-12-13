package com.example.xie.workbench.machine;

import androidx.compose.animation.core.AnimationKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.ModePreferences;
import com.example.xie.workbench.SessionLog;
import com.example.xie.workbench.SessionLogKt;
import com.example.xie.workbench.machine.GrblReadGateway;
import com.example.xie.workbench.machine.MotionAuthority;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.machine.MotionPlan;
import com.example.xie.workbench.machine.MotionRequest;
import com.example.xie.workbench.machine.WritePermitVerifier;
import com.example.xie.workbench.writing.NotePenColor;
import com.google.android.gms.common.Scopes;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.bouncycastle.i18n.ErrorBundle;
import org.bouncycastle.i18n.MessageBundle;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000Ö\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \b\u0007\u0018\u0000 ÿ\u00022\u00020\u0001:\u0010ø\u0002ù\u0002ú\u0002û\u0002ü\u0002ý\u0002þ\u0002ÿ\u0002B\u008b\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020+H\u0002J\u0007\u0010\u0091\u0001\u001a\u00020\u0010J\t\u0010\u008c\u0002\u001a\u00020\u0010H\u0002J\u0010\u0010\u008d\u0002\u001a\u00020\u00102\u0007\u0010\u008e\u0002\u001a\u00020;J\u0018\u0010\u008f\u0002\u001a\u00020\u00102\u0007\u0010\u0090\u0002\u001a\u00020\u0014H\u0000¢\u0006\u0003\b\u0091\u0002J\"\u0010\u0092\u0002\u001a\u00020\u00102\u0007\u0010\u0093\u0002\u001a\u00020Z2\b\u0010\u0094\u0002\u001a\u00030\u0095\u0002H\u0000¢\u0006\u0003\b\u0096\u0002J\u0007\u0010\u0097\u0002\u001a\u00020\u0010J\u0014\u0010\u0097\u0002\u001a\u00020\u00102\t\u0010\u0093\u0002\u001a\u0004\u0018\u00010ZH\u0002J\u0007\u0010\u0098\u0002\u001a\u00020\u0010J\u0007\u0010\u0099\u0002\u001a\u00020\u0010J\u0007\u0010\u009a\u0002\u001a\u00020\u0010J \u0010\u009b\u0002\u001a\u000f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020W0\u009c\u0002H\u0080@¢\u0006\u0006\b\u009d\u0002\u0010\u009e\u0002J\"\u0010\u009f\u0002\u001a\u00020\u00102\u0007\u0010\u0093\u0002\u001a\u00020Z2\b\u0010\u0094\u0002\u001a\u00030\u0095\u0002H\u0000¢\u0006\u0003\b \u0002J\"\u0010¡\u0002\u001a\u00020\u00102\u0007\u0010\u0093\u0002\u001a\u00020Z2\b\u0010\u0094\u0002\u001a\u00030\u0095\u0002H\u0000¢\u0006\u0003\b¢\u0002J3\u0010£\u0002\u001a\u00020\u00102\u0007\u0010\u0093\u0002\u001a\u00020Z2\f\b\u0002\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u0095\u00022\u000b\b\u0002\u0010¤\u0002\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0003\b¥\u0002J\u0007\u0010¦\u0002\u001a\u00020\u0010J\u0007\u0010§\u0002\u001a\u00020\u0010J\u0012\u0010¨\u0002\u001a\u00020\u00102\u0007\u0010©\u0002\u001a\u00020 H\u0002J?\u0010ª\u0002\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010î\u0001\u0012\u0004\u0012\u00020W0\u009c\u00022\u0007\u0010©\u0002\u001a\u00020 2\b\u0010«\u0002\u001a\u00030é\u00012\n\u0010¬\u0002\u001a\u0005\u0018\u00010ì\u0001H\u0082@¢\u0006\u0003\u0010\u00ad\u0002Jj\u0010®\u0002\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010î\u0001\u0012\u0004\u0012\u00020W0\u009c\u00022\u0007\u0010©\u0002\u001a\u00020 2\b\u0010«\u0002\u001a\u00030é\u00012\n\u0010¬\u0002\u001a\u0005\u0018\u00010ì\u00012\u000b\b\u0002\u0010¯\u0002\u001a\u0004\u0018\u00010 2\u001c\b\u0002\u0010°\u0002\u001a\u0015\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010î\u00010²\u0002\u0018\u00010±\u0002H\u0082@¢\u0006\u0003\u0010³\u0002JP\u0010´\u0002\u001a\u00020\u00102\u0007\u0010©\u0002\u001a\u00020 2\b\u0010«\u0002\u001a\u00030é\u00012\n\u0010¬\u0002\u001a\u0005\u0018\u00010ì\u00012\u001f\u0010µ\u0002\u001a\u001a\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00100·\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010¶\u0002H\u0082@¢\u0006\u0003\u0010¸\u0002J\u0012\u0010¹\u0002\u001a\u00020\u001d2\u0007\u0010©\u0002\u001a\u00020 H\u0002J\u0012\u0010º\u0002\u001a\u00020\u001d2\u0007\u0010©\u0002\u001a\u00020 H\u0002J,\u0010»\u0002\u001a\u00020\u00102\u0007\u0010©\u0002\u001a\u00020 2\u0007\u0010¼\u0002\u001a\u00020+2\b\u0010½\u0002\u001a\u00030\u009d\u0001H\u0082@¢\u0006\u0003\u0010¾\u0002Jk\u0010¿\u0002\u001a\u00020W2\b\u0010«\u0002\u001a\u00030é\u00012\t\b\u0002\u0010À\u0002\u001a\u00020\u00162\t\b\u0002\u0010Á\u0002\u001a\u00020\u001d2\t\b\u0002\u0010Â\u0002\u001a\u00020\u001d2\u000b\b\u0002\u0010Ã\u0002\u001a\u0004\u0018\u00010\u001d2\t\b\u0002\u0010Ä\u0002\u001a\u00020\u001d2\t\b\u0002\u0010Å\u0002\u001a\u00020\u001d2\u000b\b\u0002\u0010¯\u0002\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0003\u0010Æ\u0002J#\u0010Ç\u0002\u001a\u00020W2\b\u0010«\u0002\u001a\u00030é\u00012\u0007\u0010È\u0002\u001a\u00020'H\u0082@¢\u0006\u0003\u0010É\u0002J\u0013\u0010Ê\u0002\u001a\u00020\u00102\b\u0010«\u0002\u001a\u00030é\u0001H\u0002J\u001d\u0010Ë\u0002\u001a\u00020\u00102\b\u0010«\u0002\u001a\u00030é\u00012\b\u0010Ì\u0002\u001a\u00030\u0082\u0002H\u0002J\u001a\u0010Í\u0002\u001a\u00020\u00102\b\u0010«\u0002\u001a\u00030é\u0001H\u0082@¢\u0006\u0003\u0010Î\u0002J-\u0010Ï\u0002\u001a\u00020\u00102\u0007\u0010©\u0002\u001a\u00020 2\b\u0010«\u0002\u001a\u00030é\u00012\b\u0010Ð\u0002\u001a\u00030Ñ\u0002H\u0082@¢\u0006\u0003\u0010Ò\u0002J\u0007\u0010Ó\u0002\u001a\u00020\u0010J\u0007\u0010Ô\u0002\u001a\u00020\u0010J\u0007\u0010Õ\u0002\u001a\u00020\u0010J%\u0010Ö\u0002\u001a\u00020\u00102\b\u0010«\u0002\u001a\u00030é\u00012\u0007\u0010×\u0002\u001a\u00020 2\u0007\u0010Ø\u0002\u001a\u00020WH\u0002J\u001c\u0010Ù\u0002\u001a\u0005\u0018\u00010Ú\u00022\u0007\u0010×\u0002\u001a\u00020 H\u0082@¢\u0006\u0003\u0010Û\u0002J*\u0010Ü\u0002\u001a\u00020\u00102\u0007\u0010×\u0002\u001a\u00020 2\u0007\u0010Ý\u0002\u001a\u00020 2\r\u0010Þ\u0002\u001a\b0ß\u0002j\u0003`à\u0002H\u0002JC\u0010á\u0002\u001a\u00020\u00102\n\u0010«\u0002\u001a\u0005\u0018\u00010é\u00012\u0007\u0010×\u0002\u001a\u00020 2\u0007\u0010Ý\u0002\u001a\u00020 2\u0013\b\u0002\u0010Þ\u0002\u001a\f\u0018\u00010ß\u0002j\u0005\u0018\u0001`à\u0002H\u0082@¢\u0006\u0003\u0010â\u0002J(\u0010ã\u0002\u001a\u00020\u00102\t\b\u0002\u0010ä\u0002\u001a\u00020+2\t\b\u0002\u0010å\u0002\u001a\u00020\u001d2\t\b\u0002\u0010æ\u0002\u001a\u00020\u001dJH\u0010ç\u0002\u001a\u00020\u00102\b\u0010«\u0002\u001a\u00030é\u00012\u0007\u0010×\u0002\u001a\u00020 2\u000b\b\u0002\u0010è\u0002\u001a\u0004\u0018\u00010$2\u0016\b\u0002\u0010é\u0002\u001a\u000f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00100¶\u0002H\u0082@¢\u0006\u0003\u0010ê\u0002J2\u0010ë\u0002\u001a\u00020\u00102\b\u0010«\u0002\u001a\u00030é\u00012\u0007\u0010Ý\u0002\u001a\u00020 2\r\u0010ì\u0002\u001a\b\u0012\u0004\u0012\u00020\u001d0\rH\u0082@¢\u0006\u0003\u0010í\u0002J\u000f\u0010î\u0002\u001a\u00020\u0010H\u0000¢\u0006\u0003\bï\u0002J\u0018\u0010ð\u0002\u001a\u00020\u00102\u0007\u0010ä\u0002\u001a\u00020+H\u0000¢\u0006\u0003\bñ\u0002J!\u0010ò\u0002\u001a\u00020\u00102\t\b\u0002\u0010ó\u0002\u001a\u00020+2\u000b\b\u0002\u0010ô\u0002\u001a\u0004\u0018\u00010+H\u0002J\u001d\u0010õ\u0002\u001a\u00020\u00102\u0007\u0010ä\u0002\u001a\u00020+2\t\b\u0002\u0010ö\u0002\u001a\u00020\u001dH\u0002J\t\u0010÷\u0002\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*X\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010.\u001aB\u0012\f\u0012\n 0*\u0004\u0018\u00010+0+\u0012\f\u0012\n 0*\u0004\u0018\u00010+0+ 0* \u0012\f\u0012\n 0*\u0004\u0018\u00010+0+\u0012\f\u0012\n 0*\u0004\u0018\u00010+0+\u0018\u0001010/X\u0082\u0004¢\u0006\u0002\n\u0000R+\u00104\u001a\u0002032\u0006\u00102\u001a\u0002038F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b5\u00106\"\u0004\b7\u00108R/\u0010<\u001a\u0004\u0018\u00010;2\b\u00102\u001a\u0004\u0018\u00010;8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0013\u0010C\u001a\u0004\u0018\u00010;8F¢\u0006\u0006\u001a\u0004\bD\u0010>R+\u0010E\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010B\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR+\u0010K\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010B\u001a\u0004\bL\u0010G\"\u0004\bM\u0010IR/\u0010P\u001a\u0004\u0018\u00010O2\b\u00102\u001a\u0004\u0018\u00010O8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010B\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0010\u0010V\u001a\u0004\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Y\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010[\u001a\u0004\u0018\u00010Z2\b\u00102\u001a\u0004\u0018\u00010Z8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010B\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u0013\u0010a\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\bb\u0010cR+\u0010d\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010B\u001a\u0004\be\u0010G\"\u0004\bf\u0010IR+\u0010h\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bk\u0010B\u001a\u0004\bi\u0010G\"\u0004\bj\u0010IR\u0011\u0010l\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bm\u0010GR\u0011\u0010n\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bn\u0010GR\u0011\u0010o\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\bp\u0010cR\u0011\u0010q\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\br\u0010GR\u0011\u0010s\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bt\u0010GR\u0011\u0010u\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bv\u0010GR\u0011\u0010w\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bx\u0010GR\u0011\u0010y\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bz\u0010GR\u0011\u0010{\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b|\u0010GR,\u0010}\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0013\n\u0005\b\u0080\u0001\u0010B\u001a\u0004\b~\u0010G\"\u0004\b\u007f\u0010IR0\u0010\u0081\u0001\u001a\u00020+2\u0006\u00102\u001a\u00020+8F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b\u0085\u0001\u0010B\u001a\u0005\b\u0082\u0001\u0010c\"\u0006\b\u0083\u0001\u0010\u0084\u0001R0\u0010\u0086\u0001\u001a\u00020+2\u0006\u00102\u001a\u00020+8F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b\u0089\u0001\u0010:\u001a\u0005\b\u0087\u0001\u0010c\"\u0006\b\u0088\u0001\u0010\u0084\u0001R7\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u00012\t\u00102\u001a\u0005\u0018\u00010\u008a\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0090\u0001\u0010B\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R7\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00012\t\u00102\u001a\u0005\u0018\u00010\u0092\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0098\u0001\u0010B\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u0099\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u009a\u00018F¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R4\u0010\u009e\u0001\u001a\u00030\u009d\u00012\u0007\u00102\u001a\u00030\u009d\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R4\u0010¥\u0001\u001a\u00030\u009d\u00012\u0007\u00102\u001a\u00030\u009d\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b¨\u0001\u0010¤\u0001\u001a\u0006\b¦\u0001\u0010 \u0001\"\u0006\b§\u0001\u0010¢\u0001RA\u0010ª\u0001\u001a\n\u0012\u0005\u0012\u00030©\u00010\u009a\u00012\u000e\u00102\u001a\n\u0012\u0005\u0012\u00030©\u00010\u009a\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b®\u0001\u0010B\u001a\u0006\b«\u0001\u0010\u009c\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R\u0013\u0010¯\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b°\u0001\u0010GR\u0013\u0010±\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b²\u0001\u0010GR\u0013\u0010³\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b´\u0001\u0010GR\u0013\u0010µ\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010GR\u0013\u0010·\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010GR\u0016\u0010¹\u0001\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010GR\u0010\u0010»\u0001\u001a\u00030¼\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010½\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010GR\u0013\u0010¿\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010GR\u0013\u0010Á\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÂ\u0001\u0010GR\u0018\u0010Ã\u0001\u001a\u0004\u0018\u00010+8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÄ\u0001\u0010cR\u000f\u0010Å\u0001\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010Æ\u0001\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÇ\u0001\u0010GR\u0013\u0010È\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010GR\u0013\u0010Ê\u0001\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\bË\u0001\u0010cR\u0013\u0010Ì\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÍ\u0001\u0010GR\u0013\u0010Î\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÏ\u0001\u0010GR\u0013\u0010Ð\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010GR\u0015\u0010Ò\u0001\u001a\u00030Ó\u00018F¢\u0006\b\u001a\u0006\bÔ\u0001\u0010Õ\u0001R\u0013\u0010Ö\u0001\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\b×\u0001\u0010cR\u0013\u0010Ø\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010GR\u0013\u0010Ú\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÛ\u0001\u0010GR\u0013\u0010Ü\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÝ\u0001\u0010GR\u0013\u0010Þ\u0001\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\bß\u0001\u0010cR\u0013\u0010à\u0001\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\bá\u0001\u0010cR\u0013\u0010â\u0001\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\bã\u0001\u0010cR\u0013\u0010ä\u0001\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\bå\u0001\u0010cR\u0011\u0010æ\u0001\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ç\u0001\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010è\u0001\u001a\u0005\u0018\u00010é\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010ê\u0001\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010ë\u0001\u001a\u0005\u0018\u00010ì\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010í\u0001\u001a\u0005\u0018\u00010î\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ï\u0001\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ð\u0001\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010ñ\u0001\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\bô\u0001\u0010B\u001a\u0005\bò\u0001\u0010G\"\u0005\bó\u0001\u0010IR/\u0010õ\u0001\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\bø\u0001\u0010B\u001a\u0005\bö\u0001\u0010G\"\u0005\b÷\u0001\u0010IR/\u0010ù\u0001\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\bü\u0001\u0010B\u001a\u0005\bú\u0001\u0010G\"\u0005\bû\u0001\u0010IR/\u0010ý\u0001\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\b\u0080\u0002\u0010B\u001a\u0005\bþ\u0001\u0010G\"\u0005\bÿ\u0001\u0010IR\u0012\u0010\u0081\u0002\u001a\u0005\u0018\u00010\u0082\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0083\u0002\u001a\u0005\u0018\u00010\u0084\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0085\u0002\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b\u0085\u0002\u0010GR\u0013\u0010\u0086\u0002\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b\u0086\u0002\u0010GR\u0013\u0010\u0087\u0002\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b\u0087\u0002\u0010GR\u0013\u0010\u0088\u0002\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\b\u0089\u0002\u0010cR\u0013\u0010\u008a\u0002\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\b\u008b\u0002\u0010c¨\u0006\u0080\u0003"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "store", "Lcom/example/xie/workbench/machine/MotionJobStore;", "authority", "Lcom/example/xie/workbench/machine/MotionAuthority;", "endpoint", "Lcom/example/xie/workbench/machine/MotionController$Endpoint;", "sessionLog", "Lcom/example/xie/workbench/SessionLog;", "completionOptions", "Lkotlin/Function0;", "Lcom/example/xie/workbench/machine/MotionController$CompletionOptions;", "playCompletionSound", "", "coordinates", "Lcom/example/xie/workbench/machine/CoordinateConfig;", "speedSettings", "Lcom/example/xie/workbench/machine/MotionSettings;", "modeSettings", "Lcom/example/xie/workbench/ModePreferences;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/example/xie/workbench/machine/MotionJobStore;Lcom/example/xie/workbench/machine/MotionAuthority;Lcom/example/xie/workbench/machine/MotionController$Endpoint;Lcom/example/xie/workbench/SessionLog;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "preparedCompletion", "writingOrigin", "Lcom/example/xie/workbench/machine/MotionController$WritingOrigin;", "startNextAtCurrentPosition", "", "recoveryAllowed", "preparingStopPlan", "Lcom/example/xie/workbench/machine/MotionPlan;", "preparingStop", "Lkotlinx/coroutines/Job;", "preparedStopReturn", "Lcom/example/xie/workbench/machine/MotionController$PreparedStopReturn;", "dispatchedStopReturn", "stopRequestedAt", "", "writingRequestedAt", "writingTimings", "", "", "recordWritingTiming", "stage", "diagnosticContext", "", "kotlin.jvm.PlatformType", "", "<set-?>", "Lcom/example/xie/workbench/machine/MotionController$Phase;", "phase", "getPhase", "()Lcom/example/xie/workbench/machine/MotionController$Phase;", "setPhase", "(Lcom/example/xie/workbench/machine/MotionController$Phase;)V", "phase$delegate", "Lkotlin/properties/ReadWriteProperty;", "Lcom/example/xie/workbench/machine/MachineSafety;", "configuredSafety", "getConfiguredSafety", "()Lcom/example/xie/workbench/machine/MachineSafety;", "setConfiguredSafety", "(Lcom/example/xie/workbench/machine/MachineSafety;)V", "configuredSafety$delegate", "Landroidx/compose/runtime/MutableState;", "safety", "getSafety", "configuring", "getConfiguring", "()Z", "setConfiguring", "(Z)V", "configuring$delegate", "manualConfirmation", "getManualConfirmation", "setManualConfirmation", "manualConfirmation$delegate", "Lcom/example/xie/workbench/machine/ManualMotionSession;", "manualSession", "getManualSession", "()Lcom/example/xie/workbench/machine/ManualMotionSession;", "setManualSession", "(Lcom/example/xie/workbench/machine/ManualMotionSession;)V", "manualSession$delegate", "pendingManualFrame", "Lcom/example/xie/workbench/machine/MachineFrame;", "pendingManualConnection", "pendingManualSettings", "Lcom/example/xie/workbench/machine/MotionRequest;", "pendingManualRequest", "getPendingManualRequest", "()Lcom/example/xie/workbench/machine/MotionRequest;", "setPendingManualRequest", "(Lcom/example/xie/workbench/machine/MotionRequest;)V", "pendingManualRequest$delegate", "pendingManualActionTitle", "getPendingManualActionTitle", "()Ljava/lang/String;", "lastWasManual", "getLastWasManual", "setLastWasManual", "lastWasManual$delegate", "lastWasTrial", "getLastWasTrial", "setLastWasTrial", "lastWasTrial$delegate", "manualMode", "getManualMode", "isManualAction", "statusTypeLabel", "getStatusTypeLabel", "canEnableManual", "getCanEnableManual", "needsManualSetup", "getNeedsManualSetup", "canStartManualControl", "getCanStartManualControl", "canRequestJog", "getCanRequestJog", "canRequestPenUp", "getCanRequestPenUp", "canRequestPenDown", "getCanRequestPenDown", "confirmation", "getConfirmation", "setConfirmation", "confirmation$delegate", MessageBundle.TITLE_ENTRY, "getTitle", "setTitle", "(Ljava/lang/String;)V", "title$delegate", "message", "getMessage", "setMessage", "message$delegate", "Lcom/example/xie/workbench/machine/MotionController$ResultNotice;", "resultNotice", "getResultNotice", "()Lcom/example/xie/workbench/machine/MotionController$ResultNotice;", "setResultNotice", "(Lcom/example/xie/workbench/machine/MotionController$ResultNotice;)V", "resultNotice$delegate", "dismissResultNotice", "Lcom/example/xie/workbench/writing/NotePenColor;", "penChange", "getPenChange", "()Lcom/example/xie/workbench/writing/NotePenColor;", "setPenChange", "(Lcom/example/xie/workbench/writing/NotePenColor;)V", "penChange$delegate", "penOrder", "", "getPenOrder", "()Ljava/util/List;", "", "acknowledged", "getAcknowledged", "()I", "setAcknowledged", "(I)V", "acknowledged$delegate", "Landroidx/compose/runtime/MutableIntState;", "total", "getTotal", "setTotal", "total$delegate", "Lcom/example/xie/workbench/machine/MotionRecord;", "history", "getHistory", "setHistory", "(Ljava/util/List;)V", "history$delegate", "available", "getAvailable", "canTrialWrite", "getCanTrialWrite", "canStartTrialWrite", "getCanStartTrialWrite", "canStartWriting", "getCanStartWriting", "canCoordinateMotion", "getCanCoordinateMotion", "executing", "getExecuting$app", "interruptedTasks", "Lcom/example/xie/workbench/machine/InterruptedTaskFinalizer;", "busy", "getBusy", "canPause", "getCanPause", "canResume", "getCanResume", "activeJobId", "getActiveJobId$app", "backgroundTaskAllowed", "canKeepRunningInBackground", "getCanKeepRunningInBackground$app", "canRunInBackground", "getCanRunInBackground", "pauseActionLabel", "getPauseActionLabel", "canStop", "getCanStop", "canTestPath", "getCanTestPath", "canWritePage", "getCanWritePage", "writingStep", "Lcom/example/xie/workbench/machine/MotionController$WritingStep;", "getWritingStep", "()Lcom/example/xie/workbench/machine/MotionController$WritingStep;", "writingHint", "getWritingHint", "manualPenRaised", "getManualPenRaised", "canJog", "getCanJog", "canLowerPen", "getCanLowerPen", "phaseLabel", "getPhaseLabel", "brief", "getBrief", ErrorBundle.DETAIL_ENTRY, "getDetails", "checklist", "getChecklist", "candidate", "preparedControllerGeneration", "reader", "Lcom/example/xie/workbench/machine/GrblReadGateway;", "operation", "lease", "Lcom/example/xie/workbench/machine/MotionAuthority$Lease;", "permit", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "pausedRequested", "invalidated", "completedJog", "getCompletedJog", "setCompletedJog", "completedJog$delegate", "completedPen", "getCompletedPen", "setCompletedPen", "completedPen$delegate", "completedPenUp", "getCompletedPenUp", "setCompletedPenUp", "completedPenUp$delegate", "completedPath", "getCompletedPath", "setCompletedPath", "completedPath$delegate", "lastStatus", "Lcom/example/xie/workbench/machine/GrblStatus;", "kind", "Lcom/example/xie/workbench/machine/MotionRequest$Kind;", "isTrialConfirmation", "isWritingConfirmation", "isLaserConfirmation", "laserPowerDescription", "getLaserPowerDescription", "coordinateDescription", "getCoordinateDescription", "resetStages", "configure", "value", "settingsChanged", "settings", "settingsChanged$app", "requestManualMotion", "request", Scopes.PROFILE, "Lcom/example/xie/workbench/machine/WritingProfile;", "requestManualMotion$app", "prepareManualSetup", "dismissManualSetup", "confirmManualSetup", "endManual", "captureWritingAreaPoint", "Lkotlin/Pair;", "captureWritingAreaPoint$app", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startWriting", "startWriting$app", "prepareCoordinateMotion", "prepareCoordinateMotion$app", "prepare", "modeOverride", "prepare$app", "dismiss", "confirm", "startPrepared", "plan", "authorizeAfterEndingOldPage", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionAuthority$Lease;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authorizeAndCheck", "stoppedParent", "preparedRequest", "Lkotlinx/coroutines/Deferred;", "Lkotlin/Result;", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionAuthority$Lease;Lcom/example/xie/workbench/machine/MotionPlan;Lkotlinx/coroutines/Deferred;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withPermitRenewal", "send", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionAuthority$Lease;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coordinatesUnchanged", "taskStillValid", "publishPageResult", "outcome", "count", "(Lcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "preflight", "mode", "reuseFirmware", "synchronizeModal", "expectedReportInches", "reuseManualInspection", "reuseConfiguration", "(Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/ModePreferences;ZZLjava/lang/Boolean;ZZLcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readCurrentFrame", "controllerGeneration", "(Lcom/example/xie/workbench/machine/GrblReadGateway;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmResumed", "updateMotionStatus", NotificationCompat.CATEGORY_STATUS, "awaitResume", "(Lcom/example/xie/workbench/machine/GrblReadGateway;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitPenChange", "stop", "Lcom/example/xie/workbench/machine/PenColorStop;", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/PenColorStop;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pause", "resume", "stopWriting", "prepareStopReturn", "parent", "frame", "claimQueuedStopReturn", "Lcom/example/xie/workbench/machine/GrblReadGateway$QueuedStopReturn;", "(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rerecordInterruptedReturn", "recovery", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "completeQueuedStop", "(Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "abort", "reason", "recoverWriting", "userRequested", "finishStoppedWriting", "prepared", "timed", "(Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/MotionController$PreparedStopReturn;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeStopReturn", "valid", "(Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishInterruptedTasks", "finishInterruptedTasks$app", "disconnected", "disconnected$app", "recordFailureContext", "atPhase", "communication", "failBeforeSend", "closeConnection", "reloadHistory", "CompletionOptions", "WritingOrigin", "PreparedStopReturn", "Endpoint", "Phase", "ResultNotice", "WritingStep", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class MotionController {
    public static final String DIAGNOSTIC_VERSION = "20260927.2";

    /* renamed from: acknowledged$delegate, reason: from kotlin metadata */
    private final MutableIntState acknowledged;
    private final MotionAuthority authority;
    private boolean backgroundTaskAllowed;
    private MotionPlan candidate;

    /* renamed from: completedJog$delegate, reason: from kotlin metadata */
    private final MutableState completedJog;

    /* renamed from: completedPath$delegate, reason: from kotlin metadata */
    private final MutableState completedPath;

    /* renamed from: completedPen$delegate, reason: from kotlin metadata */
    private final MutableState completedPen;

    /* renamed from: completedPenUp$delegate, reason: from kotlin metadata */
    private final MutableState completedPenUp;
    private final Function0<CompletionOptions> completionOptions;

    /* renamed from: configuredSafety$delegate, reason: from kotlin metadata */
    private final MutableState configuredSafety;

    /* renamed from: configuring$delegate, reason: from kotlin metadata */
    private final MutableState configuring;

    /* renamed from: confirmation$delegate, reason: from kotlin metadata */
    private final MutableState confirmation;
    private final Function0<CoordinateConfig> coordinates;
    private final Map<String, String> diagnosticContext;
    private MotionPlan dispatchedStopReturn;
    private final Endpoint endpoint;

    /* renamed from: history$delegate, reason: from kotlin metadata */
    private final MutableState history;
    private final InterruptedTaskFinalizer interruptedTasks;
    private volatile boolean invalidated;
    private MotionRequest.Kind kind;
    private GrblStatus lastStatus;

    /* renamed from: lastWasManual$delegate, reason: from kotlin metadata */
    private final MutableState lastWasManual;

    /* renamed from: lastWasTrial$delegate, reason: from kotlin metadata */
    private final MutableState lastWasTrial;
    private MotionAuthority.Lease lease;

    /* renamed from: manualConfirmation$delegate, reason: from kotlin metadata */
    private final MutableState manualConfirmation;

    /* renamed from: manualSession$delegate, reason: from kotlin metadata */
    private final MutableState manualSession;

    /* renamed from: message$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty message;
    private final Function0<ModePreferences> modeSettings;
    private Job operation;
    private volatile boolean pausedRequested;

    /* renamed from: penChange$delegate, reason: from kotlin metadata */
    private final MutableState penChange;
    private String pendingManualConnection;
    private MachineFrame pendingManualFrame;

    /* renamed from: pendingManualRequest$delegate, reason: from kotlin metadata */
    private final MutableState pendingManualRequest;
    private MotionSettings pendingManualSettings;
    private WritePermitVerifier.VerifiedPlan permit;

    /* renamed from: phase$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty phase;
    private final Function0<Unit> playCompletionSound;
    private CompletionOptions preparedCompletion;
    private long preparedControllerGeneration;
    private PreparedStopReturn preparedStopReturn;
    private Job preparingStop;
    private MotionPlan preparingStopPlan;
    private GrblReadGateway reader;
    private volatile boolean recoveryAllowed;

    /* renamed from: resultNotice$delegate, reason: from kotlin metadata */
    private final MutableState resultNotice;
    private final CoroutineScope scope;
    private final SessionLog sessionLog;
    private final Function0<MotionSettings> speedSettings;
    private boolean startNextAtCurrentPosition;
    private long stopRequestedAt;
    private final MotionJobStore store;

    /* renamed from: title$delegate, reason: from kotlin metadata */
    private final MutableState title;

    /* renamed from: total$delegate, reason: from kotlin metadata */
    private final MutableIntState total;
    private WritingOrigin writingOrigin;
    private long writingRequestedAt;
    private final List<String> writingTimings;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(MotionController.class, "phase", "getPhase()Lcom/example/xie/workbench/machine/MotionController$Phase;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(MotionController.class, "message", "getMessage()Ljava/lang/String;", 0))};
    public static final int $stable = 8;

    /* compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Phase.values().length];
            try {
                iArr[Phase.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Phase.INTERRUPTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Phase.DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Phase.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Phase.PREPARING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Phase.READY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Phase.AUTHORIZING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Phase.SENDING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Phase.PAUSING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Phase.PAUSED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Phase.RESUMING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Phase.STOPPING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final String recordFailureContext$lambda$76(String str) {
        return str;
    }

    public MotionController(CoroutineScope scope, MotionJobStore store, MotionAuthority authority, Endpoint endpoint, SessionLog sessionLog, Function0<CompletionOptions> completionOptions, Function0<Unit> playCompletionSound, Function0<CoordinateConfig> function0, Function0<MotionSettings> function02, Function0<ModePreferences> function03) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(completionOptions, "completionOptions");
        Intrinsics.checkNotNullParameter(playCompletionSound, "playCompletionSound");
        this.scope = scope;
        this.store = store;
        this.authority = authority;
        this.endpoint = endpoint;
        this.sessionLog = sessionLog;
        this.completionOptions = completionOptions;
        this.playCompletionSound = playCompletionSound;
        this.coordinates = function0;
        this.speedSettings = function02;
        this.modeSettings = function03;
        boolean z = false;
        this.preparedCompletion = new CompletionOptions(z, z, 3, null);
        this.writingTimings = new ArrayList();
        this.diagnosticContext = Collections.synchronizedMap(new LinkedHashMap());
        this.phase = SessionLogKt.loggedStateOf(Phase.IDLE, new Function2() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MotionController.phase_delegate$lambda$2(MotionController.this, (MotionController.Phase) obj, (MotionController.Phase) obj2);
            }
        });
        this.configuredSafety = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.configuring = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.manualConfirmation = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.manualSession = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.pendingManualRequest = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.lastWasManual = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.lastWasTrial = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.confirmation = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.title = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.message = SessionLogKt.loggedStateOf("手动点动可启用小步手动，无需填写整页参数", new Function2() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MotionController.message_delegate$lambda$6(MotionController.this, (String) obj, (String) obj2);
            }
        });
        this.resultNotice = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.penChange = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.acknowledged = SnapshotIntStateKt.mutableIntStateOf(0);
        this.total = SnapshotIntStateKt.mutableIntStateOf(0);
        this.history = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.interruptedTasks = new InterruptedTaskFinalizer(scope, store, authority, endpoint, new Function0() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(MotionController.interruptedTasks$lambda$8(MotionController.this));
            }
        }, sessionLog);
        this.completedJog = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.completedPen = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.completedPenUp = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.completedPath = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        reloadHistory();
    }

    public /* synthetic */ MotionController(CoroutineScope coroutineScope, MotionJobStore motionJobStore, MotionAuthority motionAuthority, Endpoint endpoint, SessionLog sessionLog, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, motionJobStore, motionAuthority, endpoint, (i & 16) != 0 ? null : sessionLog, (i & 32) != 0 ? new Function0() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MotionController._init_$lambda$0();
            }
        } : function0, (i & 64) != 0 ? new Function0() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function02, (i & 128) != 0 ? null : function03, (i & 256) != 0 ? null : function04, (i & 512) != 0 ? null : function05);
    }

    static final CompletionOptions _init_$lambda$0() {
        boolean z = false;
        return new CompletionOptions(z, z, 3, null);
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$CompletionOptions;", "", "prompt", "", "sound", "<init>", "(ZZ)V", "getPrompt", "()Z", "getSound", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class CompletionOptions {
        public static final int $stable = 0;
        private final boolean prompt;
        private final boolean sound;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public CompletionOptions() {
            /*
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.CompletionOptions.<init>():void");
        }

        public static /* synthetic */ CompletionOptions copy$default(CompletionOptions completionOptions, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = completionOptions.prompt;
            }
            if ((i & 2) != 0) {
                z2 = completionOptions.sound;
            }
            return completionOptions.copy(z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getPrompt() {
            return this.prompt;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getSound() {
            return this.sound;
        }

        public final CompletionOptions copy(boolean prompt, boolean sound) {
            return new CompletionOptions(prompt, sound);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompletionOptions)) {
                return false;
            }
            CompletionOptions completionOptions = (CompletionOptions) other;
            return this.prompt == completionOptions.prompt && this.sound == completionOptions.sound;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.prompt) * 31) + Boolean.hashCode(this.sound);
        }

        public String toString() {
            return "CompletionOptions(prompt=" + this.prompt + ", sound=" + this.sound + ")";
        }

        public CompletionOptions(boolean z, boolean z2) {
            this.prompt = z;
            this.sound = z2;
        }

        public /* synthetic */ CompletionOptions(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2);
        }

        public final boolean getPrompt() {
            return this.prompt;
        }

        public final boolean getSound() {
            return this.sound;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$WritingOrigin;", "", "connection", "", "offset", "", "", "x", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "<init>", "(Ljava/lang/String;Ljava/util/List;DD)V", "getConnection", "()Ljava/lang/String;", "getOffset", "()Ljava/util/List;", "getX", "()D", "getY", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class WritingOrigin {
        private final String connection;
        private final List<Double> offset;
        private final double x;
        private final double y;

        public static /* synthetic */ WritingOrigin copy$default(WritingOrigin writingOrigin, String str, List list, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = writingOrigin.connection;
            }
            if ((i & 2) != 0) {
                list = writingOrigin.offset;
            }
            if ((i & 4) != 0) {
                d = writingOrigin.x;
            }
            if ((i & 8) != 0) {
                d2 = writingOrigin.y;
            }
            double d3 = d2;
            return writingOrigin.copy(str, list, d, d3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getConnection() {
            return this.connection;
        }

        public final List<Double> component2() {
            return this.offset;
        }

        /* renamed from: component3, reason: from getter */
        public final double getX() {
            return this.x;
        }

        /* renamed from: component4, reason: from getter */
        public final double getY() {
            return this.y;
        }

        public final WritingOrigin copy(String connection, List<Double> offset, double x, double y) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(offset, "offset");
            return new WritingOrigin(connection, offset, x, y);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WritingOrigin)) {
                return false;
            }
            WritingOrigin writingOrigin = (WritingOrigin) other;
            return Intrinsics.areEqual(this.connection, writingOrigin.connection) && Intrinsics.areEqual(this.offset, writingOrigin.offset) && Double.compare(this.x, writingOrigin.x) == 0 && Double.compare(this.y, writingOrigin.y) == 0;
        }

        public int hashCode() {
            return (((((this.connection.hashCode() * 31) + this.offset.hashCode()) * 31) + Double.hashCode(this.x)) * 31) + Double.hashCode(this.y);
        }

        public String toString() {
            return "WritingOrigin(connection=" + this.connection + ", offset=" + this.offset + ", x=" + this.x + ", y=" + this.y + ")";
        }

        public WritingOrigin(String connection, List<Double> offset, double d, double d2) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(offset, "offset");
            this.connection = connection;
            this.offset = offset;
            this.x = d;
            this.y = d2;
        }

        public final String getConnection() {
            return this.connection;
        }

        public final List<Double> getOffset() {
            return this.offset;
        }

        public final double getX() {
            return this.x;
        }

        public final double getY() {
            return this.y;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u0017\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\nHÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$PreparedStopReturn;", "", "parent", "Lcom/example/xie/workbench/machine/MotionPlan;", "plan", "authorization", "Lcom/example/xie/workbench/machine/MotionAuthority$Lease;", "generation", "", "request", "Lkotlinx/coroutines/Deferred;", "Lkotlin/Result;", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "<init>", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/MotionAuthority$Lease;JLkotlinx/coroutines/Deferred;)V", "getParent", "()Lcom/example/xie/workbench/machine/MotionPlan;", "getPlan", "getAuthorization", "()Lcom/example/xie/workbench/machine/MotionAuthority$Lease;", "getGeneration", "()J", "getRequest", "()Lkotlinx/coroutines/Deferred;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class PreparedStopReturn {
        private final MotionAuthority.Lease authorization;
        private final long generation;
        private final MotionPlan parent;
        private final MotionPlan plan;
        private final Deferred<Result<WritePermitVerifier.VerifiedPlan>> request;

        public static /* synthetic */ PreparedStopReturn copy$default(PreparedStopReturn preparedStopReturn, MotionPlan motionPlan, MotionPlan motionPlan2, MotionAuthority.Lease lease, long j, Deferred deferred, int i, Object obj) {
            if ((i & 1) != 0) {
                motionPlan = preparedStopReturn.parent;
            }
            if ((i & 2) != 0) {
                motionPlan2 = preparedStopReturn.plan;
            }
            if ((i & 4) != 0) {
                lease = preparedStopReturn.authorization;
            }
            if ((i & 8) != 0) {
                j = preparedStopReturn.generation;
            }
            if ((i & 16) != 0) {
                deferred = preparedStopReturn.request;
            }
            Deferred deferred2 = deferred;
            MotionAuthority.Lease lease2 = lease;
            return preparedStopReturn.copy(motionPlan, motionPlan2, lease2, j, deferred2);
        }

        /* renamed from: component1, reason: from getter */
        public final MotionPlan getParent() {
            return this.parent;
        }

        /* renamed from: component2, reason: from getter */
        public final MotionPlan getPlan() {
            return this.plan;
        }

        /* renamed from: component3, reason: from getter */
        public final MotionAuthority.Lease getAuthorization() {
            return this.authorization;
        }

        /* renamed from: component4, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        public final Deferred<Result<WritePermitVerifier.VerifiedPlan>> component5() {
            return this.request;
        }

        public final PreparedStopReturn copy(MotionPlan parent, MotionPlan plan, MotionAuthority.Lease authorization, long generation, Deferred<Result<WritePermitVerifier.VerifiedPlan>> request) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(request, "request");
            return new PreparedStopReturn(parent, plan, authorization, generation, request);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreparedStopReturn)) {
                return false;
            }
            PreparedStopReturn preparedStopReturn = (PreparedStopReturn) other;
            return Intrinsics.areEqual(this.parent, preparedStopReturn.parent) && Intrinsics.areEqual(this.plan, preparedStopReturn.plan) && Intrinsics.areEqual(this.authorization, preparedStopReturn.authorization) && this.generation == preparedStopReturn.generation && Intrinsics.areEqual(this.request, preparedStopReturn.request);
        }

        public int hashCode() {
            int hashCode = ((this.parent.hashCode() * 31) + this.plan.hashCode()) * 31;
            MotionAuthority.Lease lease = this.authorization;
            return ((((hashCode + (lease == null ? 0 : lease.hashCode())) * 31) + Long.hashCode(this.generation)) * 31) + this.request.hashCode();
        }

        public String toString() {
            return "PreparedStopReturn(parent=" + this.parent + ", plan=" + this.plan + ", authorization=" + this.authorization + ", generation=" + this.generation + ", request=" + this.request + ")";
        }

        public PreparedStopReturn(MotionPlan parent, MotionPlan plan, MotionAuthority.Lease lease, long j, Deferred<Result<WritePermitVerifier.VerifiedPlan>> request) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(request, "request");
            this.parent = parent;
            this.plan = plan;
            this.authorization = lease;
            this.generation = j;
            this.request = request;
        }

        public final MotionAuthority.Lease getAuthorization() {
            return this.authorization;
        }

        public final MotionPlan getParent() {
            return this.parent;
        }

        public final MotionPlan getPlan() {
            return this.plan;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final Deferred<Result<WritePermitVerifier.VerifiedPlan>> getRequest() {
            return this.request;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordWritingTiming(String stage) {
        if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}), this.kind)) {
            this.writingTimings.add(stage + "；点击后" + ((System.nanoTime() - this.writingRequestedAt) / AnimationKt.MillisToNanos) + "ms");
        }
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\u0013\u001a\u00020\u0012H&J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0003H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0016À\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$Endpoint;", "", "connectionKey", "", "getConnectionKey", "()Ljava/lang/String;", "dialect", "Lcom/example/xie/workbench/machine/ControllerDialect;", "getDialect", "()Lcom/example/xie/workbench/machine/ControllerDialect;", NotificationCompat.CATEGORY_STATUS, "Lcom/example/xie/workbench/machine/GrblStatus;", "getStatus", "()Lcom/example/xie/workbench/machine/GrblStatus;", "acquire", "Lcom/example/xie/workbench/machine/GrblReadGateway;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStatus", "", "release", "invalidate", "reason", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public interface Endpoint {
        Object acquire(Continuation<? super GrblReadGateway> continuation);

        String getConnectionKey();

        ControllerDialect getDialect();

        default GrblStatus getStatus() {
            return null;
        }

        void invalidate(String reason);

        void release();

        void updateStatus(GrblStatus status);

        /* compiled from: MotionController.kt */
        @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static GrblStatus getStatus(Endpoint endpoint) {
                return Endpoint.super.getStatus();
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "PREPARING", "READY", "AUTHORIZING", "SENDING", "PAUSING", "PAUSED", "RESUMING", "STOPPING", "COMPLETED", "INTERRUPTED", "DENIED", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Phase {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Phase[] $VALUES;
        public static final Phase IDLE = new Phase("IDLE", 0);
        public static final Phase PREPARING = new Phase("PREPARING", 1);
        public static final Phase READY = new Phase("READY", 2);
        public static final Phase AUTHORIZING = new Phase("AUTHORIZING", 3);
        public static final Phase SENDING = new Phase("SENDING", 4);
        public static final Phase PAUSING = new Phase("PAUSING", 5);
        public static final Phase PAUSED = new Phase("PAUSED", 6);
        public static final Phase RESUMING = new Phase("RESUMING", 7);
        public static final Phase STOPPING = new Phase("STOPPING", 8);
        public static final Phase COMPLETED = new Phase("COMPLETED", 9);
        public static final Phase INTERRUPTED = new Phase("INTERRUPTED", 10);
        public static final Phase DENIED = new Phase("DENIED", 11);

        private static final /* synthetic */ Phase[] $values() {
            return new Phase[]{IDLE, PREPARING, READY, AUTHORIZING, SENDING, PAUSING, PAUSED, RESUMING, STOPPING, COMPLETED, INTERRUPTED, DENIED};
        }

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }

        public static Phase valueOf(String str) {
            return (Phase) Enum.valueOf(Phase.class, str);
        }

        public static Phase[] values() {
            return (Phase[]) $VALUES.clone();
        }

        static {
            Phase[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Phase(String str, int i) {
        }
    }

    static final Unit phase_delegate$lambda$2(MotionController motionController, Phase phase, Phase value) {
        SessionLog sessionLog;
        Intrinsics.checkNotNullParameter(phase, "<unused var>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value == Phase.PAUSED && (sessionLog = motionController.sessionLog) != null) {
            sessionLog.record("任务状态", motionController.getTitle() + "：已暂停");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPhase(Phase phase) {
        this.phase.setValue(this, $$delegatedProperties[0], phase);
    }

    public final Phase getPhase() {
        return (Phase) this.phase.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MachineSafety getConfiguredSafety() {
        return (MachineSafety) this.configuredSafety.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setConfiguredSafety(MachineSafety machineSafety) {
        this.configuredSafety.setValue(machineSafety);
    }

    public final MachineSafety getSafety() {
        ModePreferences invoke;
        MachineSafety copy$default;
        MotionSettings invoke2;
        MachineSafety applyTo;
        CoordinateConfig invoke3;
        MachineSafety applyTo2;
        MachineSafety configuredSafety = getConfiguredSafety();
        if (configuredSafety == null) {
            return null;
        }
        Function0<CoordinateConfig> function0 = this.coordinates;
        if (function0 != null && (invoke3 = function0.invoke()) != null && (applyTo2 = invoke3.applyTo(configuredSafety)) != null) {
            configuredSafety = applyTo2;
        }
        Function0<MotionSettings> function02 = this.speedSettings;
        MachineSafety machineSafety = (function02 == null || (invoke2 = function02.invoke()) == null || (applyTo = invoke2.applyTo(configuredSafety)) == null) ? configuredSafety : applyTo;
        Function0<ModePreferences> function03 = this.modeSettings;
        return (function03 == null || (invoke = function03.invoke()) == null || (copy$default = MachineSafety.copy$default(machineSafety, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, false, false, false, false, false, false, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, null, invoke, 33554431, null)) == null) ? machineSafety : copy$default;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getConfiguring() {
        return ((Boolean) this.configuring.getValue()).booleanValue();
    }

    public final void setConfiguring(boolean z) {
        this.configuring.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setManualConfirmation(boolean z) {
        this.manualConfirmation.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getManualConfirmation() {
        return ((Boolean) this.manualConfirmation.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final ManualMotionSession getManualSession() {
        return (ManualMotionSession) this.manualSession.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setManualSession(ManualMotionSession manualMotionSession) {
        this.manualSession.setValue(manualMotionSession);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MotionRequest getPendingManualRequest() {
        return (MotionRequest) this.pendingManualRequest.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPendingManualRequest(MotionRequest motionRequest) {
        this.pendingManualRequest.setValue(motionRequest);
    }

    public final String getPendingManualActionTitle() {
        MotionRequest pendingManualRequest = getPendingManualRequest();
        if (pendingManualRequest != null) {
            return pendingManualRequest.getTitle();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getLastWasManual() {
        return ((Boolean) this.lastWasManual.getValue()).booleanValue();
    }

    private final void setLastWasManual(boolean z) {
        this.lastWasManual.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getLastWasTrial() {
        return ((Boolean) this.lastWasTrial.getValue()).booleanValue();
    }

    private final void setLastWasTrial(boolean z) {
        this.lastWasTrial.setValue(Boolean.valueOf(z));
    }

    public final boolean getManualMode() {
        return getManualSession() != null;
    }

    public final boolean isManualAction() {
        return getLastWasManual();
    }

    public final String getStatusTypeLabel() {
        return (getManualMode() || getLastWasManual()) ? "手动控制" : getLastWasTrial() ? "固定内容试写" : "真实任务";
    }

    public final boolean getCanEnableManual() {
        return getCanStartManualControl() && !getManualMode();
    }

    public final boolean getNeedsManualSetup() {
        return !getManualMode() && getSafety() == null;
    }

    public final boolean getCanStartManualControl() {
        ModePreferences invoke;
        if (this.endpoint.getConnectionKey() == null || getBusy() || getConfiguring()) {
            return false;
        }
        Function0<ModePreferences> function0 = this.modeSettings;
        return function0 == null || (invoke = function0.invoke()) == null || !invoke.getLaser();
    }

    public final boolean getCanRequestJog() {
        return getCanStartManualControl();
    }

    public final boolean getCanRequestPenUp() {
        return getCanStartManualControl();
    }

    public final boolean getCanRequestPenDown() {
        return getCanStartManualControl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setConfirmation(boolean z) {
        this.confirmation.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getConfirmation() {
        return ((Boolean) this.confirmation.getValue()).booleanValue();
    }

    private final void setTitle(String str) {
        this.title.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getTitle() {
        return (String) this.title.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMessage(String str) {
        this.message.setValue(this, $$delegatedProperties[1], str);
    }

    public final String getMessage() {
        return (String) this.message.getValue(this, $$delegatedProperties[1]);
    }

    static final Unit message_delegate$lambda$6(MotionController motionController, String str, String str2) {
        SessionLog sessionLog;
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        int i = WhenMappings.$EnumSwitchMapping$0[motionController.getPhase().ordinal()];
        if (i == 1) {
            SessionLog sessionLog2 = motionController.sessionLog;
            if (sessionLog2 != null) {
                sessionLog2.record("机器结果", motionController.getTitle() + "：已完成");
            }
        } else if (i == 2) {
            SessionLog sessionLog3 = motionController.sessionLog;
            if (sessionLog3 != null) {
                sessionLog3.record("机器结果", motionController.getTitle() + "：已结束");
            }
        } else if (i == 3 && (sessionLog = motionController.sessionLog) != null) {
            sessionLog.record("机器结果", motionController.getTitle() + "：未执行");
        }
        return Unit.INSTANCE;
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$ResultNotice;", "", MessageBundle.TITLE_ENTRY, "", "message", "temporary", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getTemporary", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class ResultNotice {
        public static final int $stable = 0;
        private final String message;
        private final boolean temporary;
        private final String title;

        public static /* synthetic */ ResultNotice copy$default(ResultNotice resultNotice, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = resultNotice.title;
            }
            if ((i & 2) != 0) {
                str2 = resultNotice.message;
            }
            if ((i & 4) != 0) {
                z = resultNotice.temporary;
            }
            return resultNotice.copy(str, str2, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getTemporary() {
            return this.temporary;
        }

        public final ResultNotice copy(String title, String message, boolean temporary) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new ResultNotice(title, message, temporary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResultNotice)) {
                return false;
            }
            ResultNotice resultNotice = (ResultNotice) other;
            return Intrinsics.areEqual(this.title, resultNotice.title) && Intrinsics.areEqual(this.message, resultNotice.message) && this.temporary == resultNotice.temporary;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + Boolean.hashCode(this.temporary);
        }

        public String toString() {
            return "ResultNotice(title=" + this.title + ", message=" + this.message + ", temporary=" + this.temporary + ")";
        }

        public ResultNotice(String title, String message, boolean z) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            this.title = title;
            this.message = message;
            this.temporary = z;
        }

        public /* synthetic */ ResultNotice(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? false : z);
        }

        public final String getMessage() {
            return this.message;
        }

        public final boolean getTemporary() {
            return this.temporary;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setResultNotice(ResultNotice resultNotice) {
        this.resultNotice.setValue(resultNotice);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ResultNotice getResultNotice() {
        return (ResultNotice) this.resultNotice.getValue();
    }

    public final void dismissResultNotice() {
        setResultNotice(null);
    }

    private final void setPenChange(NotePenColor notePenColor) {
        this.penChange.setValue(notePenColor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final NotePenColor getPenChange() {
        return (NotePenColor) this.penChange.getValue();
    }

    public final List<NotePenColor> getPenOrder() {
        MotionPlan motionPlan = this.candidate;
        List<PenColorStop> colorStops = motionPlan != null ? motionPlan.getColorStops() : null;
        if (colorStops == null) {
            colorStops = CollectionsKt.emptyList();
        }
        List<PenColorStop> list = colorStops;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PenColorStop) it.next()).getColor());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAcknowledged(int i) {
        this.acknowledged.setIntValue(i);
    }

    public final int getAcknowledged() {
        return this.acknowledged.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTotal(int i) {
        this.total.setIntValue(i);
    }

    public final int getTotal() {
        return this.total.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHistory(List<MotionRecord> list) {
        this.history.setValue(list);
    }

    public final List<MotionRecord> getHistory() {
        return (List) this.history.getValue();
    }

    public final boolean getAvailable() {
        if (!this.authority.getAvailable() || this.endpoint.getConnectionKey() == null) {
            return false;
        }
        return ((getSafety() == null && !getManualMode()) || getBusy() || getConfiguring()) ? false : true;
    }

    public final boolean getCanTrialWrite() {
        return (this.endpoint.getConnectionKey() == null || getSafety() == null || getManualMode() || getBusy() || getConfiguring()) ? false : true;
    }

    public final boolean getCanStartTrialWrite() {
        return (this.endpoint.getConnectionKey() == null || getBusy() || getConfiguring()) ? false : true;
    }

    public final boolean getCanStartWriting() {
        return this.authority.getAvailable() && getCanStartTrialWrite();
    }

    public final boolean getCanCoordinateMotion() {
        return getCanStartWriting() && !getManualMode();
    }

    public final boolean getExecuting$app() {
        return CollectionsKt.listOf((Object[]) new Phase[]{Phase.PREPARING, Phase.READY, Phase.AUTHORIZING, Phase.SENDING, Phase.PAUSING, Phase.PAUSED, Phase.RESUMING, Phase.STOPPING}).contains(getPhase());
    }

    static final boolean interruptedTasks$lambda$8(MotionController motionController) {
        return (motionController.getExecuting$app() || motionController.getConfiguring()) ? false : true;
    }

    public final boolean getBusy() {
        return getExecuting$app() || this.interruptedTasks.getBusy();
    }

    public final boolean getCanPause() {
        GrblReadGateway grblReadGateway;
        if (getPhase() != Phase.SENDING || (grblReadGateway = this.reader) == null) {
            return false;
        }
        return grblReadGateway.getSupportsQueuedPause() || grblReadGateway.getSupportsReliablePause();
    }

    public final boolean getCanResume() {
        return getPhase() == Phase.PAUSED;
    }

    public final String getActiveJobId$app() {
        MotionPlan motionPlan = this.candidate;
        String id = motionPlan != null ? motionPlan.getId() : null;
        if (getExecuting$app()) {
            return id;
        }
        return null;
    }

    public final boolean getCanKeepRunningInBackground$app() {
        return getExecuting$app() && this.backgroundTaskAllowed;
    }

    public final boolean getCanRunInBackground() {
        MachineSafety safety;
        ModePreferences mode;
        MotionPlan motionPlan = this.candidate;
        return (motionPlan == null || (safety = motionPlan.getSafety()) == null || (mode = safety.getMode()) == null || !mode.getLaser()) && CollectionsKt.contains(CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}), this.kind) && CollectionsKt.listOf((Object[]) new Phase[]{Phase.SENDING, Phase.PAUSING, Phase.PAUSED, Phase.RESUMING}).contains(getPhase());
    }

    public final String getPauseActionLabel() {
        return CollectionsKt.listOf((Object[]) new Phase[]{Phase.PAUSING, Phase.PAUSED, Phase.RESUMING}).contains(getPhase()) ? "恢复" : "暂停";
    }

    public final boolean getCanStop() {
        if (getExecuting$app()) {
            return getPhase() != Phase.STOPPING || this.recoveryAllowed;
        }
        return false;
    }

    public final boolean getCanTestPath() {
        return getAvailable() && !getManualMode() && getCompletedJog() && getCompletedPen() && getCompletedPenUp();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$WritingStep;", "", "hint", "", "actionLabel", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getHint", "()Ljava/lang/String;", "getActionLabel", "CONNECT", "LOGIN", "CONFIGURE", "PEN_UP", "JOG", "PEN_DOWN", "SHORT_LINE", "BUSY", "BLOCKED", "READY", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class WritingStep {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ WritingStep[] $VALUES;
        private final String actionLabel;
        private final String hint;
        public static final WritingStep CONNECT = new WritingStep("CONNECT", 0, "请先连接写字机", "连接设备");
        public static final WritingStep LOGIN = new WritingStep("LOGIN", 1, "请先登录有书写权限的账号", "去登录");
        public static final WritingStep CONFIGURE = new WritingStep("CONFIGURE", 2, "请先设置书写参数", "书写设置");
        public static final WritingStep PEN_UP = new WritingStep("PEN_UP", 3, "请先点击“抬笔”完成测试", "去测试");
        public static final WritingStep JOG = new WritingStep("JOG", 4, "请先点击方向键完成点动测试", "去测试");
        public static final WritingStep PEN_DOWN = new WritingStep("PEN_DOWN", 5, "请先点击“落笔”完成测试", "去测试");
        public static final WritingStep SHORT_LINE = new WritingStep("SHORT_LINE", 6, "请先点击“试画短线”完成测试", "去测试");
        public static final WritingStep BUSY = new WritingStep("BUSY", 7, "请先结束当前操作", "查看机器");
        public static final WritingStep BLOCKED = new WritingStep("BLOCKED", 8, "写字机尚未就绪", "查看设备");
        public static final WritingStep READY = new WritingStep("READY", 9, "已准备好", "书写");

        private static final /* synthetic */ WritingStep[] $values() {
            return new WritingStep[]{CONNECT, LOGIN, CONFIGURE, PEN_UP, JOG, PEN_DOWN, SHORT_LINE, BUSY, BLOCKED, READY};
        }

        public static EnumEntries<WritingStep> getEntries() {
            return $ENTRIES;
        }

        public static WritingStep valueOf(String str) {
            return (WritingStep) Enum.valueOf(WritingStep.class, str);
        }

        public static WritingStep[] values() {
            return (WritingStep[]) $VALUES.clone();
        }

        private WritingStep(String str, int i, String str2, String str3) {
            this.hint = str2;
            this.actionLabel = str3;
        }

        public final String getActionLabel() {
            return this.actionLabel;
        }

        public final String getHint() {
            return this.hint;
        }

        static {
            WritingStep[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final boolean getCanWritePage() {
        return getAvailable() && !getManualMode() && getCompletedPath();
    }

    public final WritingStep getWritingStep() {
        if (getBusy() || getConfiguring()) {
            return WritingStep.BUSY;
        }
        if (this.endpoint.getConnectionKey() == null) {
            return WritingStep.CONNECT;
        }
        if (!this.authority.getAvailable()) {
            return WritingStep.LOGIN;
        }
        GrblStatus status = this.endpoint.getStatus();
        return (status != null ? status.getIdleBlockReason() : null) != null ? WritingStep.BLOCKED : WritingStep.READY;
    }

    public final String getWritingHint() {
        WritingStep writingStep;
        String idleBlockReason;
        if (getWritingStep() == WritingStep.BLOCKED) {
            GrblStatus status = this.endpoint.getStatus();
            if (status != null && (idleBlockReason = status.getIdleBlockReason()) != null) {
                return idleBlockReason;
            }
            writingStep = WritingStep.BLOCKED;
        } else {
            writingStep = getWritingStep();
        }
        return writingStep.getHint();
    }

    public final boolean getManualPenRaised() {
        ManualMotionSession manualSession = getManualSession();
        return manualSession != null && Math.abs(manualSession.getExpected().getWork().get(2).doubleValue() - manualSession.getLimits().getPenUp()) <= 0.05d;
    }

    public final boolean getCanJog() {
        if (!getCanStartManualControl()) {
            return false;
        }
        if (getSafety() != null || getManualMode()) {
            return getManualMode() ? getManualPenRaised() : getCompletedPenUp();
        }
        return false;
    }

    public final boolean getCanLowerPen() {
        if (!getCanStartManualControl()) {
            return false;
        }
        if (getSafety() != null || getManualMode()) {
            return getManualMode() ? getManualPenRaised() : getCompletedPenUp();
        }
        return false;
    }

    public final String getPhaseLabel() {
        switch (WhenMappings.$EnumSwitchMapping$0[getPhase().ordinal()]) {
            case 1:
                return "控制器确认完成";
            case 2:
                return "已中断";
            case 3:
                return "未发送/被拒绝";
            case 4:
                return "待准备";
            case 5:
                return "读取状态/保存任务";
            case 6:
                return "等待现场确认";
            case 7:
                return "校验任务/许可";
            case 8:
                return "发送/等待完成";
            case 9:
                return "正在减速暂停";
            case 10:
                return "已暂停";
            case 11:
                return "正在恢复";
            case 12:
                return "正在停止";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getBrief() {
        MotionPlan motionPlan = this.candidate;
        String str = motionPlan != null ? "预计运动 " + (((int) motionPlan.getEstimatedSeconds()) + 1) + " 秒" : null;
        return str == null ? "" : str;
    }

    public final String getDetails() {
        String str;
        MotionPlan motionPlan = this.candidate;
        if (motionPlan != null) {
            str = "初始工作坐标：" + CollectionsKt.joinToString$default(motionPlan.getFrame().getWork(), null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    CharSequence format;
                    format = MotionPlan.INSTANCE.format(((Double) obj).doubleValue());
                    return format;
                }
            }, 31, null) + " mm\n结束工作坐标：" + CollectionsKt.joinToString$default(motionPlan.getFinalWork(), null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    CharSequence format;
                    format = MotionPlan.INSTANCE.format(((Double) obj).doubleValue());
                    return format;
                }
            }, 31, null) + " mm\n使用当前G54与已读取偏移，不自动回零。";
        } else {
            str = null;
        }
        return str == null ? "" : str;
    }

    public final String getChecklist() {
        if (!getManualMode()) {
            if (getLastWasTrial()) {
                return "固定内容 · 单页轨迹 · 本机任务校验";
            }
            return "抬笔" + (getCompletedPenUp() ? "✓" : "待测") + " · 点动" + (getCompletedJog() ? "✓" : "待测") + " · 落笔" + (getCompletedPen() ? "✓" : "待测") + " · 短线" + (getCompletedPath() ? "✓" : "待测");
        }
        MotionPlan.Companion companion = MotionPlan.INSTANCE;
        ManualMotionSession manualSession = getManualSession();
        Intrinsics.checkNotNull(manualSession);
        String format = companion.format(manualSession.getLimits().getTravelFeed());
        MotionPlan.Companion companion2 = MotionPlan.INSTANCE;
        ManualMotionSession manualSession2 = getManualSession();
        Intrinsics.checkNotNull(manualSession2);
        String format2 = companion2.format(manualSession2.getLimits().getPenDown());
        MotionPlan.Companion companion3 = MotionPlan.INSTANCE;
        ManualMotionSession manualSession3 = getManualSession();
        Intrinsics.checkNotNull(manualSession3);
        return "小步手动 · XY每次1mm、速度" + format + "mm/min · 落笔Z=" + format2 + "mm、Z速度" + companion3.format(manualSession3.getLimits().getZFeed()) + "mm/min";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getCompletedJog() {
        return ((Boolean) this.completedJog.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getCompletedPath() {
        return ((Boolean) this.completedPath.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getCompletedPen() {
        return ((Boolean) this.completedPen.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getCompletedPenUp() {
        return ((Boolean) this.completedPenUp.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCompletedJog(boolean z) {
        this.completedJog.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCompletedPath(boolean z) {
        this.completedPath.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCompletedPen(boolean z) {
        this.completedPen.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCompletedPenUp(boolean z) {
        this.completedPenUp.setValue(Boolean.valueOf(z));
    }

    public final boolean isTrialConfirmation() {
        MotionPlan motionPlan = this.candidate;
        return motionPlan != null && motionPlan.getIsTrialWrite();
    }

    public final boolean isWritingConfirmation() {
        return this.kind == MotionRequest.Kind.WRITING;
    }

    public final boolean isLaserConfirmation() {
        MachineSafety safety;
        ModePreferences mode;
        MotionPlan motionPlan = this.candidate;
        return (motionPlan == null || (safety = motionPlan.getSafety()) == null || (mode = safety.getMode()) == null || !mode.getLaser()) ? false : true;
    }

    public final String getLaserPowerDescription() {
        String str;
        MachineSafety safety;
        ModePreferences mode;
        int engravingPower;
        StringBuilder sb;
        MotionPlan motionPlan = this.candidate;
        if (motionPlan == null || (safety = motionPlan.getSafety()) == null || (mode = safety.getMode()) == null) {
            str = null;
        } else {
            if (this.kind == MotionRequest.Kind.BOUNDARY) {
                engravingPower = mode.getBoundaryPower();
                sb = new StringBuilder("边界功率：");
            } else {
                engravingPower = mode.getEngravingPower();
                sb = new StringBuilder("雕刻功率：");
            }
            str = sb.append(engravingPower).append(" / 1000").toString();
        }
        return str == null ? "" : str;
    }

    public final String getCoordinateDescription() {
        MachineSafety safety;
        CoordinateConfig coordinates;
        MotionPlan motionPlan = this.candidate;
        String description = (motionPlan == null || (safety = motionPlan.getSafety()) == null || (coordinates = safety.getCoordinates()) == null) ? null : coordinates.getDescription();
        return description == null ? "" : description;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetStages() {
        setCompletedJog(false);
        setCompletedPen(false);
        setCompletedPenUp(false);
        setCompletedPath(false);
    }

    public final void configure(MachineSafety value) {
        MachineSafety validate;
        MotionSettings invoke;
        CoordinateConfig invoke2;
        MachineSafety applyTo;
        Intrinsics.checkNotNullParameter(value, "value");
        if (getBusy() || this.endpoint.getConnectionKey() == null) {
            throw new IllegalStateException("Check failed.");
        }
        Function0<CoordinateConfig> function0 = this.coordinates;
        if (function0 != null && (invoke2 = function0.invoke()) != null && (applyTo = invoke2.applyTo(value)) != null) {
            value = applyTo;
        }
        Function0<MotionSettings> function02 = this.speedSettings;
        if (function02 == null || (invoke = function02.invoke()) == null || (validate = invoke.applyTo(value)) == null) {
            validate = value.validate();
        }
        setConfiguredSafety(validate);
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("机器参数", "保存安全参数：" + getSafety());
        }
        setManualSession(null);
        setLastWasTrial(false);
        setConfiguring(false);
        setMessage("机器范围与抬笔位置已确认；速度、落笔高度和渐变使用速度设置。");
        resetStages();
    }

    public final void settingsChanged$app(MotionSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (getBusy()) {
            throw new IllegalStateException("请等待当前任务结束后修改速度设置".toString());
        }
        settings.validate();
        MachineSafety configuredSafety = getConfiguredSafety();
        MachineSafety applyTo = configuredSafety != null ? settings.applyTo(configuredSafety) : null;
        ManualMotionSession manualSession = getManualSession();
        if (manualSession == null || manualSession.getLimits().getPenDown() == settings.getPenDown()) {
            if (manualSession != null) {
                setManualSession(manualSession.withSettings(settings));
            }
        } else {
            if (!getManualPenRaised()) {
                throw new IllegalStateException("请先抬笔，再修改落笔高度".toString());
            }
            setManualSession(null);
            setMessage("落笔高度已改变，请重新启用手动控制确认笔位");
        }
        setConfiguredSafety(applyTo);
        if (configuredSafety == null || applyTo == null) {
            return;
        }
        if (configuredSafety.getPenDown() == applyTo.getPenDown() && configuredSafety.getPenDownVariation() == applyTo.getPenDownVariation() && configuredSafety.getPenDownStart() == applyTo.getPenDownStart() && configuredSafety.getPenDownEnd() == applyTo.getPenDownEnd() && Intrinsics.areEqual(configuredSafety.getDynamics(), applyTo.getDynamics())) {
            return;
        }
        resetStages();
    }

    public final void requestManualMotion$app(MotionRequest request, WritingProfile profile) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (!CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.JOG, MotionRequest.Kind.PEN_UP, MotionRequest.Kind.PEN_DOWN}).contains(request.getKind())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (getCanStartManualControl()) {
            prepare$app$default(this, request, profile, null, 4, null);
        }
    }

    public final void prepareManualSetup() {
        prepareManualSetup(null);
    }

    private final void prepareManualSetup(MotionRequest request) {
        Job launch$default;
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "开启小步手动；可启用=" + getCanEnableManual());
        }
        if (!getCanEnableManual()) {
            setMessage("请先连接设备，等待当前操作结束");
            return;
        }
        this.diagnosticContext.clear();
        setResultNotice(null);
        setPhase(Phase.PREPARING);
        setTitle("启用小步手动");
        setMessage("正在读取当前笔位，不会移动机器…");
        this.candidate = null;
        this.pendingManualFrame = null;
        this.pendingManualConnection = null;
        this.permit = null;
        this.lease = null;
        this.invalidated = false;
        setAcknowledged(0);
        setTotal(0);
        setPendingManualRequest(request);
        String connectionKey = this.endpoint.getConnectionKey();
        Intrinsics.checkNotNull(connectionKey);
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MotionController$prepareManualSetup$1(this, connectionKey, null), 3, null);
        this.operation = launch$default;
    }

    public final void dismissManualSetup() {
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "取消小步手动确认");
        }
        if (getManualConfirmation() && getPhase() == Phase.READY) {
            setManualConfirmation(false);
            this.pendingManualFrame = null;
            this.pendingManualConnection = null;
            setPendingManualRequest(null);
            setPhase(Phase.IDLE);
            this.reader = null;
            this.endpoint.release();
            setMessage("已取消，未启用小步手动，也未移动机器");
        }
    }

    public final void confirmManualSetup() {
        String str;
        Job launch$default;
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "确认当前笔已抬起及空间畅通，启用小步手动");
        }
        MachineFrame machineFrame = this.pendingManualFrame;
        if (machineFrame != null && (str = this.pendingManualConnection) != null && getManualConfirmation() && getPhase() == Phase.READY) {
            MotionRequest pendingManualRequest = getPendingManualRequest();
            setManualConfirmation(false);
            setPhase(Phase.PREPARING);
            launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MotionController$confirmManualSetup$1(this, str, machineFrame, pendingManualRequest, null), 3, null);
            this.operation = launch$default;
        }
    }

    public final void endManual() {
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "关闭小步手动；已抬笔=" + getManualPenRaised() + "，忙碌=" + getBusy());
        }
        if (getBusy() || !getManualMode()) {
            return;
        }
        if (!getManualPenRaised()) {
            setMessage("请先抬笔，再结束小步手动，以免丢失本次抬笔高度");
            return;
        }
        setManualSession(null);
        resetStages();
        setMessage("小步手动已结束，机器未移动；再次启用需要重新确认笔已抬起和周围空间");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x009e A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #0 {all -> 0x004c, blocks: (B:12:0x0037, B:13:0x0090, B:15:0x009e, B:19:0x00ab, B:20:0x00b7, B:24:0x0047, B:26:0x0071, B:35:0x0062), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ab A[Catch: all -> 0x004c, TRY_ENTER, TryCatch #0 {all -> 0x004c, blocks: (B:12:0x0037, B:13:0x0090, B:15:0x009e, B:19:0x00ab, B:20:0x00b7, B:24:0x0047, B:26:0x0071, B:35:0x0062), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object captureWritingAreaPoint$app(kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.String, com.example.xie.workbench.machine.MachineFrame>> r17) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.captureWritingAreaPoint$app(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void startWriting$app(MotionRequest request, WritingProfile profile) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (!CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}).contains(request.getKind())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "点击书写：" + request.getTitle() + "；连接=" + (this.endpoint.getConnectionKey() != null));
        }
        prepare$app$default(this, request, profile, null, 4, null);
    }

    public final void prepareCoordinateMotion$app(MotionRequest request, WritingProfile profile) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (!CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.RETURN_ORIGIN, MotionRequest.Kind.BOUNDARY}).contains(request.getKind())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (getCanCoordinateMotion()) {
            prepare$app(request, getSafety() == null ? profile : null, profile.getMode());
        }
    }

    public static /* synthetic */ void prepare$app$default(MotionController motionController, MotionRequest motionRequest, WritingProfile writingProfile, ModePreferences modePreferences, int i, Object obj) {
        if ((i & 2) != 0) {
            writingProfile = null;
        }
        if ((i & 4) != 0) {
            modePreferences = null;
        }
        motionController.prepare$app(motionRequest, writingProfile, modePreferences);
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0272, code lost:
    
        if (kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) r2).contains(r65.getKind()) != false) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x024b  */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void prepare$app(com.example.xie.workbench.machine.MotionRequest r65, com.example.xie.workbench.machine.WritingProfile r66, com.example.xie.workbench.ModePreferences r67) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.prepare$app(com.example.xie.workbench.machine.MotionRequest, com.example.xie.workbench.machine.WritingProfile, com.example.xie.workbench.ModePreferences):void");
    }

    public final void dismiss() {
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "取消机器任务确认");
        }
        if (getPhase() == Phase.READY) {
            MotionPlan motionPlan = this.candidate;
            setConfirmation(false);
            this.candidate = null;
            setPhase(Phase.IDLE);
            setMessage("已取消，未申请许可或移动机器");
            this.reader = null;
            this.endpoint.release();
            if (motionPlan != null) {
                BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MotionController$dismiss$1(this, motionPlan, null), 3, null);
            }
        }
    }

    public final void confirm() {
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "确认执行机器任务：" + getTitle());
        }
        MotionPlan motionPlan = this.candidate;
        if (motionPlan != null && getPhase() == Phase.READY && getConfirmation()) {
            setConfirmation(false);
            startPrepared(motionPlan);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPrepared(MotionPlan plan) {
        Job launch$default;
        if (getPhase() == Phase.READY && this.candidate == plan) {
            setPhase(Phase.AUTHORIZING);
            setMessage(plan.isLocalControl() ? "正在本机校验手动动作…" : plan.getIsTrialWrite() ? "正在校验固定内容试写任务…" : "正在申请并验证本次书写许可…");
            launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MotionController$startPrepared$1(this, plan, null), 3, null);
            this.operation = launch$default;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0216 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object authorizeAfterEndingOldPage(com.example.xie.workbench.machine.MotionPlan r19, com.example.xie.workbench.machine.GrblReadGateway r20, com.example.xie.workbench.machine.MotionAuthority.Lease r21, kotlin.coroutines.Continuation<? super kotlin.Pair<com.example.xie.workbench.machine.WritePermitVerifier.VerifiedPlan, com.example.xie.workbench.machine.MachineFrame>> r22) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.authorizeAfterEndingOldPage(com.example.xie.workbench.machine.MotionPlan, com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.machine.MotionAuthority$Lease, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean authorizeAfterEndingOldPage$current(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, long j, MotionAuthority.Lease lease) {
        return !motionController.invalidated && motionController.candidate == motionPlan && motionController.reader == grblReadGateway && Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), motionPlan.getConnectionKey()) && grblReadGateway.getControllerGeneration() == j && lease.getValid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object authorizeAfterEndingOldPage$request(com.example.xie.workbench.machine.MotionController r19, com.example.xie.workbench.machine.GrblReadGateway r20, com.example.xie.workbench.machine.MotionPlan r21, com.example.xie.workbench.machine.MotionAuthority.Lease r22, long r23, com.example.xie.workbench.machine.PendingPage r25, com.example.xie.workbench.machine.InterruptedPageRecord r26, kotlin.coroutines.Continuation<? super kotlin.Pair<com.example.xie.workbench.machine.WritePermitVerifier.VerifiedPlan, com.example.xie.workbench.machine.MachineFrame>> r27) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.authorizeAfterEndingOldPage$request(com.example.xie.workbench.machine.MotionController, com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.machine.MotionPlan, com.example.xie.workbench.machine.MotionAuthority$Lease, long, com.example.xie.workbench.machine.PendingPage, com.example.xie.workbench.machine.InterruptedPageRecord, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object authorizeAfterEndingOldPage$request$default(MotionController motionController, GrblReadGateway grblReadGateway, MotionPlan motionPlan, MotionAuthority.Lease lease, long j, PendingPage pendingPage, InterruptedPageRecord interruptedPageRecord, Continuation continuation, int i, Object obj) {
        if ((i & 32) != 0) {
            pendingPage = null;
        }
        if ((i & 64) != 0) {
            interruptedPageRecord = null;
        }
        return authorizeAfterEndingOldPage$request(motionController, grblReadGateway, motionPlan, lease, j, pendingPage, interruptedPageRecord, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object authorizeAndCheck$default(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, MotionAuthority.Lease lease, MotionPlan motionPlan2, Deferred deferred, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            motionPlan2 = null;
        }
        if ((i & 16) != 0) {
            deferred = null;
        }
        return motionController.authorizeAndCheck(motionPlan, grblReadGateway, lease, motionPlan2, deferred, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object authorizeAndCheck(MotionPlan motionPlan, GrblReadGateway grblReadGateway, MotionAuthority.Lease lease, MotionPlan motionPlan2, Deferred<Result<WritePermitVerifier.VerifiedPlan>> deferred, Continuation<? super Pair<WritePermitVerifier.VerifiedPlan, MachineFrame>> continuation) {
        return CoroutineScopeKt.coroutineScope(new MotionController$authorizeAndCheck$2(motionPlan2, this, grblReadGateway, deferred, lease, motionPlan, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object withPermitRenewal(MotionPlan motionPlan, GrblReadGateway grblReadGateway, MotionAuthority.Lease lease, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        Object coroutineScope = CoroutineScopeKt.coroutineScope(new MotionController$withPermitRenewal$2(lease, motionPlan, this, function1, grblReadGateway, null), continuation);
        return coroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean coordinatesUnchanged(MotionPlan plan) {
        Function0<CoordinateConfig> function0;
        Function0<ModePreferences> function02 = this.modeSettings;
        ModePreferences invoke = function02 != null ? function02.invoke() : null;
        if (invoke != null) {
            if (invoke.getLaser() != plan.getSafety().getMode().getLaser()) {
                return false;
            }
            if (this.kind == MotionRequest.Kind.WRITING && invoke.getEngravingPower() != plan.getSafety().getMode().getEngravingPower()) {
                return false;
            }
        }
        return getLastWasManual() || (function0 = this.coordinates) == null || Intrinsics.areEqual(function0.invoke(), plan.getSafety().getCoordinates());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean taskStillValid(MotionPlan plan) {
        MotionAuthority.Lease lease;
        if (this.invalidated || !Intrinsics.areEqual(this.endpoint.getConnectionKey(), plan.getConnectionKey()) || !coordinatesUnchanged(plan)) {
            return false;
        }
        if (!plan.isLocalControl() && !plan.getIsTrialWrite()) {
            WritePermitVerifier.VerifiedPlan verifiedPlan = this.permit;
            if (verifiedPlan == null) {
                return false;
            }
            if ((!verifiedPlan.getPageScoped() && ((lease = this.lease) == null || !lease.getValid())) || !verifiedPlan.executionValid()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(1:(4:11|12|13|14)(2:16|17))(3:18|19|20))(3:26|(2:34|(2:36|25)(1:37))|33)|21|(1:23)|13|14))|41|6|7|(0)(0)|21|(0)|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ba, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r13, r2, r6) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bd, code lost:
    
        r9 = r9.sessionLog;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bf, code lost:
    
        if (r9 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c1, code lost:
    
        r9.recordDiagnostic$app("书写结果", new com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda17());
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0092 A[Catch: Exception -> 0x00bd, TRY_LEAVE, TryCatch #0 {Exception -> 0x00bd, blocks: (B:12:0x0038, B:19:0x0053, B:21:0x008a, B:23:0x0092, B:34:0x006d), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object publishPageResult(com.example.xie.workbench.machine.MotionPlan r10, java.lang.String r11, int r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.publishPageResult(com.example.xie.workbench.machine.MotionPlan, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final String publishPageResult$lambda$29() {
        return "本页结果保存未完成";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0272, code lost:
    
        if (r32.synchronizeMode(true, r2, r3) == r4) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x07df  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x081e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x06e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object preflight(com.example.xie.workbench.machine.GrblReadGateway r32, com.example.xie.workbench.ModePreferences r33, boolean r34, boolean r35, java.lang.Boolean r36, boolean r37, boolean r38, com.example.xie.workbench.machine.MotionPlan r39, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.MachineFrame> r40) {
        /*
            Method dump skipped, instructions count: 2396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.preflight(com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.ModePreferences, boolean, boolean, java.lang.Boolean, boolean, boolean, com.example.xie.workbench.machine.MotionPlan, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object preflight$default(MotionController motionController, GrblReadGateway grblReadGateway, ModePreferences modePreferences, boolean z, boolean z2, Boolean bool, boolean z3, boolean z4, MotionPlan motionPlan, Continuation continuation, int i, Object obj) {
        return motionController.preflight(grblReadGateway, (i & 2) != 0 ? new ModePreferences(false, 0, 0, 7, null) : modePreferences, (i & 4) != 0 ? false : z, (i & 8) != 0 ? true : z2, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? false : z4, (i & 128) != 0 ? null : motionPlan, continuation);
    }

    static final boolean preflight$lambda$30(MotionController motionController) {
        return (motionController.invalidated || motionController.endpoint.getConnectionKey() == null) ? false : true;
    }

    static final boolean preflight$lambda$31(MotionPlan motionPlan, MotionController motionController) {
        boolean z;
        if (motionPlan != null) {
            z = motionController.recoveryAllowed;
        } else {
            z = !motionController.invalidated;
        }
        return z && motionController.endpoint.getConnectionKey() != null;
    }

    static final boolean preflight$lambda$33(MotionController motionController) {
        return (motionController.invalidated || motionController.endpoint.getConnectionKey() == null) ? false : true;
    }

    private static final Double preflight$setting(Ref.ObjectRef<List<String>> objectRef, String str) {
        Object obj;
        String substringAfter$default;
        String substringBefore$default;
        Iterator<T> it = objectRef.element.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (StringsKt.startsWith$default((String) obj, "$" + str + "=", false, 2, (Object) null)) {
                break;
            }
        }
        String str2 = (String) obj;
        if (str2 == null || (substringAfter$default = StringsKt.substringAfter$default(str2, '=', (String) null, 2, (Object) null)) == null || (substringBefore$default = StringsKt.substringBefore$default(substringAfter$default, ' ', (String) null, 2, (Object) null)) == null) {
            return null;
        }
        return StringsKt.toDoubleOrNull(substringBefore$default);
    }

    static final boolean preflight$lambda$39(MotionPlan motionPlan, MotionController motionController, String str) {
        boolean z;
        if (motionPlan != null) {
            z = motionController.recoveryAllowed;
        } else {
            z = !motionController.invalidated;
        }
        return z && str != null && Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit preflight$lambda$40(Ref.ObjectRef objectRef, MotionController motionController, List list, String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (objectRef.element == 0) {
            objectRef.element = raw;
        }
        Map<String, String> diagnosticContext = motionController.diagnosticContext;
        Intrinsics.checkNotNullExpressionValue(diagnosticContext, "diagnosticContext");
        diagnosticContext.put("固件/模式", CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null) + "；原始=" + objectRef.element + "；当前=" + raw);
        return Unit.INSTANCE;
    }

    static final String preflight$lambda$41(Ref.ObjectRef objectRef, GrblMotionModal grblMotionModal) {
        return objectRef.element + " → " + grblMotionModal.getRaw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00e0 -> B:11:0x00e7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readCurrentFrame(com.example.xie.workbench.machine.GrblReadGateway r19, long r20, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.MachineFrame> r22) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.readCurrentFrame(com.example.xie.workbench.machine.GrblReadGateway, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void readCurrentFrame$current$46(GrblReadGateway grblReadGateway, long j) {
        if (grblReadGateway.getControllerGeneration() != j) {
            throw new IllegalStateException("主板已重启，请重新连接后操作".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void confirmResumed(GrblReadGateway r) {
        if (getPhase() != Phase.RESUMING || this.pausedRequested || r.getPaused()) {
            return;
        }
        setPhase(Phase.SENDING);
        setMessage("已恢复书写");
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("任务状态", getTitle() + "：已恢复");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateMotionStatus(GrblReadGateway r, GrblStatus status) {
        this.lastStatus = status;
        this.endpoint.updateStatus(status);
        if (getPhase() == Phase.PAUSING && this.pausedRequested && r.getPaused() && CollectionsKt.listOf((Object[]) new String[]{"Hold:0", "Idle"}).contains(status.getState())) {
            setPhase(Phase.PAUSED);
            setMessage("已暂停");
            setResultNotice(new ResultNotice("已暂停", "已暂停", true));
        }
        confirmResumed(r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0098, code lost:
    
        if (r10.awaitQueuedResume(r14) == r3) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b3, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(20, r14) == r3) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a7 -> B:14:0x0078). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00b3 -> B:14:0x0078). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0145 -> B:13:0x0077). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object awaitResume(com.example.xie.workbench.machine.GrblReadGateway r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.awaitResume(com.example.xie.workbench.machine.GrblReadGateway, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02bf  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0472 -> B:14:0x0478). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x02bf -> B:58:0x00be). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object awaitPenChange(com.example.xie.workbench.machine.MotionPlan r31, com.example.xie.workbench.machine.GrblReadGateway r32, com.example.xie.workbench.machine.PenColorStop r33, kotlin.coroutines.Continuation<? super kotlin.Unit> r34) {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.awaitPenChange(com.example.xie.workbench.machine.MotionPlan, com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.machine.PenColorStop, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void pause() {
        MotionPlan motionPlan;
        GrblReadGateway grblReadGateway;
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "点击暂停；可暂停=" + getCanPause());
        }
        if (!getCanPause() || (motionPlan = this.candidate) == null || (grblReadGateway = this.reader) == null) {
            return;
        }
        this.pausedRequested = true;
        this.lastStatus = null;
        setPhase(Phase.PAUSING);
        setResultNotice(null);
        if (grblReadGateway.getSupportsQueuedPause()) {
            grblReadGateway.requestQueuedPause();
        } else {
            grblReadGateway.requestHold();
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.UNDISPATCHED, new MotionController$pause$1(this, motionPlan, grblReadGateway, null), 1, null);
    }

    public final void resume() {
        MotionPlan motionPlan;
        GrblReadGateway grblReadGateway;
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "点击恢复；可恢复=" + getCanResume());
        }
        if (!getCanResume() || (motionPlan = this.candidate) == null || (grblReadGateway = this.reader) == null) {
            return;
        }
        if (getPenChange() == null) {
            setPhase(Phase.RESUMING);
            setResultNotice(null);
            setMessage("正在恢复…");
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.UNDISPATCHED, new MotionController$resume$1(this, motionPlan, grblReadGateway, null), 1, null);
            return;
        }
        if (!taskStillValid(motionPlan)) {
            abort$default(this, "换色期间任务许可已失效", false, false, 6, null);
            return;
        }
        setPenChange(null);
        setPhase(Phase.SENDING);
        setMessage("继续书写");
    }

    public final void stopWriting() {
        MachineSafety safety;
        Object m8696constructorimpl;
        Job launch$default;
        MachineSafety safety2;
        ModePreferences mode;
        Deferred<Result<WritePermitVerifier.VerifiedPlan>> request;
        if (getPhase() != Phase.STOPPING) {
            this.stopRequestedAt = System.nanoTime();
        }
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "点击停止；当前阶段=" + getPhaseLabel() + "，已确认" + getAcknowledged() + "/" + getTotal());
        }
        boolean z = false;
        if (getPhase() == Phase.STOPPING) {
            if (this.preparingStopPlan != null) {
                abort$default(this, "用户再次停止书写", false, true, 2, null);
                return;
            }
            this.recoveryAllowed = false;
            PreparedStopReturn preparedStopReturn = this.preparedStopReturn;
            if (preparedStopReturn != null && (request = preparedStopReturn.getRequest()) != null) {
                Job.DefaultImpls.cancel$default((Job) request, (CancellationException) null, 1, (Object) null);
            }
            GrblReadGateway grblReadGateway = this.reader;
            if (grblReadGateway != null) {
                BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new MotionController$stopWriting$1$1(grblReadGateway, null), 2, null);
                return;
            }
            return;
        }
        boolean contains = CollectionsKt.contains(CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}), this.kind);
        MotionPlan motionPlan = this.candidate;
        boolean z2 = (motionPlan == null || (safety2 = motionPlan.getSafety()) == null || (mode = safety2.getMode()) == null || !mode.getLaser()) ? false : true;
        MotionPlan motionPlan2 = this.candidate;
        GrblReadGateway grblReadGateway2 = this.reader;
        if (contains && !z2 && getPhase() == Phase.SENDING && motionPlan2 != null && (safety = motionPlan2.getSafety()) != null && safety.getReturnHome() && grblReadGateway2 != null && grblReadGateway2.getRequiresCommandBoundaryStop() && grblReadGateway2.getSupportsQueuedPause() && taskStillValid(motionPlan2)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                MotionController motionController = this;
                grblReadGateway2.requestQueuedPause();
                m8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m8703isSuccessimpl(m8696constructorimpl)) {
                this.preparingStopPlan = motionPlan2;
                this.pausedRequested = true;
                setPhase(Phase.STOPPING);
                setResultNotice(null);
                setMessage("正在停止，正常抬笔后回起点…");
                launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MotionController$stopWriting$3(this, motionPlan2, grblReadGateway2, null), 3, null);
                this.preparingStop = launch$default;
                return;
            }
        }
        String str = z2 ? "用户停止激光加工" : "用户停止书写";
        if (contains && !z2) {
            z = true;
        }
        abort(str, z, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareStopReturn(GrblReadGateway r, MotionPlan parent, MachineFrame frame) {
        Deferred async$default;
        MotionPlan stopRecovery$app = MotionPlan.INSTANCE.stopRecovery$app(parent, frame);
        MotionAuthority.Lease lease = stopRecovery$app.getIsTrialWrite() ? null : this.authority.lease();
        long controllerGeneration = r.getControllerGeneration();
        async$default = BuildersKt__Builders_commonKt.async$default(this.scope, null, null, new MotionController$prepareStopReturn$request$1(lease, stopRecovery$app, this, parent, r, controllerGeneration, null), 3, null);
        this.preparedStopReturn = new PreparedStopReturn(parent, stopRecovery$app, lease, controllerGeneration, async$default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prepareStopReturn$current$62(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, long j, MotionAuthority.Lease lease) {
        if (motionController.candidate != motionPlan || !Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), motionPlan.getConnectionKey()) || grblReadGateway.getControllerGeneration() != j) {
            return false;
        }
        if (motionController.preparingStopPlan == motionPlan || motionController.recoveryAllowed) {
            return lease != null ? lease.getValid() : true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object claimQueuedStopReturn(MotionPlan motionPlan, Continuation<? super GrblReadGateway.QueuedStopReturn> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new MotionController$claimQueuedStopReturn$2(this, motionPlan, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rerecordInterruptedReturn(MotionPlan parent, MotionPlan recovery, Exception error) {
        this.store.record(parent, "INTERRUPTED", getAcknowledged(), "用户停止，剩余笔画已作废");
        this.store.record(recovery, "INTERRUPTED", 0, "回程未确认完成：" + error.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object completeQueuedStop(com.example.xie.workbench.machine.GrblReadGateway r19, com.example.xie.workbench.machine.MotionPlan r20, com.example.xie.workbench.machine.MotionPlan r21, java.lang.Exception r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.completeQueuedStop(com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.machine.MotionPlan, com.example.xie.workbench.machine.MotionPlan, java.lang.Exception, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object completeQueuedStop$default(MotionController motionController, GrblReadGateway grblReadGateway, MotionPlan motionPlan, MotionPlan motionPlan2, Exception exc, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            exc = null;
        }
        return motionController.completeQueuedStop(grblReadGateway, motionPlan, motionPlan2, exc, continuation);
    }

    public static /* synthetic */ void abort$default(MotionController motionController, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "用户停止任务；需重新连接并核对坐标和笔位";
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        motionController.abort(str, z, z2);
    }

    static final String abort$lambda$63(MotionController motionController) {
        return "当前阶段=" + motionController.getPhaseLabel() + "，已确认" + motionController.getAcknowledged() + "/" + motionController.getTotal() + "条指令";
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x012b, code lost:
    
        if (r12 > 0) goto L83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void abort(java.lang.String r29, boolean r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.abort(java.lang.String, boolean, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x03dc, code lost:
    
        if (r0.executeStopReturn(r1, r5, r6, r9) != r12) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0262, code lost:
    
        if (com.example.xie.workbench.machine.MachineFrame.unchanged$default(r2.getFrame(), r18, 0.0d, 2, null) != false) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object finishStoppedWriting(com.example.xie.workbench.machine.GrblReadGateway r24, com.example.xie.workbench.machine.MotionPlan r25, com.example.xie.workbench.machine.MotionController.PreparedStopReturn r26, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.finishStoppedWriting(com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.machine.MotionPlan, com.example.xie.workbench.machine.MotionController$PreparedStopReturn, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object finishStoppedWriting$default(MotionController motionController, GrblReadGateway grblReadGateway, MotionPlan motionPlan, PreparedStopReturn preparedStopReturn, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            preparedStopReturn = null;
        }
        PreparedStopReturn preparedStopReturn2 = preparedStopReturn;
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MotionController.finishStoppedWriting$lambda$65((String) obj2);
                }
            };
        }
        return motionController.finishStoppedWriting(grblReadGateway, motionPlan, preparedStopReturn2, function1, continuation);
    }

    static final Unit finishStoppedWriting$lambda$65(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean finishStoppedWriting$valid(MotionController motionController, MotionPlan motionPlan) {
        return motionController.recoveryAllowed && Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), motionPlan.getConnectionKey());
    }

    static final boolean finishStoppedWriting$lambda$70(MotionAuthority.Lease lease, MotionController motionController, MotionPlan motionPlan) {
        if (finishStoppedWriting$valid(motionController, motionPlan)) {
            return lease != null ? lease.getValid() : true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(16:0|1|(2:3|(12:5|6|(4:(1:(2:57|(1:(1:(2:61|62)(2:63|64))(6:65|66|67|28|29|30))(8:68|69|70|25|(2:27|23)|28|29|30))(7:10|11|12|13|14|15|(3:38|39|(4:41|42|43|(2:45|23)(4:46|14|15|(10:17|18|19|20|(2:22|23)|25|(0)|28|29|30)(0)))(2:47|48))(0)))(3:72|73|74)|34|(2:36|37)|23)(5:79|80|81|82|(6:84|(2:93|94)|86|87|88|(2:90|23)(1:91))(3:98|99|(0)(0)))|75|19|20|(0)|25|(0)|28|29|30))|104|6|(0)(0)|75|19|20|(0)|25|(0)|28|29|30|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x01bf, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x01c0, code lost:
    
        r23 = r2;
        r2 = r1;
        r1 = r23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0160 A[Catch: Exception -> 0x01c6, TRY_LEAVE, TryCatch #6 {Exception -> 0x01c6, blocks: (B:15:0x0143, B:43:0x0134, B:47:0x014a, B:48:0x0155, B:17:0x0160), top: B:14:0x0143 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Type inference failed for: r2v12, types: [com.example.xie.workbench.machine.MotionPlan, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22, types: [int] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v26, types: [com.example.xie.workbench.machine.MotionPlan] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.example.xie.workbench.machine.GrblReadGateway, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x013c -> B:14:0x0143). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeStopReturn(com.example.xie.workbench.machine.GrblReadGateway r25, com.example.xie.workbench.machine.MotionPlan r26, kotlin.jvm.functions.Function0<java.lang.Boolean> r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.executeStopReturn(com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.machine.MotionPlan, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final String executeStopReturn$lambda$71() {
        return "独立回程任务使用120字节缓存连续发送";
    }

    static final Unit executeStopReturn$lambda$72(Function0 function0, int i) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final void finishInterruptedTasks$app() {
        GrblStatus status = this.endpoint.getStatus();
        if (status != null && status.getIdleBlockReason() == null && status.getFeedIsZeroOrAbsent()) {
            this.interruptedTasks.finishPending();
        }
    }

    public final void disconnected$app(String reason) {
        MotionController motionController;
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.writingOrigin = null;
        this.startNextAtCurrentPosition = false;
        this.interruptedTasks.disconnected();
        this.recoveryAllowed = false;
        if (getExecuting$app()) {
            motionController = this;
            abort$default(motionController, reason, false, false, 6, null);
        } else {
            motionController = this;
        }
        motionController.setConfiguredSafety(null);
        motionController.setManualSession(null);
        motionController.setPendingManualRequest(null);
        motionController.setConfiguring(false);
        motionController.resetStages();
    }

    static /* synthetic */ void recordFailureContext$default(MotionController motionController, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = motionController.getPhaseLabel();
        }
        if ((i & 2) != 0) {
            GrblReadGateway grblReadGateway = motionController.reader;
            str2 = grblReadGateway != null ? grblReadGateway.diagnosticSnapshot(8) : null;
        }
        motionController.recordFailureContext(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordFailureContext(final String atPhase, final String communication) {
        SessionLog sessionLog;
        SessionLog sessionLog2 = this.sessionLog;
        if (sessionLog2 != null) {
            sessionLog2.recordDiagnostic$app("异常位置", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MotionController.recordFailureContext$lambda$75(MotionController.this, atPhase);
                }
            });
        }
        String str = communication;
        if (str == null || str.length() == 0 || (sessionLog = this.sessionLog) == null) {
            return;
        }
        sessionLog.recordDiagnostic$app("通信诊断", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MotionController.recordFailureContext$lambda$76(communication);
            }
        });
    }

    static final String recordFailureContext$lambda$75(MotionController motionController, String str) {
        String joinToString$default;
        Map<String, String> diagnosticContext = motionController.diagnosticContext;
        Intrinsics.checkNotNullExpressionValue(diagnosticContext, "diagnosticContext");
        synchronized (diagnosticContext) {
            joinToString$default = CollectionsKt.joinToString$default(motionController.diagnosticContext.entrySet(), "；", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MotionController.recordFailureContext$lambda$75$lambda$74$lambda$73((Map.Entry) obj);
                }
            }, 30, null);
        }
        return motionController.getTitle() + "；阶段=" + str + "，已确认" + motionController.getAcknowledged() + "/" + motionController.getTotal() + "；" + joinToString$default;
    }

    static final CharSequence recordFailureContext$lambda$75$lambda$74$lambda$73(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + "=" + it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failBeforeSend(String reason, boolean closeConnection) {
        recordFailureContext$default(this, null, null, 3, null);
        setPhase(Phase.DENIED);
        setMessage(reason);
        setResultNotice(new ResultNotice("未执行", reason, false, 4, null));
        setConfirmation(false);
        setManualConfirmation(false);
        this.pendingManualFrame = null;
        this.pendingManualConnection = null;
        setPendingManualRequest(null);
        GrblReadGateway grblReadGateway = this.reader;
        if (grblReadGateway != null) {
            grblReadGateway.setOnStatus(null);
        }
        this.reader = null;
        Endpoint endpoint = this.endpoint;
        if (closeConnection) {
            endpoint.invalidate(reason);
        } else {
            endpoint.release();
        }
        reloadHistory();
    }

    static /* synthetic */ void failBeforeSend$default(MotionController motionController, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        motionController.failBeforeSend(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reloadHistory() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MotionController$reloadHistory$1(this, null), 3, null);
    }
}
