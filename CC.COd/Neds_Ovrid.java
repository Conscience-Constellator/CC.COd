package CC.COd;

@Finishd(Is_Finishd=false)
public @interface Neds_Ovrid
{
	byte
		Nutrl=0/*No comment about whether it should be overridden.*/,
		AlwAs_Wrks=3/*Always works, but maybe an override could make more efficient.*/,
			No=-1/*Should never be overridden*/,
		Yes=1/*Must be overridden.*/,
		Ok=2/*It's ok to override.*/,
			Known_REson=4/*There's some reason to override.*/;
	byte NEds();
}