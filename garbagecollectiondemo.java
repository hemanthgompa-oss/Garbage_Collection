package Com.demo;

public class garbagecollectiondemo {
	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		super.finalize();
		System.out.println("object is eligible for garbage collector");
	}
	void hello()
	{
	System.out.println("hello dude");
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		garbagecollectiondemo obj1=new garbagecollectiondemo();
		garbagecollectiondemo obj2=new garbagecollectiondemo();
		garbagecollectiondemo obj3=new garbagecollectiondemo();
		garbagecollectiondemo obj4=new garbagecollectiondemo();
		new garbagecollectiondemo().hello();

		
		obj1=null;
		obj2=null;
		obj3=obj4;
		
	
		System.gc();
		System.out.println();

	}

}
