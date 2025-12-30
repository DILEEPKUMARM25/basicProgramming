package DSA_IP;

import java.util.LinkedList;
import java.util.Queue;

public class PatientMain {
public static void main(String[] args) throws InterruptedException {
	PatientMonitor pa=new PatientMonitor();
	pa.addPatient(new PatientData("aaa", 23, 45766212L, 58, 98, "aaa"));
	pa.addPatient(new PatientData("bbb", 24, 4576654582L, 91, 102, "abc"));
	pa.addPatient(new PatientData("Beerlinga", 24, 45766545572L, 40, 120, "Aids"));
	pa.consulting();
	}
}

class PatientData{
	private String Name;
	private int Age;
	private long PhoneNo;
	private int HeartRate;
	private int Glucose;
	private String Symptoms;
	
	
	public PatientData(String name, int age, long phoneNo, int heartRate, int glucose, String symptoms) {
	
		Name = name;
		Age = age;
		PhoneNo = phoneNo;
		HeartRate = heartRate;
		Glucose = glucose;
		Symptoms = symptoms;
	}


	public String getName() {
		return Name;
	}


	public void setName(String name) {
		Name = name;
	}


	public int getAge() {
		return Age;
	}


	public void setAge(int age) {
		Age = age;
	}


	public long getPhoneNo() {
		return PhoneNo;
	}


	public void setPhoneNo(long phoneNo) {
		PhoneNo = phoneNo;
	}


	public int getHeartRate() {
		return HeartRate;
	}


	public void setHeartRate(int heartRate) {
		HeartRate = heartRate;
	}


	public int getGlucose() {
		return Glucose;
	}


	public void setGlucose(int glucose) {
		Glucose = glucose;
	}


	public String getSymptoms() {
		return Symptoms;
	}


	public void setSymptoms(String symptoms) {
		Symptoms = symptoms;
	}
	
}

class PatientMonitor
{
	
	Queue<PatientData> data=new LinkedList<PatientData>();
	
	public void addPatient(PatientData p)
	{
		data.add(p);
		System.out.println("Monitor");
	}
	
	public void consulting() throws InterruptedException
	{
		
		while(!data.isEmpty())
		{
			PatientData a=data.poll();
			System.out.println("name is  "+a.getName());
			System.out.println("Age is  "+a.getAge());
			System.out.println("PhoneNo is  "+a.getPhoneNo());
//			int b=a.getHeartRate();
			System.out.println("HeartRate is  "+ a.getHeartRate()+" "+getHeart(a.getHeartRate()) );
			
			System.out.println("GlucoseLevel is "+ a.getGlucose()+ " "+ getG( a.getGlucose()));
			System.out.println("Symptoms is  "+a.getSymptoms());
			
			System.out.println("-------------------------------------------------------");
		}
	}
	
	public String getHeart(int H) throws InterruptedException
	{
		Thread.sleep(3000);
		if(H<=60 && H>=100)
			return "Normal";
		else 
			return "Abnormal";
	}
	public String getG(int H) throws InterruptedException
	{
		Thread.sleep(3000);
		if(H<=70 && H>=100)
			return "Normal";
		else 
			return "Abnormal";
	}
	
}
