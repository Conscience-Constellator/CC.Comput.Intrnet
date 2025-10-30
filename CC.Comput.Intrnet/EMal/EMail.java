package CC.Encycloped.Abs.Org.Comput.Intrnet.EMal;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import static CC.Fil_Sys.Save;
import CC.Encycloped.Abs.Org.Comput.Mac.*;
import static CC.Encycloped.Abs.Org.Syc.TXt.Text.*;
import static CC.IO.Fil_Fun.*;
import static CC.UI.Console.Print;
import CC.Encycloped.Tim.Dat_Havr;
import CC.IO.Fil_Fun;
import CC.IO.Fil_Nod;
import CC.UI.GUI.Basd_On_Java.Button;
import CC.UI.GUI.Basd_On_Java.Com_Havr;
import CC.List.Ara_Util;
import javax.swing.*;
import static CC.UI.GUI.Basd_On_Java.Button.But;
import static java.lang.System.out;
import static javax.swing.JSplitPane.HORIZONTAL_SPLIT;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.ArrayList;

public class EMail implements Dat_Havr
{
	public static final Clas_Rap Class=Init_StRt(EMail.class
		,Clas_Rap.class
	);/*Dep ?done*/
	public static Fil_Nod File=new Fil_Nod(Save,"EMail");
	public static Fil_Nod List=new Fil_Nod(File,"List");

	public EMail(){}
	public static void Deserialise(String Parameter){}
	public static void Read(String Parameter){}

	public String To,From,Date,Subject;
		public static String Sub_To_Brak_(String String,int Start)
		{
			int End=String.indexOf('\n',Start);

			return (End!=-1)?String.substring(Start,End-1):null;
		}
		public static String From_Adres(String Email)
		{
			int P=After(Email,"\nFrom: ");
			if(P!=-1)
			{
				int U_R_L_Start=Email.indexOf('<')+1;

				return Email.substring(U_R_L_Start,Email.indexOf('>',U_R_L_Start+1));
			}
			else{return "No date found";}
		}
			public static String From_Adres(File Email){return From_Adres(Try_Red_String(Email));}
		public static void Set_From_Nam(String[] Lin_List)
		{
			String Line=Lin_List[2];

			Line.substring(6,Line.indexOf('<')-1);
		}
		public static String Get_From_Nam(String Email)
		{
			int P=After(Email,"\nFrom: ");

			return Email.substring(P,Email.indexOf('<',P)-1);
		}
			public static String Get_From_Nam(File Email){return Get_From_Nam(Try_Red_String(Email));}
		public static void Set_To_Adres(String[] Lin_List)
		{
			String Line=Lin_List[8];

			Line.substring(3,Line.length()-2);
		}
		public static String Get_To_Adres(String[] Lin_List)
		{
			String Line=Lin_List[8];

			return Line.substring(3,Line.length()-2);
		}
		public static String Get_To_Nam(String[] Lin_List)
		{
			String Line=Lin_List[7];

			return Line.substring(2,Line.length()-2);
		}
		@Override public void Set_Dat(String Dat){this.Date=Dat;}
		public static void Set_Dat(String[] Lin_List)
		{
			String Line=Lin_List[1];

			Line.substring(6,Line.length()-1);
		}
		@Override public String Date(){return Date;}
			public static int Find_Dat(String Email){return Skip(Email,"\nDate: ");}
			public static String Get_Dat(String Email){return Sub_To_Brak_(Email,Find_Dat(Email));}
				public static String Get_Dat(File Email){return Get_Dat(Try_Red_String(Email));}
			public static String Get_Min(String Email,int Date){return "";}
			public static String Get_Sec(String Email,int Date)
			{
				int Start=Skip(Email,4,Find_Dat(Email));

				return Email.substring(Start,Email.indexOf(' ',Start));
			}
			public static String Get_Da(String Email,int Date){return Sub_To_Find(Email,Skip(Email,1,Find_Dat(Email)),' ');}
				public static String Get_Da_Wek(String Email,int Date){return Sub_String(Email,Find_Dat(Email),3);}
			public static String Get_Mon(String Email,int Date){return Sub_String(Email,Skip(Email,2,Find_Dat(Email)),3);}
			public static String Get_Yer(String Email,int Date){return Sub_String(Email,Skip(Email,3,Find_Dat(Email)),4);}
			public static String Get_Dat_Othr(String Email,int Date){return Sub_String(Email,Skip(Email,5,Find_Dat(Email)),5);}
			public static String Dat_Fil_Val(String Date)
			{
				int A=Find(Date,' ',2)+1;

				return Date.substring(A,A+4)+' '+"";
			}
			public static String Get_Dat_Ord(String Email)
			{
				int Date=Find_Dat(Email);
				return Get_Yer(Email,Date)+' '+Get_Mon(Email,Date)+' '+Get_Da(Email,Date)+' '+Get_Da_Wek(Email,Date)+' '+Get_Sec(Email,Date)+' '+Get_Dat_Othr(Email,Date);
			}
		public String Subject(){return Subject;}
			public static int Find_Subject(String Email){return Skip(Email,"\nSubject: ");}
			public static String Subject(String Email){return Sub_To_Brak_(Email,Find_Subject("\nSubject: "));}
			public static String Subject(File Email){return Subject(Try_Red_String(Email));}

	public String[] Cat_List;
		public static String Cat_List(String Lin_List)
		{
			String Line=Lin_List;

			return Line.substring(Line.indexOf('<')+1,Line.indexOf('>'));
		}
		public static String[] Ad_Cat(String[] Lin_List,String Category)
		{
			if(!Ara_Util.Contan(Lin_List,Category)){return Ara_Util.Ad(Lin_List,Category);}
			else{return Lin_List;}
		}

		public static void Renam_To_Subject_And_Dat(File File,String Data)
		{
			//for(int Index=0;Index<Date.length();Index+=1){out.println("A"+Date.charAt(Index)+"A");}
			if(File.length()==0){return;}
			File To=new File(
				//Rem_Inval_Char
				Fil_Fun.Dlimitr.Rem_Nam(File.getAbsolutePath())+Rem_Inval_Chr(Get_Dat(Data)+" - "+Subject(Data)+".eml")
			);
			if(File.exists()&&!To.exists()){out.println("Rename:"+File.getAbsolutePath()+"|To:"+To.getAbsolutePath()+"|successful="+File.renameTo(To));}
		}
			public static void Renam_To_Subject_And_Dat(File File)
			{
				if(File.isFile()){Renam_To_Subject_And_Dat(File,Try_Red_String(File));}
				else
				{
					File[] List=File.listFiles();
					if(List!=null){for(File Branch:List){Renam_To_Subject_And_Dat(Branch);}}
				}
			}
		public static void Renam_To_Subject_And_Dat(File[] List){for(File File:List){Renam_To_Subject_And_Dat(File);}}

	public static Fil_Nod Processing=new Fil_Nod(List,"Processing");

	public static Long Wait=1000L;
	public static Rob_Thred Downlod_Al=new Rob_Thred(new Macro(40),"Email");
		public static int[] o=new int[3];
		/*static
		{
			Macro Macro=Downlod_Al.Macro;
			Wait Wait=new Wait(100);
			int Index=0;
			Move.Add(Macro,0,0);
			Macro.Set(Wait);
			Macro.Click(Macro,new Int(BUTTON1_MASK),Wait);
			Macro.Set(Wait);
			Move.Add(Macro,0,0);
			Macro.Set(Wait);
			Macro.Click(Macro,new Int(BUTTON1_MASK),Wait);
			Macro.Set(Wait);
			Macro.Type(Macro,new Int(VK_RIGHT),Wait);
			Macro.Set(Wait);
			Shuf_Dec_Dig Shuffle=new Shuf_Dec_Dig(100);
			Macro.Set(Shuffle);
			Macro.Set(Wait);
			Macro.Set(Shuffle);
			Macro.Set(Wait);
			Macro.Set(Shuffle);
			Macro.Set(Wait);
			Macro.Set(Shuffle);
			Macro.Set(Wait);
			Macro.Set(Shuffle);
			Macro.Set(Wait);
			Macro.Type(Macro,new Int(VK_ENTER),Wait);
			Macro.Set(Wait);
			Move.Add(Macro,0,0);
			Macro.Set(Wait);
			Macro.Click(Macro,new Int(BUTTON1_MASK),Wait);
			//Macro.Print();
			Robot.Register(Downlod_Al,"Downlod_Al");
		}/**/
		public static Boolean On;

		public static class Emal_Pan implements Com_Havr
		{
			public static final Clas_Rap Class=Init_StRt(Emal_Pan.class
				,Clas_Rap.class
			);/*Dep ?done*/

			public Emal_Pan(){}

			public JSplitPane Pane=new JSplitPane(HORIZONTAL_SPLIT);
				@Override public JSplitPane Com(){return Pane;}
				public JPanel Panel=new JPanel();{Pane.setTopComponent(Panel);}
				public JPanel Left=new JPanel();{Pane.setLeftComponent(Left);}
				public JPanel Email=new JPanel();{Pane.setRightComponent(Email);}
				public JPanel Rule=new JPanel();
					public File Aply_Rul_To;
					public ArrayList<Object> Rul_List;
					public void P(){}
					public JButton Run=Button.But(new AbstractAction(){@Override public void actionPerformed(ActionEvent Event){P();}},"Run");{Rule.add(Run);}

			public void Open_Win()
			{
				JPanel Pane=new JPanel();
				Pane.add(Run);
				Run.addActionListener(new AbstractAction(){@Override public void actionPerformed(ActionEvent Event){}});
			}

			public static String Title="EMail";

			static{Init_Nd(Emal_Pan.class);}
		}

	static
	{
//		out.println("Does it work:"+Downlod_Al.Macro.Get(0));
//		Renam_To_Subject_And_Dat(Processing.Rapd_Fil());
		File P=Processing.Fil_1st();
//		out.println(From_AdrS(Try_Red_String(P)));
		P=Processing.Fil_Rap();
		//Renam_To_Subject_And_Dat(P);
	}

	static{Init_Nd(EMail.class);}
}