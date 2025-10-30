package CC.Encycloped.Abs.Org.Comput.Intrnet.YouTube;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;

import static CC.IO.Fil_Fun.Try_Red_String;
import static java.lang.System.out;
import static java.util.Arrays.asList;
import static javax.swing.JSplitPane.HORIZONTAL_SPLIT;
import CC.Encycloped.Abs.Org.Comput.Intrnet.Site;
import static CC.Encycloped.Abs.Org.Syc.TXt.Text.*;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.IO.Fil_Nod_Havr;
import CC.IO.Fil_Nod;
import CC.Encycloped.Abs.Org.Syc.TXt.Rit.Serbl;
import CC.Util.Link_Nod;
import CC.Util.Prim.Int_Havr_Abs;
import CC.Util.Rat_Havr_Abs;
import CC.Util.Reg.Registerable;
import CC.Util.Reg.Reg_Abs.Registry;
import CC.Util.Unusd;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Map;

public class Channel extends Link_Nod implements Registerable, Fil_Nod_Havr,Rat_Havr_Abs,Serbl
{
	public static final Clas_Rap Class=Init_StRt(Channel.class
		,Clas_Rap.class
		,Link_Nod.class
		,Fil_Nod.class
	);/*Dep !done*/
	public static Fil_Nod Fil_Clas=new Fil_Nod(Site.Get("www.YouTube.com").Fil(),"Channel_List");

	public Channel(String ID,String Nam)
	{
		Register();
		Set_ID(ID);
		Set_Nam(Nam);
	}
	public Channel(String ID,String Nam,String Ratng)
	{
		this(ID,Nam);
		this.Set_Rat(Ratng);
	}
	public Channel(){}
	@Override public void Red_Othr_Dispach(Object[] Contxt,String Par,Int_Havr_Abs Indx)
	{
		int Indx_2=Indx.$Int()+24;
		Set_ID(Par.substring(Indx.$Int(),Indx_2));
		Indx_2+=1;
		Indx.Int_Ad(49);
		Set_Onr(Par.substring(Indx_2,Indx.$Int()));
		Indx.Int_Ad(1);
		Indx_2=Find(Par,'|',Indx.$Int());
		this.Set_Rat(Par.substring(Indx.$Int(),Indx_2));
		Indx_2+=1;
		Indx.Int$(Find(Par,'|',Indx_2));
		Set_Nam(Par.substring(Indx_2,Indx.$Int()));
		Indx.Int_Ad(1);
		Indx_2=Find(Par,'|',Indx.$Int());
		Set_Fetrd_Nam(Par.substring(Indx.$Int(),Indx_2));
		Indx_2+=1;
		Indx.Int$(Find(Par,'|',Indx_2));
		if(Indx.$Int()-Indx_2>0){Fetrd_List.addAll(asList(Par.substring(Indx_2,Indx.$Int()).split(",")));}
		Indx.Int_Ad(1);
		Indx_2=Find(Par,'|',Indx.$Int());
		if(Indx_2-Indx.$Int()>0){URL_List.addAll(asList(Par.substring(Indx.$Int(),Indx_2).split(",")));}
		Indx_2+=1;
		Indx.Int$(Find(Par,'|',Indx_2));
		if(Indx.$Int()-Indx_2>0){Vid_List.addAll(asList(Par.substring(Indx_2,Indx.$Int()).split(",")));}
	}

	@Override public String AdrS(){return "www.YouTube.com/channel/"+ID;}

