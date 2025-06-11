import java.util.Comparator;
import java.util.Map;
import java.util.Map.Entry;

public class ComparatorImpl implements Comparator{
  	
	@Override
	public int compare(Object obj1,Object obj2){
		Map.Entry<Integer,Employee> entry1 =(Map.Entry<Integer,Employee>)obj1;
		Map.Entry<Integer,Employee> entry2 =(Map.Entry<Integer,Employee>)obj2;

         return - entry1.getKey().compareTo(entry2.getKey());
	}

}