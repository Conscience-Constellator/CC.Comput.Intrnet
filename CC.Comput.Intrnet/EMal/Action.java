package CC.Encycloped.Abs.Org.Comput.Intrnet.EMal;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import CC.IO.Fil_Nod;
import CC.Util.Get_Inst;

import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap.Ad_Reg_Task;

public interface Action extends Get_Inst
{
	Clas_Rap Class=Ad_Reg_Task(Action.class);

	void Act(Fil_Nod File,String Text);
}