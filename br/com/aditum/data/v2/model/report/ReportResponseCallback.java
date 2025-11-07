/*     */ package br.com.aditum.data.v2.model.report;
/*     */ 
/*     */ import android.os.Binder;
/*     */ import android.os.IBinder;
/*     */ import android.os.IInterface;
/*     */ import android.os.Parcel;
/*     */ import android.os.RemoteException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface ReportResponseCallback
/*     */   extends IInterface
/*     */ {
/*     */   void onResponse(ReportResponse paramReportResponse) throws RemoteException;
/*     */   
/*     */   public static class Default
/*     */     implements ReportResponseCallback
/*     */   {
/*     */     public void onResponse(ReportResponse response) throws RemoteException {}
/*     */     
/*     */     public IBinder asBinder() {
/*  28 */       return null;
/*     */     }
/*     */   }
/*     */   
/*     */   public static abstract class Stub
/*     */     extends Binder implements ReportResponseCallback {
/*     */     private static final String DESCRIPTOR = "br.com.aditum.data.v2.model.report.ReportResponseCallback";
/*     */     static final int TRANSACTION_onResponse = 1;
/*     */     
/*     */     public Stub() {
/*  38 */       attachInterface(this, "br.com.aditum.data.v2.model.report.ReportResponseCallback");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static ReportResponseCallback asInterface(IBinder obj) {
/*  46 */       if (obj == null) {
/*  47 */         return null;
/*     */       }
/*  49 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.data.v2.model.report.ReportResponseCallback");
/*  50 */       if (iin != null && iin instanceof ReportResponseCallback) {
/*  51 */         return (ReportResponseCallback)iin;
/*     */       }
/*  53 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  57 */       return (IBinder)this;
/*     */     }
/*     */     public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
/*     */       ReportResponse _arg0;
/*  61 */       String descriptor = "br.com.aditum.data.v2.model.report.ReportResponseCallback";
/*  62 */       switch (code) {
/*     */ 
/*     */         
/*     */         case 1598968902:
/*  66 */           reply.writeString(descriptor);
/*  67 */           return true;
/*     */ 
/*     */         
/*     */         case 1:
/*  71 */           data.enforceInterface(descriptor);
/*     */           
/*  73 */           if (0 != data.readInt()) {
/*  74 */             _arg0 = (ReportResponse)ReportResponse.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/*  77 */             _arg0 = null;
/*     */           } 
/*  79 */           onResponse(_arg0);
/*  80 */           reply.writeNoException();
/*  81 */           return true;
/*     */       } 
/*     */ 
/*     */       
/*  85 */       return super.onTransact(code, data, reply, flags);
/*     */     }
/*     */     
/*     */     private static class Proxy
/*     */       implements ReportResponseCallback {
/*     */       private IBinder mRemote;
/*     */       public static ReportResponseCallback sDefaultImpl;
/*     */       
/*     */       Proxy(IBinder remote) {
/*  94 */         this.mRemote = remote;
/*     */       }
/*     */       
/*     */       public IBinder asBinder() {
/*  98 */         return this.mRemote;
/*     */       }
/*     */       
/*     */       public String getInterfaceDescriptor() {
/* 102 */         return "br.com.aditum.data.v2.model.report.ReportResponseCallback";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void onResponse(ReportResponse response) throws RemoteException {
/* 113 */         Parcel _data = Parcel.obtain();
/* 114 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 116 */           _data.writeInterfaceToken("br.com.aditum.data.v2.model.report.ReportResponseCallback");
/* 117 */           if (response != null) {
/* 118 */             _data.writeInt(1);
/* 119 */             response.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 122 */             _data.writeInt(0);
/*     */           } 
/* 124 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 125 */           if (!_status && ReportResponseCallback.Stub.getDefaultImpl() != null) {
/* 126 */             ReportResponseCallback.Stub.getDefaultImpl().onResponse(response);
/*     */             return;
/*     */           } 
/* 129 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 132 */           _reply.recycle();
/* 133 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static boolean setDefaultImpl(ReportResponseCallback impl) {
/* 143 */       if (Proxy.sDefaultImpl != null) {
/* 144 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 146 */       if (impl != null) {
/* 147 */         Proxy.sDefaultImpl = impl;
/* 148 */         return true;
/*     */       } 
/* 150 */       return false;
/*     */     }
/*     */     public static ReportResponseCallback getDefaultImpl() {
/* 153 */       return Proxy.sDefaultImpl;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Proxy implements ReportResponseCallback {
/*     */     private IBinder mRemote;
/*     */     public static ReportResponseCallback sDefaultImpl;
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
/*     */       return "br.com.aditum.data.v2.model.report.ReportResponseCallback";
/*     */     }
/*     */     
/*     */     public void onResponse(ReportResponse response) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.data.v2.model.report.ReportResponseCallback");
/*     */         if (response != null) {
/*     */           _data.writeInt(1);
/*     */           response.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && ReportResponseCallback.Stub.getDefaultImpl() != null) {
/*     */           ReportResponseCallback.Stub.getDefaultImpl().onResponse(response);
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


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/report/ReportResponseCallback.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */