package h1;

public class H1_main {
	
	static int[] a = {1, 2, 3, 4};
	static int[] b = {4, 9, 2, 1};
	
	public static boolean isMirrorArray( int[] a, int[] b) {
		
		if (a.length != b.length) return false;
		
		
		for ( int i = 0; i < a.length; i++ ) {
			if ( a[i] != b[a.length - i - 1 ]) {
				return false;
				}
			}
			
		return true;
	}
	
	public static void main( String[] args ) {
		boolean result = isMirrorArray(a, b);
		System.out.println( result );
	}

}