	public String ID,Nam,Fetrd_Nam,Rating,Last_Proc,Onr;
		public void Set_ID(String ID){this.ID=ID;}
			public void Set_ID_U(String ID)
			{
				Set_ID(ID);
				Updat_Fil();
			}
			public String Get_ID(){return ID;}
			public void Set_Nam(String Nam){this.Nam=this.Nam;}
			public void Set_Nam_U(String ID)
			{
				Set_Nam(Nam);
				Updat_Fil();
			}
			public String Nam(){return Nam;}
		public ArrayList<String> URL_List=new ArrayList<>();
			public void Ad_URL(String URL){URL_List.add(URL);}
			public void Ad_URL_U(String URL)
			{
				Ad_URL(URL);
				Updat_Fil();
			}
		public ArrayList<String> Vid_List=new ArrayList<>();
			public void Ad_Vid(String Vid){Vid_List.add(Vid);}
			public void Ad_Vid_U(String Vid)
			{
				Ad_Vid(Vid);
				Updat_Fil();
			}
		public ArrayList<String> Fetrd_List=new ArrayList<>();
			public void Set_Fetrd_Nam(String Nam){Fetrd_Nam=Nam;}
			public void Set_Fetrd_Nam_F(String Nam)
			{
				Set_Fetrd_Nam(Nam);
				Updat_Fil();
			}
			public String Fetr_Nam(){return Fetrd_Nam;}
			@Override public String Rat(){return Rating;}
			@Override public void Set_Rat(String Ratng){this.Rating=Ratng;}
			public void Set_Ratng_U(String Rating)
			{
				this.Set_Rat(Rating);
				Updat_Fil();
			}
			public String Owner(){return Onr;}
			public void Set_Onr(String Owner){this.Onr=Owner;}
			public void Set_Onr_U(String Owner)
			{
				Set_Onr(Owner);
				Updat_Fil();
			}
	static
	{
		try{java.lang.Class.forName("CC.Encycloped.Abs.Org.Comput.Intrnet.YouTube.Account");}
		catch(ClassNotFoundException Xeptin){Xeptin.printStackTrace();}
	}

	@Override public void Rit_Othr_Dispach(@Unusd Map<Object,Integer> Inst_Ke,StringBuilder Bildr)
	{
		Bildr.append(ID);
		Bildr.append('|');
		Bildr.append(Onr);
		Bildr.append('|');
		Bildr.append(Rating);
		Bildr.append('|');
		Bildr.append(Nam);
		Bildr.append('|');
		Bildr.append(Fetrd_Nam);
		Bildr.append('|');
		List_To_String(Fetrd_List,",");
		Bildr.append('|');
		List_To_String(URL_List,",");
		Bildr.append('|');
		List_To_String(Vid_List,",");
		Bildr.append('|');
	}

	public Fil_Nod Fil;
		@Override public void Set_Fil(Fil_Nod Fil){this.Fil=Fil;}
		@Override public Fil_Nod Fil(){return Fil;}
		public void Updat_Fil()
		{
			try
			{
				RandomAccessFile File=new RandomAccessFile(this.Fil.AdrS(),"r");
				String Serialise=Serbl.Rit_Othr(this,null);
				File.setLength(Serialise.length());
				File.writeBytes(Serialise);
			}
			catch(IOException Xeptin){Xeptin.printStackTrace();}
		}

	@Override public String toString()
	{
		StringBuilder Bildr=new StringBuilder();
		Bildr.append(ID);
		Bildr.append('\n');
		Bildr.append(Rating);
		Bildr.append('\n');
		Bildr.append(Nam);
		Bildr.append('\n');
		List_To_String(URL_List,",",Bildr);

		return Bildr.toString();
	}

	public static final String Custom="www.youtube.com/c/",Sub_Confrm="sub_confirmation=1";

	public static final Registry<Channel> Registry=new Registry<>("YouTube chanl");
		public void Register()
		{
			if(ID!=null){Registry.Register(this,ID);}
			else{}
			out.println("Register YouTube channel:"+ID);
		}
		public static void Register(String ID){new Channel().Register();}
			static
			{
				Object[] Contxt=null;
				java.io.File[] List=Fil_Clas.Fil_Rap.listFiles();
				Try_Red_String(Fil_Clas.AdrS()+"\\UCpQu57KgT7gOoLCAu3FFQsA.txt");
				if(List!=null)
				{
					for(File Fil:List)
					{
						Channel Chanl=new Channel();
						String Par=Try_Red_String(Fil);
						Chanl.Red_Othr_Dispach(Contxt,Par,new Int_Havr_Abs.Int());
						Chanl.Register();
					}
				}
			}

	public static JSplitPane Split=new JSplitPane(HORIZONTAL_SPLIT);
		static
		{
			Split.setDividerLocation(75);
			Ad_Win_Link(Split,"Channel");
		}
	public static JPanel Bottom=new JPanel();
		static{Split.setBottomComponent(Bottom);}

	static{Init_Nd(Channel.class);}
}