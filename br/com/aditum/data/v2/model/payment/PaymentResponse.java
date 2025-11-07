/*    */ package br.com.aditum.data.v2.model.payment;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import br.com.aditum.data.v2.model.Charge;
/*    */ import br.com.aditum.data.v2.model.ErrorMessage;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000F\n\002\030\002\n\002\030\002\n\000\n\002\020\013\n\000\n\002\030\002\n\000\n\002\020 \n\002\030\002\n\002\b\021\n\002\020\b\n\002\b\002\n\002\020\000\n\002\b\002\n\002\020\016\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B-\022\b\b\002\020\002\032\0020\003\022\n\b\002\020\004\032\004\030\0010\005\022\020\b\002\020\006\032\n\022\004\022\0020\b\030\0010\007¢\006\002\020\tJ\t\020\025\032\0020\003HÆ\003J\013\020\026\032\004\030\0010\005HÆ\003J\021\020\027\032\n\022\004\022\0020\b\030\0010\007HÆ\003J1\020\030\032\0020\0002\b\b\002\020\002\032\0020\0032\n\b\002\020\004\032\004\030\0010\0052\020\b\002\020\006\032\n\022\004\022\0020\b\030\0010\007HÆ\001J\t\020\031\032\0020\032HÖ\001J\023\020\033\032\0020\0032\b\020\034\032\004\030\0010\035HÖ\003J\t\020\036\032\0020\032HÖ\001J\t\020\037\032\0020 HÖ\001J\031\020!\032\0020\"2\006\020#\032\0020$2\006\020%\032\0020\032HÖ\001R\034\020\004\032\004\030\0010\005X\016¢\006\016\n\000\032\004\b\n\020\013\"\004\b\f\020\rR\"\020\006\032\n\022\004\022\0020\b\030\0010\007X\016¢\006\016\n\000\032\004\b\016\020\017\"\004\b\020\020\021R\032\020\002\032\0020\003X\016¢\006\016\n\000\032\004\b\002\020\022\"\004\b\023\020\024¨\006&"}, d2 = {"Lbr/com/aditum/data/v2/model/payment/PaymentResponse;", "Landroid/os/Parcelable;", "isApproved", "", "charge", "Lbr/com/aditum/data/v2/model/Charge;", "errors", "", "Lbr/com/aditum/data/v2/model/ErrorMessage;", "(ZLbr/com/aditum/data/v2/model/Charge;Ljava/util/List;)V", "getCharge", "()Lbr/com/aditum/data/v2/model/Charge;", "setCharge", "(Lbr/com/aditum/data/v2/model/Charge;)V", "getErrors", "()Ljava/util/List;", "setErrors", "(Ljava/util/List;)V", "()Z", "setApproved", "(Z)V", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class PaymentResponse implements Parcelable {
/*    */   private boolean isApproved;
/*    */   @Nullable
/*    */   private Charge charge;
/*    */   @Nullable
/*    */   private List<ErrorMessage> errors;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<PaymentResponse> CREATOR = new Creator();
/*    */   
/* 22 */   public PaymentResponse(boolean isApproved, @Nullable Charge charge, @Nullable List<ErrorMessage> errors) { this.isApproved = isApproved;
/* 23 */     this.charge = charge;
/* 24 */     this.errors = errors; } public final boolean isApproved() { return this.isApproved; } public final void setApproved(boolean <set-?>) { this.isApproved = <set-?>; } @Nullable public final List<ErrorMessage> getErrors() { return this.errors; } @Nullable public final Charge getCharge() { return this.charge; } public final void setCharge(@Nullable Charge <set-?>) { this.charge = <set-?>; } public final void setErrors(@Nullable List<ErrorMessage> <set-?>) { this.errors = <set-?>; }
/*    */ 
/*    */   
/*    */   public final boolean component1() {
/*    */     return this.isApproved;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final Charge component2() {
/*    */     return this.charge;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final List<ErrorMessage> component3() {
/*    */     return this.errors;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final PaymentResponse copy(boolean isApproved, @Nullable Charge charge, @Nullable List<ErrorMessage> errors) {
/*    */     return new PaymentResponse(isApproved, charge, errors);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "PaymentResponse(isApproved=" + this.isApproved + ", charge=" + this.charge + ", errors=" + this.errors + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     if (this.isApproved);
/*    */     result = 1;
/*    */     result = result * 31 + ((this.charge == null) ? 0 : this.charge.hashCode());
/*    */     return result * 31 + ((this.errors == null) ? 0 : this.errors.hashCode());
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof PaymentResponse))
/*    */       return false; 
/*    */     PaymentResponse paymentResponse = (PaymentResponse)other;
/*    */     return (this.isApproved != paymentResponse.isApproved) ? false : (!Intrinsics.areEqual(this.charge, paymentResponse.charge) ? false : (!!Intrinsics.areEqual(this.errors, paymentResponse.errors)));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeInt(this.isApproved ? 1 : 0);
/*    */     Charge charge = this.charge;
/*    */     if (charge == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       charge.writeToParcel(out, flags);
/*    */     } 
/*    */     List<ErrorMessage> list = this.errors;
/*    */     if (list == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       out.writeInt(list.size());
/*    */       Iterator<ErrorMessage> iterator = list.iterator();
/*    */       while (iterator.hasNext())
/*    */         ((ErrorMessage)iterator.next()).writeToParcel(out, flags); 
/*    */     } 
/*    */   }
/*    */   
/*    */   public PaymentResponse() {
/*    */     this(false, null, null, 7, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<PaymentResponse> {
/*    */     @NotNull
/*    */     public final PaymentResponse[] newArray(int size) {
/*    */       return new PaymentResponse[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final PaymentResponse createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       int i = parcel.readInt();
/*    */       ArrayList<Object> arrayList1 = new ArrayList(i);
/*    */       int j = 0;
/*    */       Charge charge1 = (parcel.readInt() == 0) ? null : (Charge)Charge.CREATOR.createFromParcel(parcel);
/*    */       boolean bool1 = (parcel.readInt() != 0) ? true : false;
/*    */       while (j != i) {
/*    */         arrayList1.add(ErrorMessage.CREATOR.createFromParcel(parcel));
/*    */         j++;
/*    */       } 
/*    */       ArrayList<Object> arrayList2 = (parcel.readInt() == 0) ? null : arrayList1;
/*    */       Charge charge2 = charge1;
/*    */       boolean bool2 = bool1;
/*    */       return new PaymentResponse(bool2, charge2, arrayList2);
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/payment/PaymentResponse.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */