package CC.Encycloped.Abs.Org.Comput.Intrnet.EMal;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap.*;
import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif;
import CC.IO.Fil_Nod;

public class Move extends AdrS_Havr implements Action
{
	static{Stat_Notif.Init_StRt(Move.class);}

	public static final Clas_Rap Class=null;

	public Move(String URL){super(URL);}

	@Override public void Act(Fil_Nod File,String TXt)
	{Fil_Nod.Set_StM(File.Fil_Rap(),AdrS());}

	static{Stat_Notif.Init_Nd(Move.class);}
}