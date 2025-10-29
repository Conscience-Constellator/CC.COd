package CC.COd;

public class Shudnt_B_Cald_X extends RuntimeException
{
	public static void HRd()
	{
		throw new Shudnt_B_Cald_X();
	}
	public static void Soft()
	{
		try
		{HRd();}
		catch(Shudnt_B_Cald_X X)
		{X.printStackTrace();}
	}
}