package DSA_IP.sort;

class villageData
{
	String name;
	long ph;
	int temperature;
	int chloride;
	int floride;
	
	public villageData(String name, long ph, int temperature, int chloride, int floride) {
		super();
		this.name = name;
		this.ph = ph;
		this.temperature = temperature;
		this.chloride = chloride;
		this.floride = floride;
	}
	
	
	public String getName() {
		return name;
	}
	public long getPh() {
		return ph;
	}
	public int getTemperature() {
		return temperature;
	}
	public int getChloride() {
		return chloride;
	}
	public int getFloride() {
		return floride;
	}
	
}


class QuickSort
{
	private villageData[] village;

	public QuickSort(int size) {
		village = new villageData[size];
	}
	
	public void addVillageData(int index, villageData v1)
	{
		try {
			if(village[index]==null) 
				{
					village[index]=v1;
					System.out.println("name added : "+village[index].getName());
				}
			else
				{
					System.out.println("the data is already there in that field");
				}
		}
		catch(Exception e)
		{
			System.out.println("limited data is over");
		}
	}
	public void sort()
	{
		quicksort(village,0,village.length-1);
	}
	static int partition(villageData[] arr,int si,int ei)
	{
		int pivot=ei;
		int j=si-1;
		for(int i=si;i<=ei;i++)
		{
			if(arr[i].getName().compareTo(arr[pivot].getName())<=0)
			{
				j++;
				villageData temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
		}
		return j;
	}
	static void quicksort(villageData[] arr,int si,int ei)
	{
		if(si<ei)
		{
			int pivot=partition(arr, si, ei);
			quicksort(arr, si, pivot-1);
			quicksort(arr, pivot+1, ei);
		}
	}
	public void printdata()
	{
		for(villageData vd:village)
		{
			if(vd!=null)
			{
				System.out.println(vd.getName()+"\t" +vd.getTemperature()+"\t"+vd.getChloride()+"\t"+vd.getFloride());
			}
		}
	}
}
public class Quick_sort_example {
	public static void main(String[] args) {
		QuickSort qs=new QuickSort(4);
		qs.addVillageData(0, new villageData("ramnagar", 1, 38, 20, 10));
		qs.addVillageData(1, new villageData("Rajajinagar", 1, 38, 20, 10));
		qs.addVillageData(2, new villageData("Ramnagar", 1, 38, 20, 10));
		qs.addVillageData(3, new villageData("jayanagar", 1, 38, 20, 10));
		qs.sort();
		qs.printdata();
	}
}

