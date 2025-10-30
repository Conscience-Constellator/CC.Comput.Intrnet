package CC.Encycloped.Abs.Org.Comput.Intrnet;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.UI.GUI.Basd_On_Java.Com_Havr;
import javax.swing.*;

public class Bookmark_Editr implements Com_Havr
{
	public static final Clas_Rap Class=Init_StRt(Bookmark_Editr.class
		,Clas_Rap.class
	);/*Dep ?done*/

	public Bookmark_Editr(){}

	public JPanel Pane=new JPanel();
		@Override public JPanel Com(){return Pane;}

	public static String Title="Bookmark editor";

	static{
		Init_Nd(Bookmark_Editr.class);}
}