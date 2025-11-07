/*    */ package br.com.aditum.data.v2.model.payment;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import br.com.aditum.data.v2.enums.CardBrand;
/*    */ import br.com.aditum.data.v2.enums.ChargeStatus;
/*    */ import br.com.aditum.data.v2.enums.InstallmentType;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000X\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\b\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\t\n\000\n\002\020\016\n\002\b,\n\002\020\013\n\000\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001BY\022\n\b\002\020\002\032\004\030\0010\003\022\b\b\002\020\004\032\0020\005\022\b\b\002\020\006\032\0020\007\022\b\b\002\020\b\032\0020\t\022\b\b\002\020\n\032\0020\013\022\b\b\002\020\f\032\0020\r\022\b\b\002\020\016\032\0020\017\022\n\b\002\020\020\032\004\030\0010\021¢\006\002\020\022J\013\0203\032\004\030\0010\003HÆ\003J\t\0204\032\0020\005HÆ\003J\t\0205\032\0020\007HÆ\003J\t\0206\032\0020\tHÆ\003J\t\0207\032\0020\013HÆ\003J\t\0208\032\0020\rHÆ\003J\t\0209\032\0020\017HÆ\003J\013\020:\032\004\030\0010\021HÆ\003J]\020;\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0072\b\b\002\020\b\032\0020\t2\b\b\002\020\n\032\0020\0132\b\b\002\020\f\032\0020\r2\b\b\002\020\016\032\0020\0172\n\b\002\020\020\032\004\030\0010\021HÆ\001J\t\020<\032\0020\tHÖ\001J\023\020=\032\0020>2\b\020?\032\004\030\0010@HÖ\003J\t\020A\032\0020\tHÖ\001J\t\020B\032\0020\021HÖ\001J\031\020C\032\0020D2\006\020E\032\0020F2\006\020G\032\0020\tHÖ\001R\032\020\016\032\0020\017X\016¢\006\016\n\000\032\004\b\023\020\024\"\004\b\025\020\026R\032\020\n\032\0020\013X\016¢\006\016\n\000\032\004\b\027\020\030\"\004\b\031\020\032R\032\020\f\032\0020\rX\016¢\006\016\n\000\032\004\b\033\020\034\"\004\b\035\020\036R\034\020\002\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\037\020 \"\004\b!\020\"R\032\020\b\032\0020\tX\016¢\006\016\n\000\032\004\b#\020$\"\004\b%\020&R\032\020\006\032\0020\007X\016¢\006\016\n\000\032\004\b'\020(\"\004\b)\020*R\034\020\020\032\004\030\0010\021X\016¢\006\016\n\000\032\004\b+\020,\"\004\b-\020.R\032\020\004\032\0020\005X\016¢\006\016\n\000\032\004\b/\0200\"\004\b1\0202¨\006H"}, d2 = {"Lbr/com/aditum/data/v2/model/payment/SummarizedPayment;", "Landroid/os/Parcelable;", "dateTime", "Ljava/util/Date;", "paymentType", "Lbr/com/aditum/data/v2/enums/PaymentType;", "installmentType", "Lbr/com/aditum/data/v2/enums/InstallmentType;", "installmentNumber", "", "brand", "Lbr/com/aditum/data/v2/enums/CardBrand;", "chargeStatus", "Lbr/com/aditum/data/v2/enums/ChargeStatus;", "amount", "", "nsu", "", "(Ljava/util/Date;Lbr/com/aditum/data/v2/enums/PaymentType;Lbr/com/aditum/data/v2/enums/InstallmentType;ILbr/com/aditum/data/v2/enums/CardBrand;Lbr/com/aditum/data/v2/enums/ChargeStatus;JLjava/lang/String;)V", "getAmount", "()J", "setAmount", "(J)V", "getBrand", "()Lbr/com/aditum/data/v2/enums/CardBrand;", "setBrand", "(Lbr/com/aditum/data/v2/enums/CardBrand;)V", "getChargeStatus", "()Lbr/com/aditum/data/v2/enums/ChargeStatus;", "setChargeStatus", "(Lbr/com/aditum/data/v2/enums/ChargeStatus;)V", "getDateTime", "()Ljava/util/Date;", "setDateTime", "(Ljava/util/Date;)V", "getInstallmentNumber", "()I", "setInstallmentNumber", "(I)V", "getInstallmentType", "()Lbr/com/aditum/data/v2/enums/InstallmentType;", "setInstallmentType", "(Lbr/com/aditum/data/v2/enums/InstallmentType;)V", "getNsu", "()Ljava/lang/String;", "setNsu", "(Ljava/lang/String;)V", "getPaymentType", "()Lbr/com/aditum/data/v2/enums/PaymentType;", "setPaymentType", "(Lbr/com/aditum/data/v2/enums/PaymentType;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class SummarizedPayment implements Parcelable {
/*    */   @Nullable
/*    */   private Date dateTime;
/*    */   @NotNull
/*    */   private PaymentType paymentType;
/*    */   @NotNull
/*    */   private InstallmentType installmentType;
/*    */   private int installmentNumber;
/*    */   @NotNull
/*    */   private CardBrand brand;
/*    */   @NotNull
/*    */   private ChargeStatus chargeStatus;
/*    */   private long amount;
/*    */   @Nullable
/*    */   private String nsu;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<SummarizedPayment> CREATOR = new Creator();
/*    */   
/* 29 */   public SummarizedPayment(@Nullable Date dateTime, @NotNull PaymentType paymentType, @NotNull InstallmentType installmentType, int installmentNumber, @NotNull CardBrand brand, @NotNull ChargeStatus chargeStatus, long amount, @Nullable String nsu) { this.dateTime = dateTime;
/* 30 */     this.paymentType = paymentType;
/* 31 */     this.installmentType = installmentType;
/* 32 */     this.installmentNumber = installmentNumber;
/* 33 */     this.brand = brand;
/* 34 */     this.chargeStatus = chargeStatus;
/* 35 */     this.amount = amount;
/* 36 */     this.nsu = nsu; } @Nullable public final Date getDateTime() { return this.dateTime; } public final void setDateTime(@Nullable Date <set-?>) { this.dateTime = <set-?>; } @NotNull public final PaymentType getPaymentType() { return this.paymentType; } public final void setPaymentType(@NotNull PaymentType <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.paymentType = <set-?>; } @NotNull public final InstallmentType getInstallmentType() { return this.installmentType; } public final void setInstallmentType(@NotNull InstallmentType <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.installmentType = <set-?>; } public final int getInstallmentNumber() { return this.installmentNumber; } @Nullable public final String getNsu() { return this.nsu; } public final void setInstallmentNumber(int <set-?>) { this.installmentNumber = <set-?>; } @NotNull public final CardBrand getBrand() { return this.brand; } public final void setBrand(@NotNull CardBrand <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.brand = <set-?>; } @NotNull public final ChargeStatus getChargeStatus() { return this.chargeStatus; } public final void setChargeStatus(@NotNull ChargeStatus <set-?>) { Intrinsics.checkNotNullParameter(<set-?>, "<set-?>"); this.chargeStatus = <set-?>; } public final long getAmount() { return this.amount; } public final void setAmount(long <set-?>) { this.amount = <set-?>; } public final void setNsu(@Nullable String <set-?>) { this.nsu = <set-?>; }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final Date component1() {
/*    */     return this.dateTime;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final PaymentType component2() {
/*    */     return this.paymentType;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final InstallmentType component3() {
/*    */     return this.installmentType;
/*    */   }
/*    */   
/*    */   public final int component4() {
/*    */     return this.installmentNumber;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final CardBrand component5() {
/*    */     return this.brand;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final ChargeStatus component6() {
/*    */     return this.chargeStatus;
/*    */   }
/*    */   
/*    */   public final long component7() {
/*    */     return this.amount;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component8() {
/*    */     return this.nsu;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final SummarizedPayment copy(@Nullable Date dateTime, @NotNull PaymentType paymentType, @NotNull InstallmentType installmentType, int installmentNumber, @NotNull CardBrand brand, @NotNull ChargeStatus chargeStatus, long amount, @Nullable String nsu) {
/*    */     Intrinsics.checkNotNullParameter(paymentType, "paymentType");
/*    */     Intrinsics.checkNotNullParameter(installmentType, "installmentType");
/*    */     Intrinsics.checkNotNullParameter(brand, "brand");
/*    */     Intrinsics.checkNotNullParameter(chargeStatus, "chargeStatus");
/*    */     return new SummarizedPayment(dateTime, paymentType, installmentType, installmentNumber, brand, chargeStatus, amount, nsu);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "SummarizedPayment(dateTime=" + this.dateTime + ", paymentType=" + this.paymentType + ", installmentType=" + this.installmentType + ", installmentNumber=" + this.installmentNumber + ", brand=" + this.brand + ", chargeStatus=" + this.chargeStatus + ", amount=" + this.amount + ", nsu=" + this.nsu + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = (this.dateTime == null) ? 0 : this.dateTime.hashCode();
/*    */     result = result * 31 + this.paymentType.hashCode();
/*    */     result = result * 31 + this.installmentType.hashCode();
/*    */     result = result * 31 + Integer.hashCode(this.installmentNumber);
/*    */     result = result * 31 + this.brand.hashCode();
/*    */     result = result * 31 + this.chargeStatus.hashCode();
/*    */     result = result * 31 + Long.hashCode(this.amount);
/*    */     return result * 31 + ((this.nsu == null) ? 0 : this.nsu.hashCode());
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof SummarizedPayment))
/*    */       return false; 
/*    */     SummarizedPayment summarizedPayment = (SummarizedPayment)other;
/*    */     return !Intrinsics.areEqual(this.dateTime, summarizedPayment.dateTime) ? false : ((this.paymentType != summarizedPayment.paymentType) ? false : ((this.installmentType != summarizedPayment.installmentType) ? false : ((this.installmentNumber != summarizedPayment.installmentNumber) ? false : ((this.brand != summarizedPayment.brand) ? false : ((this.chargeStatus != summarizedPayment.chargeStatus) ? false : ((this.amount != summarizedPayment.amount) ? false : (!!Intrinsics.areEqual(this.nsu, summarizedPayment.nsu))))))));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeSerializable(this.dateTime);
/*    */     this.paymentType.writeToParcel(out, flags);
/*    */     this.installmentType.writeToParcel(out, flags);
/*    */     out.writeInt(this.installmentNumber);
/*    */     this.brand.writeToParcel(out, flags);
/*    */     this.chargeStatus.writeToParcel(out, flags);
/*    */     out.writeLong(this.amount);
/*    */     out.writeString(this.nsu);
/*    */   }
/*    */   
/*    */   public SummarizedPayment() {
/*    */     this(null, null, null, 0, null, null, 0L, null, 255, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<SummarizedPayment> {
/*    */     @NotNull
/*    */     public final SummarizedPayment[] newArray(int size) {
/*    */       return new SummarizedPayment[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final SummarizedPayment createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new SummarizedPayment((Date)parcel.readSerializable(), (PaymentType)PaymentType.CREATOR.createFromParcel(parcel), (InstallmentType)InstallmentType.CREATOR.createFromParcel(parcel), parcel.readInt(), (CardBrand)CardBrand.CREATOR.createFromParcel(parcel), (ChargeStatus)ChargeStatus.CREATOR.createFromParcel(parcel), parcel.readLong(), parcel.readString());
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/payment/SummarizedPayment.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */