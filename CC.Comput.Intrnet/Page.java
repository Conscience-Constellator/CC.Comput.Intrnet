package CC.Encycloped.Abs.Org.Comput.Intrnet;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

public class Page extends URL_Havr_Abs.URL_Havr
{
	public static final Clas_Rap Class=Init_StRt(Page.class
		,Clas_Rap.class
	);/*Dep ?done*/

	public Page(String U_R_L){
		Set_URL(U_R_L);}
	public Page(){}

	public String U_R_L;
		@Override public void Set_URL(String URL){this.U_R_L=URL;}
		@Override public String URL(){return U_R_L;}

	static{
		Init_Nd(Page.class);}
}