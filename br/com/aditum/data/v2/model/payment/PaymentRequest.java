/*    */ package br.com.aditum.data.v2.model.payment;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import kotlin.jvm.internal.Intrinsics;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000T\n\002\030\002\n\002\030\002\n\000\n\002\020\t\n\000\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\b\n\000\n\002\020\016\n\002\b\004\n\002\030\002\n\002\bA\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B\001\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\b\b\002\020\006\032\0020\007\022\b\b\002\020\b\032\0020\t\022\b\b\002\020\n\032\0020\013\022\b\b\002\020\f\032\0020\r\022\b\b\002\020\016\032\0020\017\022\b\b\002\020\020\032\0020\017\022\b\b\002\020\021\032\0020\017\022\b\b\002\020\022\032\0020\r\022\b\b\002\020\023\032\0020\024\022\b\b\002\020\025\032\0020\017\022\b\b\002\020\026\032\0020\005\022\b\b\002\020\027\032\0020\005¢\006\002\020\030J\t\020D\032\0020\003HÆ\003J\t\020E\032\0020\rHÆ\003J\t\020F\032\0020\024HÆ\003J\t\020G\032\0020\017HÆ\003J\t\020H\032\0020\005HÆ\003J\t\020I\032\0020\005HÆ\003J\t\020J\032\0020\005HÆ\003J\t\020K\032\0020\007HÆ\003J\t\020L\032\0020\tHÆ\003J\t\020M\032\0020\013HÆ\003J\t\020N\032\0020\rHÆ\003J\t\020O\032\0020\017HÆ\003J\t\020P\032\0020\017HÆ\003J\t\020Q\032\0020\017HÆ\003J\001\020R\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0072\b\b\002\020\b\032\0020\t2\b\b\002\020\n\032\0020\0132\b\b\002\020\f\032\0020\r2\b\b\002\020\016\032\0020\0172\b\b\002\020\020\032\0020\0172\b\b\002\020\021\032\0020\0172\b\b\002\020\022\032\0020\r2\b\b\002\020\023\032\0020\0242\b\b\002\020\025\032\0020\0172\b\b\002\020\026\032\0020\0052\b\b\002\020\027\032\0020\005HÆ\001J\t\020S\032\0020\rHÖ\001J\023\020T\032\0020\0052\b\020U\032\004\030\0010VHÖ\003J\t\020W\032\0020\rHÖ\001J\t\020X\032\0020\017HÖ\001J\031\020Y\032\0020Z2\006\020[\032\0020\\2\006\020]\032\0020\rHÖ\001R\032\020\023\032\0020\024X\016¢\006\016\n\000\032\004\b\031\020\032\"\004\b\033\020\034R\032\020\027\032\0020\005X\016¢\006\016\n\000\032\004\b\035\020\036\"\004\b\037\020 R\032\020\002\032\0020\003X\016¢\006\016\n\000\032\004\b!\020\"\"\004\b#\020$R\032\020\022\032\0020\rX\016¢\006\016\n\000\032\004\b%\020&\"\004\b'\020(R\032\020\f\032\0020\rX\016¢\006\016\n\000\032\004\b)\020&\"\004\b*\020(R\032\020\n\032\0020\013X\016¢\006\016\n\000\032\004\b+\020,\"\004\b-\020.R\032\020\004\032\0020\005X\016¢\006\016\n\000\032\004\b\004\020\036\"\004\b/\020 R\032\020\026\032\0020\005X\016¢\006\016\n\000\032\004\b0\020\036\"\004\b1\020 R\032\020\016\032\0020\017X\016¢\006\016\n\000\032\004\b2\0203\"\004\b4\0205R\032\020\006\032\0020\007X\016¢\006\016\n\000\032\004\b6\0207\"\004\b8\0209R\032\020\020\032\0020\017X\016¢\006\016\n\000\032\004\b:\0203\"\004\b;\0205R\032\020\021\032\0020\017X\016¢\006\016\n\000\032\004\b<\0203\"\004\b=\0205R\032\020\b\032\0020\tX\016¢\006\016\n\000\032\004\b>\020?\"\004\b@\020AR\032\020\025\032\0020\017X\016¢\006\016\n\000\032\004\bB\0203\"\004\bC\0205¨\006^"}, d2 = {"Lbr/com/aditum/data/v2/model/payment/PaymentRequest;", "Landroid/os/Parcelable;", "amount", "", "isQrCode", "", "operationType", "Lbr/com/aditum/data/v2/enums/PayOperationType;", "paymentType", "Lbr/com/aditum/data/v2/enums/PaymentType;", "installmentType", "Lbr/com/aditum/data/v2/enums/InstallmentType;", "installmentNumber", "", "merchantChargeId", "", "origin", "originalNsu", "currency", "acquirer", "Lbr/com/aditum/data/v2/enums/Acquirer;", "scheme", "manualEntry", "allowContactless", "(JZLbr/com/aditum/data/v2/enums/PayOperationType;Lbr/com/aditum/data/v2/enums/PaymentType;Lbr/com/aditum/data/v2/enums/InstallmentType;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILbr/com/aditum/data/v2/enums/Acquirer;Ljava/lang/String;ZZ)V", "getAcquirer", "()Lbr/com/aditum/data/v2/enums/Acquirer;", "setAcquirer", "(Lbr/com/aditum/data/v2/enums/Acquirer;)V", "getAllowContactless", "()Z", "setAllowContactless", "(Z)V", "getAmount", "()J", "setAmount", "(J)V", "getCurrency", "()I", "setCurrency", "(I)V", "getInstallmentNumber", "setInstallmentNumber", "getInstallmentType", "()Lbr/com/aditum/data/v2/enums/InstallmentType;", "setInstallmentType", "(Lbr/com/aditum/data/v2/enums/InstallmentType;)V", "setQrCode", "getManualEntry", "setManualEntry", "getMerchantChargeId", "()Ljava/lang/String;", "setMerchantChargeId", "(Ljava/lang/String;)V", "getOperationType", "()Lbr/com/aditum/data/v2/enums/PayOperationType;", "setOperationType", "(Lbr/com/aditum/data/v2/enums/PayOperationType;)V", "getOrigin", "setOrigin", "getOriginalNsu", "setOriginalNsu", "getPaymentType", "()Lbr/com/aditum/data/v2/enums/PaymentType;", "setPaymentType", "(Lbr/com/aditum/data/v2/enums/PaymentType;)V", "getScheme", "setScheme", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class PaymentRequest implements Parcelable {
/*    */   private long amount;
/*    */   private boolean isQrCode;
/*    */   @NotNull
/*    */   private PayOperationType operationType;
/*    */   @NotNull
/*    */   private PaymentType paymentType;
/*    */   @NotNull
/*    */   private InstallmentType installmentType;
/*    */   private int installmentNumber;
/*    */   @NotNull
/*    */   private String merchantChargeId;
/*    */   @NotNull
/*    */   private String origin;
/*    */   @NotNull
/*    */   private String originalNsu;
/*    */   private int currency;
/*    */   @NotNull
/*    */   private Acquirer acquirer;
/*    */   @NotNull
/*    */   private String scheme;
/*    */   private boolean manualEntry;
/*    */   private boolean allowContactless;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<PaymentRequest> CREATOR = new Creator();
/*    */   
/* 35 */   public PaymentRequest(long amount, boolean isQrCode, @NotNull PayOperationType operationType, @NotNull PaymentType paymentType, @NotNull InstallmentType installmentType, int installmentNumber, @NotNull String merchantChargeId, @NotNull String origin, @NotNull String originalNsu, int currency, @NotNull Acquirer acquirer, @NotNull String scheme, boolean manualEntry, boolean allowContactless) { this.amount = amount;
/* 36 */     this.isQrCode = isQrCode;
/* 37 */     this.operationType = operationType;
/* 38 */     this.paymentType = paymentType;
/* 39 */     this.installmentType = installmentType;
/* 40 */     this.installmentNumber = installmentNumber;
/* 41 */     this.merchantChargeId = merchantChargeId;
/* 42 */     this.origin = origin;
/* 43 */     this.originalNsu = originalNsu;
/* 44 */     this.currency = currency;
/* 45 */     this.acquirer = acquirer;
/* 46 */     this.scheme = scheme;
/* 47 */     this.manualEntry = manualEntry;
/* 48 */     this.allowContactless = allowContactless; } public final long getAmount() { return this.amount; } public final void setAmount(long <set-?>) { this.amount = <set-?>; } public final boolean isQrCode() { return this.isQrCode; } public final void setQrCode(boolean <set-?>) { this.isQrCode = <set-?>; } @NotNull public final PayOperationType getOperationType() { return this.operationType; } public final void setOperationType(@NotNull PayOperationType <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.operationType = <set-?>; } @NotNull public final PaymentType getPaymentType() { return this.paymentType; } public final void setPaymentType(@NotNull PaymentType <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.paymentType = <set-?>; } @NotNull public final InstallmentType getInstallmentType() { return this.installmentType; } public final void setInstallmentType(@NotNull InstallmentType <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.installmentType = <set-?>; } public final int getInstallmentNumber() { return this.installmentNumber; } public final void setInstallmentNumber(int <set-?>) { this.installmentNumber = <set-?>; } @NotNull public final String getMerchantChargeId() { return this.merchantChargeId; } public final boolean getAllowContactless() { return this.allowContactless; } public final void setMerchantChargeId(@NotNull String <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.merchantChargeId = <set-?>; } @NotNull public final String getOrigin() { return this.origin; } public final void setOrigin(@NotNull String <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.origin = <set-?>; } @NotNull public final String getOriginalNsu() { return this.originalNsu; } public final void setOriginalNsu(@NotNull String <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.originalNsu = <set-?>; } public final int getCurrency() { return this.currency; } public final void setCurrency(int <set-?>) { this.currency = <set-?>; } @NotNull public final Acquirer getAcquirer() { return this.acquirer; } public final void setAcquirer(@NotNull Acquirer <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.acquirer = <set-?>; } @NotNull public final String getScheme() { return this.scheme; } public final void setScheme(@NotNull String <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.scheme = <set-?>; } public final boolean getManualEntry() { return this.manualEntry; } public final void setManualEntry(boolean <set-?>) { this.manualEntry = <set-?>; } public final void setAllowContactless(boolean <set-?>) { this.allowContactless = <set-?>; }
/*    */ 
/*    */   
/*    */   public final long component1() {
/*    */     return this.amount;
/*    */   }
/*    */   
/*    */   public final boolean component2() {
/*    */     return this.isQrCode;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final PayOperationType component3() {
/*    */     return this.operationType;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final PaymentType component4() {
/*    */     return this.paymentType;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final InstallmentType component5() {
/*    */     return this.installmentType;
/*    */   }
/*    */   
/*    */   public final int component6() {
/*    */     return this.installmentNumber;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final String component7() {
/*    */     return this.merchantChargeId;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final String component8() {
/*    */     return this.origin;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final String component9() {
/*    */     return this.originalNsu;
/*    */   }
/*    */   
/*    */   public final int component10() {
/*    */     return this.currency;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final Acquirer component11() {
/*    */     return this.acquirer;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final String component12() {
/*    */     return this.scheme;
/*    */   }
/*    */   
/*    */   public final boolean component13() {
/*    */     return this.manualEntry;
/*    */   }
/*    */   
/*    */   public final boolean component14() {
/*    */     return this.allowContactless;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final PaymentRequest copy(long amount, boolean isQrCode, @NotNull PayOperationType operationType, @NotNull PaymentType paymentType, @NotNull InstallmentType installmentType, int installmentNumber, @NotNull String merchantChargeId, @NotNull String origin, @NotNull String originalNsu, int currency, @NotNull Acquirer acquirer, @NotNull String scheme, boolean manualEntry, boolean allowContactless) {
/*    */     Intrinsics.checkNotNullParameter(operationType, "operationType");
/*    */     Intrinsics.checkNotNullParameter(paymentType, "paymentType");
/*    */     Intrinsics.checkNotNullParameter(installmentType, "installmentType");
/*    */     Intrinsics.checkNotNullParameter(merchantChargeId, "merchantChargeId");
/*    */     Intrinsics.checkNotNullParameter(origin, "origin");
/*    */     Intrinsics.checkNotNullParameter(originalNsu, "originalNsu");
/*    */     Intrinsics.checkNotNullParameter(acquirer, "acquirer");
/*    */     Intrinsics.checkNotNullParameter(scheme, "scheme");
/*    */     return new PaymentRequest(amount, isQrCode, operationType, paymentType, installmentType, installmentNumber, merchantChargeId, origin, originalNsu, currency, acquirer, scheme, manualEntry, allowContactless);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "PaymentRequest(amount=" + this.amount + ", isQrCode=" + this.isQrCode + ", operationType=" + this.operationType + ", paymentType=" + this.paymentType + ", installmentType=" + this.installmentType + ", installmentNumber=" + this.installmentNumber + ", merchantChargeId=" + this.merchantChargeId + ", origin=" + this.origin + ", originalNsu=" + this.originalNsu + ", currency=" + this.currency + ", acquirer=" + this.acquirer + ", scheme=" + this.scheme + ", manualEntry=" + this.manualEntry + ", allowContactless=" + this.allowContactless + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = Long.hashCode(this.amount);
/*    */     if (this.isQrCode);
/*    */     result = result * 31 + 1;
/*    */     result = result * 31 + this.operationType.hashCode();
/*    */     result = result * 31 + this.paymentType.hashCode();
/*    */     result = result * 31 + this.installmentType.hashCode();
/*    */     result = result * 31 + Integer.hashCode(this.installmentNumber);
/*    */     result = result * 31 + this.merchantChargeId.hashCode();
/*    */     result = result * 31 + this.origin.hashCode();
/*    */     result = result * 31 + this.originalNsu.hashCode();
/*    */     result = result * 31 + Integer.hashCode(this.currency);
/*    */     result = result * 31 + this.acquirer.hashCode();
/*    */     result = result * 31 + this.scheme.hashCode();
/*    */     if (this.manualEntry);
/*    */     result = result * 31 + 1;
/*    */     if (this.allowContactless);
/*    */     return result * 31 + 1;
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof PaymentRequest))
/*    */       return false; 
/*    */     PaymentRequest paymentRequest = (PaymentRequest)other;
/*    */     return (this.amount != paymentRequest.amount) ? false : ((this.isQrCode != paymentRequest.isQrCode) ? false : ((this.operationType != paymentRequest.operationType) ? false : ((this.paymentType != paymentRequest.paymentType) ? false : ((this.installmentType != paymentRequest.installmentType) ? false : ((this.installmentNumber != paymentRequest.installmentNumber) ? false : (!Intrinsics.areEqual(this.merchantChargeId, paymentRequest.merchantChargeId) ? false : (!Intrinsics.areEqual(this.origin, paymentRequest.origin) ? false : (!Intrinsics.areEqual(this.originalNsu, paymentRequest.originalNsu) ? false : ((this.currency != paymentRequest.currency) ? false : ((this.acquirer != paymentRequest.acquirer) ? false : (!Intrinsics.areEqual(this.scheme, paymentRequest.scheme) ? false : ((this.manualEntry != paymentRequest.manualEntry) ? false : (!(this.allowContactless != paymentRequest.allowContactless))))))))))))));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeLong(this.amount);
/*    */     out.writeInt(this.isQrCode ? 1 : 0);
/*    */     this.operationType.writeToParcel(out, flags);
/*    */     this.paymentType.writeToParcel(out, flags);
/*    */     this.installmentType.writeToParcel(out, flags);
/*    */     out.writeInt(this.installmentNumber);
/*    */     out.writeString(this.merchantChargeId);
/*    */     out.writeString(this.origin);
/*    */     out.writeString(this.originalNsu);
/*    */     out.writeInt(this.currency);
/*    */     this.acquirer.writeToParcel(out, flags);
/*    */     out.writeString(this.scheme);
/*    */     out.writeInt(this.manualEntry ? 1 : 0);
/*    */     out.writeInt(this.allowContactless ? 1 : 0);
/*    */   }
/*    */   
/*    */   public PaymentRequest() {
/*    */     this(0L, false, null, null, null, 0, null, null, null, 0, null, null, false, false, 16383, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<PaymentRequest> {
/*    */     @NotNull
/*    */     public final PaymentRequest[] newArray(int size) {
/*    */       return new PaymentRequest[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final PaymentRequest createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new PaymentRequest(parcel.readLong(), (parcel.readInt() != 0), (PayOperationType)PayOperationType.CREATOR.createFromParcel(parcel), (PaymentType)PaymentType.CREATOR.createFromParcel(parcel), (InstallmentType)InstallmentType.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), (Acquirer)Acquirer.CREATOR.createFromParcel(parcel), parcel.readString(), (parcel.readInt() != 0), (parcel.readInt() != 0));
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/payment/PaymentRequest.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */