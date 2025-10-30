package CC.Encycloped.Abs.Org.Comput.Intrnet;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.HTML.Nod;
import CC.Encycloped.Abs.Org.Syc.TXt.Rit.Red_AB;
import CC.Encycloped.Abs.Org.Syc.TXt.Text;
import static javax.swing.JSplitPane.VERTICAL_SPLIT;
import CC.IO.Fil_Nod;
import CC.List.Ara_Util;
import CC.Util.Link_Nod;
import CC.Util.Prog.Prog_Nd_Lisnr;
import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

public class Bookmark implements Red_AB,Prog_Nd_Lisnr
{
	public static final Clas_Rap Class=Init_StRt(Bookmark.class
		,Clas_Rap.class
	);/*Dep ?done*/

	public Bookmark(){}

	/**In*/
		public Object[] To_Proc_List;
		public void Proc_Al()
		{
			for(Object Item:To_Proc_List)
			{
				if(Item instanceof Fil_Nod)
				{
					try
					{
						BufferedReader Redr=new BufferedReader(new FileReader(((Fil_Nod)Item).Fil_Rap));
						for(String Lin=Redr.readLine();Lin!=null;Lin=Redr.readLine()){Red(Lin);}
					}
					catch(IOException Exception){Exception.printStackTrace();}
				}
				else{}
			}
		}

	public static final String Icon_Strt="ICON=\"";
	public static final String Icon_Nd="\">Google Images</A>";
	public static final String URL_Strt="<DT><A HREF=\"";
	public static final String URL_Nd="\"";
	public static final String Date="ADD_DATE=\"";
	public static final char Les='<';
	public static final char Mor='>';

	/**Out*/
		public Link_Nod[] Link_List=new Link_Nod[1_000_000];
			public int Link_Indx=0;
			public void Ad_Link(Link_Nod Link){Link_List[Link_Indx]=Link;}
			public Link_Nod Link;

		public Object[] Tok_List=new Object[1_000_000];
			public int Tok_Indx=0;
			public void Ad_Tok(Object Object)
			{
				Tok_List[Tok_Indx]=Object;
				Tok_Indx+=1;
			}

		public String[] String_List=new String[8192];
			public void Set_String(String String){String_List[Bufr_Top]=String;}
			public int[] Strt_List=new int[8192];
				public void Set_Strt(int Start){Strt_List[Bufr_Top]=Start;}
			public int[] Nd_List=new int[8192];
				public void Set_Nd(int End){Nd_List[Bufr_Top]=End;}

			public int Bufr_Top=0;

			public String String;
				public int Start;
				public int End;
				public void Set_Sel(String String,int Start,int End)
				{
					this.String=String;
					this.Start=Start;
					this.End=End;
					Set_String(String);
					Set_Strt(Start);
				}

			public void Cler_Bufr()
			{
				Ara_Util.Cler(String_List,0,Bufr_Top);
				Bufr_Top=0;
			}
			public void Nxt(String Next,int Index,int End)
			{
				Bufr_Top+=1;
				String_List[Bufr_Top]=Next;
				Set_Strt(Index);
				Set_Nd(End);
			}
			public void Nxt(){Nxt();}

	public static final byte Mod_Non=0;
	public static final byte Mod_URL=1;
	public static final byte Mod_Imag=2;
	public static final byte Mod_Dat=3;
	public static final byte Mod_Mod=4;

	public boolean Follows_Less_Than(char Character)
	{
		if(Character=='D'||Character=='p'||Character=='A'||Character=='/'){return true;}
		else{return false;}
	}

	public void Read_U_R_L(String String,int Index,int End)
	{
		for(;Index<End;Index+=1)
		{
			char Character=String.charAt(Index);
			if(Character!='\"'){
				Nxt();}
			else
			{
				Cler_Bufr();
				return;
			}
		}
	}
	public void Read_Icon(String String,int Index,int End)
	{
		for(;Index<End;Index+=1)
		{
			String Character=String.valueOf(String.charAt(Index));
			if(Text.Is_Norm_Lat_Let(Character)||Text.Is_Norm_Dec_Num(Character)||Character=="+"||Character=="="||Character=="/"){}
			else
			{
				Cler_Bufr();

				return;
			}
		}
	}
	public static void Read_Bookmark_List(String In,String Out)throws IOException
	{
		System.out.println("⏞Read bookmark list");

		BufferedReader Reader=new BufferedReader(new FileReader(In));
		System.out.println(Reader.lines());

		for(String Line=Reader.readLine();Line!=null;Line=Reader.readLine())
		{
			String Link=Process_U_R_L(Line);
				/*if(Text.Match(Bookmark_List,Character,Icon_Start))
			{
			{
				int Bracket_Text_Start=Character+Icon_Start.length();
				Bookmark_List.substring(Bracket_Text_Start,Bookmark_List.indexOf("\"",Bracket_Text_Start));
			}
			else if(!Text.Match(Bookmark_List,Character,Icon_End)&&!Text.Match(Bookmark_List,Character,U_R_L_Start)&&!Text.Match(Bookmark_List,Character,U_R_L_End)&&Text.Match(Bookmark_List,Character,Date))
			{
			}*/
		}
		String Back=Out+"\\Sorted bookmark list";
		File M=new File(Back);
		M.mkdirs();{}

		System.out.println("⏟Read bookmark list");
	}
	public static void Read_Bookmark_List(String U_R_L)throws IOException
	{
		System.out.println("reading done");
		String[] Split=U_R_L.split("\\\\");
		String[] B=new String[Split.length-1];
		for(int Index=0;Index<B.length;Index+=1){B[Index]=Split[Index];}
		System.out.println("redxwee");
		String m=java.lang.String.join("\\",B);
		Read_Bookmark_List(U_R_L,m);
	}
	@Override public void Red(String Txt,int Indx,int Nd){}

	public static String Process_U_R_L(String Line)
	{
		int Start=Line.indexOf(URL_Strt);
		if(Start!=-1)
		{
			Start+=13;
			int End=Line.indexOf(URL_Nd,Start);
			if(End==-1){End=Line.length()-1;}
			return Line.substring(Start,End);
		}
		else{return null;}
	}
	public void Process(Nod Tag)
	{

	}

	public static int U_R_L_Read=0;
	public static int U_R_L_Number=0;
	public static Object[] Root=new Object[100];
	public static String[][] List=new String[1000][10];

	public void Complete_Task_List()
	{
		//for(Task Task:Task_List){Task.Perform();}
	}

	public static ArrayList Registry=new ArrayList();

	public static JFrame Window;
	public static JSplitPane Pane=new JSplitPane(VERTICAL_SPLIT);
	public static JDesktopPane Desktop=new JDesktopPane();
		public static ArrayList<JInternalFrame> Internal_List=new ArrayList<>();
		public static ArrayList<String> Name_List=new ArrayList<>();
		public static void Add_Window(JInternalFrame Window,String Name)
		{
			Desktop.add(Window);
			Name_List.add(Name);
		}
	public static void Open_Window()
	{
		Window=new JFrame();
		Window.setSize(400,400);
		Pane.setLeftComponent(new JPanel());
		Pane.setRightComponent(Desktop);
		Window.setContentPane(Pane);
		Window.setVisible(true);
	}

	static{
		Init_Nd(Bookmark.class);}

	public static void Prog_End()
	{
		//for(Bookmark Reader:Reader_List){Reader.Complete_Task_List();}
	}
}