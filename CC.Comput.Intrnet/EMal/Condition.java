package CC.Encycloped.Abs.Org.Comput.Intrnet.EMal;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap.*;
import CC.IO.Fil_Nod;

public interface Condition
{
	Clas_Rap Class=Ad_Reg_Task(Condition.class);

	boolean Chek(Fil_Nod File,String Data);
		static boolean Chek(Condition Condition,Fil_Nod File){return Condition.Chek(File,File.Try_Red_String());}
}