package h3;

public class H3_main {
	
	
	static int[] a = {1, 2, 1, 3}, b = {1, 2, 4}, c = {1, 3, 2}, d = {1, 2}, e = {2, 3, 1, 1}, f = {1, 1, 2};
	
	public static boolean compareArraysVal( int[] a, int[] b ) {
		
		if ( a.length != b.length ) return false;
		
		for ( int j = 0; j < a.length; j++ ) {
			
			int counter1 = 0;
			int counter2 = 0;
			
			for ( int i = 0; i < a.length; i++ ) {
				if ( a[j] == b[i] ) counter1++;
					// zählt wie oft Zahl a[i] in b ist
				if ( a[j] == a[i] ) counter2++;
					// zählt wie oft Zahl a[i] in a ist
			}
			if ( counter1 != counter2) return false;
		}
		return true;
	}
	
	public static void main( String[] args ) {
		
		boolean result = compareArraysVal( a, e );
		System.out.println( result );
	}

}
