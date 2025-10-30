package CC.Encycloped.Abs.Org.Comput.Intrnet.EMal;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif;
import CC.IO.Fil_Nod;

class Delete implements Action
{
	public static final Clas_Rap Class=null;

	public static Action Action=new Delete();

	@Override public void Act(Fil_Nod File,String Text){File.Fil_Rap.delete();}

	static
	{
//		Act_List.put("Delete",Delete.class);
		Stat_Notif.Init_Nd(Delete.class);
	}
}