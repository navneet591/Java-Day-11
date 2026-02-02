public class SmartPhone implements Phone, Storage, Camera 
{
	public void makeCall()
	{
		System.out.println("Making a phone call");
	}
	public void receiveCall()
	{
		System.out.println("Receiving a phone call");
	}
	public void sendMessage()
	{
		System.out.println("Sending a text message");
	}
	public void takePhoto()
	{
		System.out.println("Taking photo using smartphone camera");
	}
	public void recordVideo()
	{
		System.out.println("Recording video using smartphone camera");
	}
	public void storeData()
	{
		System.out.println("Storing data in phone memory");
	}
	public void deleteData()
	{
		System.out.println("Deleting data from phone memory");
	}
}
