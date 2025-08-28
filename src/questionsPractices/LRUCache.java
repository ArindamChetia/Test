package questionsPractices;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K,V> {
	
	private Map<K,cacheEntry<V>> cache;
	private int capacity;
	
	public static class cacheEntry<V>{
		
		V value;
		long expiryTime;
		
		cacheEntry(V value,long expiryTime){
			this.value=value;
			this.expiryTime=System.currentTimeMillis()+expiryTime;
			
		}
		
		boolean isExpired() {
			
			return System.currentTimeMillis() > expiryTime;
		}
		
	}	
	
	
	
	


	public LRUCache(int capacity) {
		// TODO Auto-generated constructor stub
		this.capacity=capacity;
		this.cache = new LinkedHashMap<>(capacity, 0.75f, true);
		
	}
	
	public V get(K key) {
		
	cacheEntry<V> c=cache.get(key); 
	if(c==null) {
		return null;
	}else if(c.isExpired()) {
		cache.remove(key);
		return null;
	}else {
		return c.value ;
	}
		
	}
	
	
	public void set(K key,V value,long expiryTime) {
		
		if(cache.containsKey(key)) {
			cache.remove(key);
		}
		
		if(cache.size()>=capacity) {
			
			K oldestkey=cache.keySet().iterator().next();
			cache.remove(oldestkey);
			
		}
		
		cache.put(key,new cacheEntry<>(value,expiryTime) );
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	public static void main(String[] args) {
		
		
		
		
		
		
		
		
		// TODO Auto-generated method stub

	}

}
