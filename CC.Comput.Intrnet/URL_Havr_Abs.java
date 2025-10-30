package CC.Encycloped.Abs.Org.Comput.Intrnet;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.Util.Nam.AdrS_Havr_Abs;

public interface URL_Havr_Abs extends AdrS_Havr_Abs
{
	Clas_Rap Class=Init_StRt_Nd(URL_Havr_Abs.class
		,Clas_Rap.class
	);/*Dep ?done*/

	String URL();
	void Set_URL(String URL);

	class URL_Havr extends AdrS_Havr implements URL_Havr_Abs
	{
		public static final Clas_Rap Class=Init_StRt(URL_Havr.class
			,Clas_Rap.class
		);/*Dep ?done*/

		public URL_Havr(String Adrs){Set_AdrS(Adrs);}
		public URL_Havr(){}

		public String URL;
			@Override public String URL(){return URL;}
			@Override public void Set_URL(String URL){this.URL=URL;}

		static{Init_Nd(URL_Havr.class);}
	}
}