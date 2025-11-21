package h2;

public class H2_main {
	
	static int[] a = {1, 2, 3}, b = {1, 2, 4}, c = {1, 3, 2}, d = {1, 2}, e = {1, 2, 3};
	
	
	public static boolean compareArrays( int[] a, int[] b) {
		
		if ( a.length != b.length ) return false;
		
		for ( int i = 0; i < a.length; i++ ) {
			if ( a[i] != b[i] ) return false;
		}
		
		return true;
	}
	
	public static void main( String[] args ) {
		
		boolean result = compareArrays( c, a );
		System.out.println( result );
		
		
	}

}
