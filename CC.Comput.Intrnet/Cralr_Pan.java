package CC.Encycloped.Abs.Org.Comput.Intrnet;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.UI.GUI.Basd_On_Java.Com_Havr;
import CC.Encycloped.Concept.ConstL.ConstL_Pan;
import javax.swing.*;

public class Cralr_Pan implements Com_Havr
{
	public static final Clas_Rap Class=Init_StRt(ConstL_Pan.class
		,Clas_Rap.class
	);/*Dep ?done*/

	public Cralr_Pan(Web_Cralr Cralr){this.Cralr=Cralr;}
	public Cralr_Pan(){}

	public Web_Cralr Cralr;

	public JPanel Pane;
		@Override public JPanel Com(){return Pane;}

	public static String Title="Web crawler";

	static{Init_Nd(ConstL_Pan.class);}
}