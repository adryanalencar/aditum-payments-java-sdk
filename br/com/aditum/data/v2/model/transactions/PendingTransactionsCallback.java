/*     */ package br.com.aditum.data.v2.model.transactions;
/*     */ 
/*     */ import android.os.Binder;
/*     */ import android.os.IBinder;
/*     */ import android.os.IInterface;
/*     */ import android.os.Parcel;
/*     */ import android.os.RemoteException;
/*     */ import br.com.aditum.data.v2.model.Charge;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface PendingTransactionsCallback
/*     */   extends IInterface
/*     */ {
/*     */   void onResponse(List<Charge> paramList) throws RemoteException;
/*     */   
/*     */   public static class Default
/*     */     implements PendingTransactionsCallback
/*     */   {
/*     */     public void onResponse(List<Charge> response) throws RemoteException {}
/*     */     
/*     */     public IBinder asBinder() {
/*  26 */       return null;
/*     */     }
/*     */   }
/*     */   
/*     */   public static abstract class Stub
/*     */     extends Binder implements PendingTransactionsCallback {
/*     */     private static final String DESCRIPTOR = "br.com.aditum.data.v2.model.transactions.PendingTransactionsCallback";
/*     */     static final int TRANSACTION_onResponse = 1;
/*     */     
/*     */     public Stub() {
/*  36 */       attachInterface(this, "br.com.aditum.data.v2.model.transactions.PendingTransactionsCallback");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static PendingTransactionsCallback asInterface(IBinder obj) {
/*  44 */       if (obj == null) {
/*  45 */         return null;
/*     */       }
/*  47 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.data.v2.model.transactions.PendingTransactionsCallback");
/*  48 */       if (iin != null && iin instanceof PendingTransactionsCallback) {
/*  49 */         return (PendingTransactionsCallback)iin;
/*     */       }
/*  51 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  55 */       return (IBinder)this;
/*     */     }
/*     */     public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
/*     */       List<Charge> _arg0;
/*  59 */       String descriptor = "br.com.aditum.data.v2.model.transactions.PendingTransactionsCallback";
/*  60 */       switch (code) {
/*     */ 
/*     */         
/*     */         case 1598968902:
/*  64 */           reply.writeString(descriptor);
/*  65 */           return true;
/*     */ 
/*     */         
/*     */         case 1:
/*  69 */           data.enforceInterface(descriptor);
/*     */           
/*  71 */           _arg0 = data.createTypedArrayList(Charge.CREATOR);
/*  72 */           onResponse(_arg0);
/*  73 */           reply.writeNoException();
/*  74 */           return true;
/*     */       } 
/*     */ 
/*     */       
/*  78 */       return super.onTransact(code, data, reply, flags);
/*     */     }
/*     */     
/*     */     private static class Proxy
/*     */       implements PendingTransactionsCallback {
/*     */       private IBinder mRemote;
/*     */       public static PendingTransactionsCallback sDefaultImpl;
/*     */       
/*     */       Proxy(IBinder remote) {
/*  87 */         this.mRemote = remote;
/*     */       }
/*     */       
/*     */       public IBinder asBinder() {
/*  91 */         return this.mRemote;
/*     */       }
/*     */       
/*     */       public String getInterfaceDescriptor() {
/*  95 */         return "br.com.aditum.data.v2.model.transactions.PendingTransactionsCallback";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void onResponse(List<Charge> response) throws RemoteException {
/* 105 */         Parcel _data = Parcel.obtain();
/* 106 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 108 */           _data.writeInterfaceToken("br.com.aditum.data.v2.model.transactions.PendingTransactionsCallback");
/* 109 */           _data.writeTypedList(response);
/* 110 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 111 */           if (!_status && PendingTransactionsCallback.Stub.getDefaultImpl() != null) {
/* 112 */             PendingTransactionsCallback.Stub.getDefaultImpl().onResponse(response);
/*     */             return;
/*     */           } 
/* 115 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 118 */           _reply.recycle();
/* 119 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static boolean setDefaultImpl(PendingTransactionsCallback impl) {
/* 129 */       if (Proxy.sDefaultImpl != null) {
/* 130 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 132 */       if (impl != null) {
/* 133 */         Proxy.sDefaultImpl = impl;
/* 134 */         return true;
/*     */       } 
/* 136 */       return false;
/*     */     }
/*     */     public static PendingTransactionsCallback getDefaultImpl() {
/* 139 */       return Proxy.sDefaultImpl;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Proxy implements PendingTransactionsCallback {
/*     */     private IBinder mRemote;
/*     */     public static PendingTransactionsCallback sDefaultImpl;
/*     */     
/*     */     Proxy(IBinder remote) {
/*     */       this.mRemote = remote;
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*     */       return this.mRemote;
/*     */     }
/*     */     
/*     */     public String getInterfaceDescriptor() {
/*     */       return "br.com.aditum.data.v2.model.transactions.PendingTransactionsCallback";
/*     */     }
/*     */     
/*     */     public void onResponse(List<Charge> response) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.model.transactions.PendingTransactionsCallback");
/*     */         _data.writeTypedList(response);
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && PendingTransactionsCallback.Stub.getDefaultImpl() != null) {
/*     */           PendingTransactionsCallback.Stub.getDefaultImpl().onResponse(response);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/transactions/PendingTransactionsCallback.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */