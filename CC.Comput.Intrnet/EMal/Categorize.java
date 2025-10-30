package CC.Encycloped.Abs.Org.Comput.Intrnet.EMal;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.IO.Fil_Nod;

public class Categorize implements Action
{
	public static final Clas_Rap Class=Init_StRt(Categorize.class
		,Clas_Rap.class
	);/*Dep ?done*/

	public Categorize(String... Cat_List){Set_Cat_List(Cat_List);}

	private String[] Cat_List;
		public void Set_Cat_List(String... List){Cat_List=List;}
		public String[] Get_Cat_List(){return Cat_List;}
	@Override public void Act(Fil_Nod File,String Text)
	{
		String[] Cat_List=EMail.Cat_List(Text).split(", ");
		for(String Category:Cat_List)
		{
			//File.Set_Adres(U_R_L);
		}
	}

	static
	{
//		Act_List.put("Categorize",Categorize.class);
		Init_Nd(Categorize.class);
	}
}